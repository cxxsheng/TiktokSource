package X;

import android.view.Display;
import android.view.WindowManager;

/* renamed from: X.0BSE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BSE {
    public static float LIZ() {
        if (LIZIZ() > 0.0f) {
            return 1000 / LIZIZ();
        }
        return 16.666668f;
    }

    public static float LIZIZ() {
        Display defaultDisplay;
        WindowManager windowManager = (WindowManager) C1621630sBy.LJI().getSystemService("window");
        if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            return defaultDisplay.getRefreshRate();
        }
        return 60;
    }
}
