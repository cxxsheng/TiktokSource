package X;

import android.app.Application;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ysK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878530ysK {
    public static int LIZ;
    public static int LIZIZ;

    public static void LIZ() {
        WindowManager windowManager;
        C1870220yev.LIZIZ();
        Application applicationLIZ = C1870230yew.LIZ.LIZ();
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
            CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.ut.scr55", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
