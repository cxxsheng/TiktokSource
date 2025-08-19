package X;

import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.WindowInsetsCompat;

/* renamed from: X.1Eg9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291621Eg9 {
    public static int LIZIZ(View view) {
        return view.getScrollIndicators();
    }

    public static WindowInsetsCompat LIZ(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        WindowInsetsCompat windowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(rootWindowInsets);
        windowInsetsCompat.setRootWindowInsets(windowInsetsCompat);
        windowInsetsCompat.copyRootViewBounds(view.getRootView());
        return windowInsetsCompat;
    }

    public static void LIZJ(View view, int i) {
        view.setScrollIndicators(i);
    }

    public static void LIZLLL(View view, int i, int i2) {
        view.setScrollIndicators(i, i2);
    }
}
