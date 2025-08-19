package X;

import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: X.0aEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931420aEj {
    public final WindowManager LIZ;

    public final int LIZ() {
        int i;
        float f;
        WindowManager windowManager = this.LIZ;
        float f2 = 3.0f;
        if (windowManager != null) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getMetrics(displayMetrics);
            float f3 = displayMetrics.heightPixels;
            WindowManager windowManager2 = this.LIZ;
            if (windowManager2 != null) {
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                Display defaultDisplay = windowManager2.getDefaultDisplay();
                if (defaultDisplay != null) {
                    defaultDisplay.getMetrics(displayMetrics2);
                }
                f = displayMetrics2.density;
            } else {
                f = 3.0f;
            }
            i = (int) (f3 / f);
        } else {
            i = 570;
        }
        float f4 = i - 156;
        WindowManager windowManager3 = this.LIZ;
        if (windowManager3 != null) {
            DisplayMetrics displayMetrics3 = new DisplayMetrics();
            Display defaultDisplay2 = windowManager3.getDefaultDisplay();
            if (defaultDisplay2 != null) {
                defaultDisplay2.getMetrics(displayMetrics3);
            }
            f2 = displayMetrics3.density;
        }
        return (int) (f4 * f2);
    }

    public C931420aEj(WindowManager windowManager) {
        this.LIZ = windowManager;
    }
}
