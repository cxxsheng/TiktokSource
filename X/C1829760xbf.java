package X;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;

/* renamed from: X.0xbf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1829760xbf {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        Object systemService = context.getSystemService("input_method");
        if (!(systemService instanceof InputMethodManager)) {
            systemService = null;
        }
        InputMethodManager inputMethodManager = (InputMethodManager) systemService;
        if (inputMethodManager != null && inputMethodManager.isAcceptingText()) {
            return true;
        }
        return false;
    }
}
