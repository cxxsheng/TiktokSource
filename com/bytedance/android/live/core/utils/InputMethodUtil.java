package com.bytedance.android.live.core.utils;

import X.C1621630sBy;
import X.C624702Pa;
import Y.ARunnableS344S0100000_6;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public class InputMethodUtil {
    public static void showImm(EditText editText) {
        if (editText == null) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(editText, new ARunnableS344S0100000_6(editText, 1), 100L);
    }

    public static void hideImm(EditText editText) {
        InputMethodManager inputMethodManager;
        Integer num;
        if (editText != null && (inputMethodManager = (InputMethodManager) C1621630sBy.LJI().getSystemService("input_method")) != null && !inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0) && (num = (Integer) C624702Pa.LIZ(inputMethodManager, "getInputMethodWindowVisibleHeight", new Object[0])) != null && num.intValue() > 0) {
            inputMethodManager.toggleSoftInput(0, 2);
        }
    }
}
