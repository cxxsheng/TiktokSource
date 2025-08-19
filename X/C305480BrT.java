package X;

import android.app.Activity;
import android.app.Application;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.utils.ApplicationUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0BrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305480BrT {
    public static int LIZ;
    public static int LIZIZ;

    public static int LIZIZ() {
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        LIZLLL();
        int i2 = LIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int LIZJ() {
        int i = LIZIZ;
        if (i > 0) {
            return i;
        }
        LIZLLL();
        int i2 = LIZIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static void LIZLLL() {
        WindowManager windowManager;
        Application applicationLIZ = ApplicationUtil.LIZ();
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
            CatcherTrace.reportThrowable(e, "c.b.lo.biz.com.ut.scr49", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static int LIZ(Activity activity) {
        if (activity == null) {
            return 0;
        }
        Window window = activity.getWindow();
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), rect);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 30) {
            Display display = activity.getDisplay();
            if (display != null) {
                display.getRealMetrics(displayMetrics);
            }
        } else {
            window.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        }
        return displayMetrics.heightPixels - rect.bottom;
    }
}
