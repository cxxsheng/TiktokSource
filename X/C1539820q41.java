package X;

import android.app.Application;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0q41, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539820q41 {
    public static int LIZ;
    public static int LIZIZ;

    public static int LIZ() {
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        LIZJ();
        int i2 = LIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int LIZIZ() {
        int i = LIZIZ;
        if (i > 0) {
            return i;
        }
        LIZJ();
        int i2 = LIZIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static void LIZJ() {
        WindowManager windowManager;
        C1533980pub.LIZJ();
        Application applicationLIZ = C1516420pSH.LIZ.LIZ();
        if (applicationLIZ == null) {
            return;
        }
        try {
            Object systemService = applicationLIZ.getSystemService("window");
            if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                if (defaultDisplay == null) {
                    return;
                }
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                LIZ = point.y;
                LIZIZ = point.x;
                return;
            }
            DisplayMetrics displayMetrics = applicationLIZ.getResources().getDisplayMetrics();
            LIZ = displayMetrics.heightPixels;
            LIZIZ = displayMetrics.widthPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.cu.ut.scr49", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
