package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* renamed from: X.0BVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293600BVz {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view) {
        InputMethodManager inputMethodManager;
        if (view != null) {
            Object systemService = C442650HHg.LIZ().getSystemService("input_method");
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }
    }

    public static void LIZIZ(View view) {
        InputMethodManager inputMethodManager;
        if (view != null) {
            Object systemService = C442650HHg.LIZ().getSystemService("input_method");
            if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                inputMethodManager.showSoftInput(view, 1);
            }
        }
    }
}
