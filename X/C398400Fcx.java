package X;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.ArrayList;

/* renamed from: X.0Fcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398400Fcx {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new ArrayList(2);
        C842950WvK.LIZIZ(73.0f);
    }

    public static void LIZ(View view) {
        InputMethodManager inputMethodManager;
        if (view != null && (inputMethodManager = (InputMethodManager) view.getContext().getApplicationContext().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }
}
