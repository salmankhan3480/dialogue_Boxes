package com.example.dialogueboxes

import android.app.Dialog
import android.content.DialogInterface
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.dialogueboxes.databinding.ActivityMainBinding
import com.example.dialogueboxes.databinding.CustomBinding
import java.io.DataInput

class MainActivity : AppCompatActivity() {
lateinit var dialog: Dialog
    lateinit var binding : ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityMainBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

binding.btnOne.setOnClickListener {
    val builder2 = AlertDialog.Builder(this)
    builder2.setTitle("App name")
    builder2.setMessage("Are you sure you want to log out?")
    builder2.setIcon(R.drawable.check)
    builder2.setPositiveButton("NO", DialogInterface.OnClickListener { DialogInterface, i ->
        finish()
    })
    builder2.setNegativeButton("Yes", DialogInterface.OnClickListener { DialogInterface, i ->

    })
    builder2.show()
}



        dialog = Dialog(this)
        dialog.setContentView(R.layout.custom)

        val submait = dialog.findViewById<Button>(R.id.btn_sumbmit)

        submait.setOnClickListener {
         dialog.dismiss()
        }

  val btn2 = findViewById<Button>(R.id.btn_two)
        btn2.setOnClickListener {
            dialog.show()
        }




    }
}