package X;

import android.view.View;
import android.view.WindowInsetsController;
import androidx.core.view.WindowInsetsControllerCompat;

/* renamed from: X.1EgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2291671EgE {
    public static int LIZ(View view) {
        return view.getImportantForContentCapture();
    }

    public static CharSequence LIZIZ(View view) {
        return view.getStateDescription();
    }

    public static boolean LIZLLL(View view) {
        return view.isImportantForContentCapture();
    }

    public static WindowInsetsControllerCompat LIZJ(View view) {
        WindowInsetsController windowInsetsController = view.getWindowInsetsController();
        if (windowInsetsController != null) {
            return new WindowInsetsControllerCompat(windowInsetsController);
        }
        return null;
    }

    public static void LJ(View view, int i) {
        view.setImportantForContentCapture(i);
    }

    public static void LJFF(View view, CharSequence charSequence) {
        view.setStateDescription(charSequence);
    }
}
