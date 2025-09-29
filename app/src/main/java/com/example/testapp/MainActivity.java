package com.example.testapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
private EditText etName , etLastName;
private TextView tvWelcome;
private Button btn1;
ImageView img;
SeekBar sekFont;
RadioButton radioOrange,radioBlue;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etName=findViewById(R.id.textName);
        etLastName=findViewById(R.id.textLastName);
        tvWelcome=findViewById(R.id.textView);
        btn1=findViewById(R.id.button);
        img =findViewById(R.id.imageViewOrange);
        radioOrange=findViewById(R.id.radioOrange);
        radioBlue=findViewById(R.id.radioBlue);
        sekFont=findViewById(R.id.seekBar1);
        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String newLabel="Welcome ";
                String name = etName.getText().toString();
                String last = etLastName.getText().toString();
                if(!name.isEmpty()&&!last.isEmpty()){
                newLabel+=etName.getText().toString()+" ";
                newLabel+=etLastName.getText().toString();
                tvWelcome.setText(newLabel);}
                else {
                    Toast.makeText(MainActivity.this,"Please fill in all fields",Toast.LENGTH_LONG).show();}
            }
        });
   radioOrange.setOnClickListener(new View.OnClickListener() {
       @Override
       public void onClick(View v) {
           img.setImageResource(R.drawable.user);
       }
   });
    radioBlue.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            img.setImageResource(R.drawable.pfp1);
        }
    });
sekFont.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
    @Override
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        tvWelcome.setTextSize(progress);
    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }
});


    }
}

