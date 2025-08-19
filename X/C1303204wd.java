package X;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* renamed from: X.04wd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1303204wd {
    public static void LIZ(Context context, EditText editText) {
        C1582890rBU.LIZJ("KeyBoardUtil.hideSoftKeyBoard", true);
        if (context != null && editText != null) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    public static void LIZIZ(Context context, EditText editText) {
        C1582890rBU.LIZJ("KeyBoardUtil.showSoftKeyBoard", true);
        if (context == null) {
            return;
        }
        ((InputMethodManager) context.getSystemService("input_method")).showSoftInput(editText, 1);
    }
}
