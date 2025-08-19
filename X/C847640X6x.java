package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0X6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847640X6x {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZJ() {
        return Math.max(C1621630sBy.LJIL(), C1621630sBy.LJJI());
    }

    public static int LIZLLL() {
        return Math.min(C1621630sBy.LJIL(), C1621630sBy.LJJI());
    }

    @JvmStatic
    public static final boolean LJI() {
        if (C1621630sBy.LJI().getResources().getConfiguration().orientation == 1) {
            return true;
        }
        return false;
    }

    public static int LJII() {
        DisplayMetrics displayMetricsLJIILL = C1621630sBy.LJIILL(C1621630sBy.LJI());
        return Math.min(displayMetricsLJIILL.heightPixels, displayMetricsLJIILL.widthPixels);
    }

    @JvmStatic
    public static final int LJ() {
        if (C1621630sBy.LJI() != null && LJI()) {
            return Math.max(C1621630sBy.LJIL(), C1621630sBy.LJJI());
        }
        return Math.min(C1621630sBy.LJIL(), C1621630sBy.LJJI());
    }

    @JvmStatic
    public static final int LJFF() {
        if (C1621630sBy.LJI() != null && LJI()) {
            return Math.min(C1621630sBy.LJIL(), C1621630sBy.LJJI());
        }
        return Math.max(C1621630sBy.LJIL(), C1621630sBy.LJJI());
    }

    public static String LIZ() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && !StringsKt__StringsJVMKt.equals(str, "HUAWEI", true) && !StringsKt__StringsJVMKt.equals("HONOR", str, true)) {
            if (StringsKt__StringsJVMKt.equals(str, "XIAOMI", true)) {
                return "force_fsg_nav_bar";
            }
            if (StringsKt__StringsJVMKt.equals(str, "vivo", true)) {
                return "navigation_gesture_on";
            }
            if (StringsKt__StringsJVMKt.equals(str, "oppo", true)) {
                return "hide_navigationbar_enable";
            }
            if (StringsKt__StringsJVMKt.equals(str, "samsung", true)) {
                return "navigationbar_hide_bar_enabled";
            }
            if (StringsKt__StringsJVMKt.equals(str, "Nokia", true)) {
                if (Build.VERSION.SDK_INT < 28) {
                    return "navigation_bar_can_hiden";
                }
                return "swipe_up_to_switch_apps_enabled";
            }
        }
        return "navigationbar_is_min";
    }

    public static int LIZIZ(Context context) {
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (context instanceof Activity) {
                windowManager = ((Activity) context).getWindowManager();
            } else {
                Object systemService = context.getSystemService("window");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                windowManager = (WindowManager) systemService;
            }
            Intrinsics.checkNotNull(windowManager);
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display");
                Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
                return displayMetrics.heightPixels;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs_.uti.rep16", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
                int iLJ = LJ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iLJ;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vs_.uti.rep16", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
            return LJ();
        }
    }
}
