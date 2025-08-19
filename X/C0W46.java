package X;

import android.content.Context;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* renamed from: X.0W46, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W46 {
    public static int LIZ(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            return displayMetrics.heightPixels;
        }
        return 0;
    }

    public static int LIZIZ(Context context) {
        int i;
        int iLIZ = LIZ(context);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        int i2 = 0;
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            i = displayMetrics.heightPixels;
        } else {
            i = 0;
        }
        if (iLIZ != i) {
            int i3 = Settings.Secure.getInt(context.getContentResolver(), "navigation_gesture_on", 0);
            int i4 = Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 0);
            if (i3 == 0 && i4 == 0) {
                int iLIZ2 = LIZ(context);
                WindowManager windowManager2 = (WindowManager) context.getSystemService("window");
                if (windowManager2 != null) {
                    Display defaultDisplay2 = windowManager2.getDefaultDisplay();
                    DisplayMetrics displayMetrics2 = new DisplayMetrics();
                    defaultDisplay2.getMetrics(displayMetrics2);
                    i2 = displayMetrics2.heightPixels;
                }
                return iLIZ2 - i2;
            }
        }
        return 0;
    }
}
