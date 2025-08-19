package X;

import android.view.View;
import android.view.WindowInsets;

/* renamed from: X.1EgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291691EgG {
    public static void LIZJ(View view) {
        view.requestApplyInsets();
    }

    public static WindowInsets LIZ(View view, WindowInsets windowInsets) {
        return view.dispatchApplyWindowInsets(windowInsets);
    }

    public static WindowInsets LIZIZ(View view, WindowInsets windowInsets) {
        return view.onApplyWindowInsets(windowInsets);
    }
}
