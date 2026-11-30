package com.example.labfragment

import android.content.Context
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.labfragment.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onAttach(context: Context) {
        super.onAttach(context)
        Log.d("LIFECYCLE", "HomeFragment onAttach")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("LIFECYCLE", "HomeFragment onCreate")
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        Log.d("LIFECYCLE", "HomeFragment onCreateView")
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        Log.d("LIFECYCLE", "HomeFragment onViewCreated")
        binding.btnClick.setOnClickListener {
            Toast.makeText(requireContext(), "Button inside Fragment pressed", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("LIFECYCLE", "HomeFragment onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LIFECYCLE", "HomeFragment onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LIFECYCLE", "HomeFragment onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LIFECYCLE", "HomeFragment onStop")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        Log.d("LIFECYCLE", "HomeFragment onDestroyView")
        _binding = null
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LIFECYCLE", "HomeFragment onDestroy")
    }

    override fun onDetach() {
        super.onDetach()
        Log.d("LIFECYCLE", "HomeFragment onDetach")
    }
}