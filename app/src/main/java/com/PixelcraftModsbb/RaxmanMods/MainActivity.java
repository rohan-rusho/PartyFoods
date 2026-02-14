package com.PixelcraftModsbb.RaxmanMods;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.content.ClipboardManager;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;

public class MainActivity extends AppCompatActivity {

    private EditText editTextFoodCost, editTextGuests;
    private AppCompatButton btnCalculate, btnCopy, btnShare, btnReset;
    private CardView resultCard;
    private TextView textPartyFoodsResult;
    private String resultText = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextFoodCost = findViewById(R.id.editTextFoodCost);
        editTextGuests = findViewById(R.id.editTextGuests);
        btnCalculate = findViewById(R.id.btnCalculatePartyFoods);
        btnCopy = findViewById(R.id.btnCopyPartyFoods);
        btnShare = findViewById(R.id.btnSharePartyFoods);
        btnReset = findViewById(R.id.btnResetPartyFoods);
        resultCard = findViewById(R.id.resultCardPartyFoods);
        textPartyFoodsResult = findViewById(R.id.textPartyFoodsResult);

        resultCard.setVisibility(View.VISIBLE);
        textPartyFoodsResult.setText("Cost per guest will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculatePartyFoods();
            }
        });

        btnCopy.setOnClickListener(v -> copyResult());
        btnShare.setOnClickListener(v -> shareResult());
        btnReset.setOnClickListener(v -> resetFields());
    }

    private void calculatePartyFoods() {
        String foodCostStr = editTextFoodCost.getText().toString().trim();
        String guestsStr = editTextGuests.getText().toString().trim();

        if (foodCostStr.isEmpty() || guestsStr.isEmpty()) {
            Toast.makeText(this, "Enter food cost and guests.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double foodCost = Double.parseDouble(foodCostStr);
            int guests = Integer.parseInt(guestsStr);

            if (foodCost < 0 || guests <= 0) {
                resultText = "Food cost must be ≥ 0 and guests > 0.";
                btnCopy.setVisibility(View.GONE);
                btnShare.setVisibility(View.GONE);
            } else {
                double perGuest = foodCost / guests;
                resultText = "Cost per Guest: " + String.format("%.2f", perGuest);
                btnCopy.setVisibility(View.VISIBLE);
                btnShare.setVisibility(View.VISIBLE);
            }

            textPartyFoodsResult.setText(resultText);

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid input! Use numbers only.", Toast.LENGTH_SHORT).show();
            textPartyFoodsResult.setText("Cost per guest will appear here.");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        }
    }

    private void copyResult() {
        if (resultText.isEmpty()) return;
        ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText("PartyFoods Result", resultText);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
    }

    private void shareResult() {
        if (resultText.isEmpty()) return;
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, resultText);
        startActivity(Intent.createChooser(shareIntent, "Share Result"));
    }

    private void resetFields() {
        editTextFoodCost.setText("");
        editTextGuests.setText("");
        resultText = "";
        textPartyFoodsResult.setText("Cost per guest will appear here.");
        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);
    }
}