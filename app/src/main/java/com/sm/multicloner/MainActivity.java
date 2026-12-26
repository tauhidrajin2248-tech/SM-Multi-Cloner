package com.sm.multicloner;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.*;
import android.app.AlertDialog;
import java.util.ArrayList;

public class MainActivity extends Activity {

    LinearLayout layout;
    ArrayList<String> profiles = new ArrayList<>();

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        layout = new LinearLayout(this);
        layout.setOrientation(1);
        layout.setPadding(30, 40, 30, 30);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("SM MULTI CLONER");
        title.setTextSize(26);
        title.setTextColor(Color.BLUE);
        title.setGravity(Gravity.CENTER);
        layout.addView(title);

        Button add = new Button(this);
        add.setText("+ Add New Profile");
        layout.addView(add);

        add.setOnClickListener(v -> {
            EditText input = new EditText(this);
            input.setHint("Profile name");

            new AlertDialog.Builder(this)
                .setTitle("Create Profile")
                .setView(input)
                .setPositiveButton("Create", (d, w) -> {
                    String name = input.getText().toString().trim();
                    if (!name.isEmpty()) {
                        profiles.add(name);
                        showProfiles();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
        });

        setContentView(layout);
        showProfiles();
    }

    void showProfiles() {
        while (layout.getChildCount() > 2)
            layout.removeViewAt(2);

        for (int i = 0; i < profiles.size(); i++) {
            final int index = i;
            Button item = new Button(this);
            item.setText(profiles.get(i) + "  |  Delete");
            layout.addView(item);

            item.setOnClickListener(v ->
                new AlertDialog.Builder(this)
                    .setTitle("Delete Profile?")
                    .setPositiveButton("Delete", (d, w) -> {
                        profiles.remove(index);
                        showProfiles();
                    })
                    .setNegativeButton("Cancel", null)
                    .show()
            );
        }
    }
}
