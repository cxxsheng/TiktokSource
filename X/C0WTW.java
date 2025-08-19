package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WTW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WTW {
    public static Activity LIZ(Context context) {
        if (context == null || (context instanceof Application)) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return LIZ(((ContextWrapper) context).getBaseContext());
    }

    public static int LIZIZ(Context context) {
        WindowManager windowManager;
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
        } else {
            windowManager = (WindowManager) context.getSystemService("window");
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        int i = 0;
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
            i = displayMetrics.heightPixels;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.ScreenSizeCompat", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
            Display defaultDisplay2 = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            if (defaultDisplay2 != null) {
                defaultDisplay2.getSize(point);
                i = point.y;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return i;
        }
    }

    public static int LIZJ(Context context) throws Resources.NotFoundException {
        int dimensionPixelSize;
        boolean z;
        String str;
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        Rect rect = new Rect();
        Activity activityLIZ = LIZ(context);
        if (activityLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLIZ.getWindow()), rect);
            return Math.min(Math.max((LIZIZ(context) - C1621630sBy.LJJII()) - rect.height(), 0), dimensionPixelSize);
        }
        Resources resources2 = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources2, "config_showNavigationBar", "bool", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 > 0) {
            z = resources2.getBoolean(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2);
        } else {
            z = false;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"qemu.hw.mainkeys"});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ut.ScreenSizeCompat", "chdevhanavbar", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!ProfileManager.VERSION.equals(str)) {
            if ("0".equals(str)) {
                return dimensionPixelSize;
            }
            if (z) {
                return dimensionPixelSize;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair<X.C0WTX, X.C0WTX> LIZLLL(android.view.View r11, android.app.Activity r12, int r13, int r14, int r15) {
        /*
            Method dump skipped, instructions count: 216
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0WTW.LIZLLL(android.view.View, android.app.Activity, int, int, int):android.util.Pair");
    }
}
