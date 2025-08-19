package X;

import android.app.Activity;
import android.view.inputmethod.InputMethodManager;

/* renamed from: X.0SLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723950SLe {
    public static void LIZ(Activity activity) {
        InputMethodManager inputMethodManager;
        if (activity != null && activity.getCurrentFocus() != null && (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(activity.getCurrentFocus().getWindowToken(), 0);
        }
    }
}
