package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;

/* renamed from: X.0RhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C706790RhC {
    public static int LIZ = -1;
    public static int LIZIZ;

    public static int LIZJ(Context context) {
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.x;
    }

    public static int LIZLLL(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize;
        int i = LIZIZ;
        if (i != 0) {
            return i;
        }
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        LIZIZ = dimensionPixelSize;
        return dimensionPixelSize;
    }

    public static void LJ(Activity activity) {
        if (ToolUtils.isFlyme()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(activity.getWindow(), 67108864);
            return;
        }
        Window window = activity.getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), OpenOptimizeTakePhotoMaxH.OPTION_H);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
    
        if (r7 == false) goto L14;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(android.content.Context r9) {
        /*
            java.lang.String r5 = "1"
            android.content.res.Resources r2 = r9.getResources()
            java.lang.String r1 = "bool"
            java.lang.String r0 = "config_showNavigationBar"
            java.lang.String r4 = "android"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(r2, r0, r1, r4)
            r8 = 0
            if (r0 <= 0) goto L18
            boolean r7 = r2.getBoolean(r0)
            goto L19
        L18:
            r7 = 0
        L19:
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L47
            java.lang.String r2 = "get"
            r3 = 1
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L47
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r8] = r0     // Catch: java.lang.Exception -> L47
            java.lang.reflect.Method r2 = r6.getMethod(r2, r1)     // Catch: java.lang.Exception -> L47
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L47
            java.lang.String r0 = "qemu.hw.mainkeys"
            r1[r8] = r0     // Catch: java.lang.Exception -> L47
            java.lang.Object r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r6, r1)     // Catch: java.lang.Exception -> L47
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> L47
            boolean r0 = r5.equals(r1)     // Catch: java.lang.Exception -> L47
            if (r0 != 0) goto L53
            java.lang.String r0 = "0"
            boolean r0 = r0.equals(r1)     // Catch: java.lang.Exception -> L47
            if (r0 == 0) goto L51
            goto L54
        L47:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.s.a.u.aw.sho.uti.cor11"
            java.lang.String r0 = "chdevhanavbar"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
        L51:
            if (r7 != 0) goto L54
        L53:
            return r8
        L54:
            android.content.res.Resources r2 = r9.getResources()
            java.lang.String r1 = "navigation_bar_height"
            java.lang.String r0 = "dimen"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(r2, r1, r0, r4)
            if (r0 <= 0) goto L66
            int r8 = r2.getDimensionPixelSize(r0)
        L66:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C706790RhC.LIZ(android.content.Context):int");
    }

    public static int LIZIZ(Context context) {
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        if (context == null) {
            return 0;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                if (defaultDisplay != null) {
                    defaultDisplay.getRealSize(point);
                    LIZ = point.y;
                }
            } else {
                LIZ = context.getResources().getDisplayMetrics().heightPixels;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.cor11", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
        }
        int i2 = LIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }
}
