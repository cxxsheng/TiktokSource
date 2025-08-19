package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* renamed from: X.0zM6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896990zM6 {
    public static void LIZ(View view) {
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}
