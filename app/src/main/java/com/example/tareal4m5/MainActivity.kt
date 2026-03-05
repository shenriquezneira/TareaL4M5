package com.example.tareal4m5

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.example.tareal4m5.databinding.ActivityMainBinding
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

binding.btnStart.setOnClickListener { startDownload() }
    }

    private var downloadJob: Job? = null

    private fun startDownload() {

        downloadJob?.cancel()

        downloadJob = lifecycleScope.launch(Dispatchers.Main) {

            try {

                binding.btnStart.isEnabled = false

                binding.txtComplete.text = ""
                binding.txtProgress.text = "Preparando descarga"


                withContext(Dispatchers.IO) {
                    for (i in 1..100) {

                        delay(500)


                        withContext(Dispatchers.Main)
                        {
                            binding.progressBar.progress = i
                            binding.txtProgress.text = "Descargando $i %"
                        }
                    }
                }
                binding.txtComplete.text = "Descarga Completada"
            } catch (e: CancellationException) {
                binding.txtComplete.text = "Error en la descarga"

            } finally {
                binding.btnStart.isEnabled = true
            }
        }

    }

}


