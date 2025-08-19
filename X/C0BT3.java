package X;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0BT3, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BT3 {
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static int LIZ(Context context) {
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        LIZJ(context);
        int i2 = LIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int LIZIZ(Context context) {
        int i = LIZIZ;
        if (i > 0) {
            return i;
        }
        LIZJ(context);
        int i2 = LIZIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static void LIZJ(Context context) {
        WindowManager windowManager;
        try {
            Object systemService = context.getSystemService("window");
            if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                if (defaultDisplay == null) {
                    return;
                }
                defaultDisplay.getRealSize(point);
                LIZ = point.y;
                LIZIZ = point.x;
                return;
            }
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            LIZ = displayMetrics.heightPixels;
            LIZIZ = displayMetrics.widthPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.inf7.ut.scr55", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
