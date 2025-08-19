package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q3Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539540q3Z {
    public static int LIZ;

    public static int LJFF() {
        return LIZIZ().heightPixels;
    }

    public static int LJI() {
        return LIZIZ().widthPixels;
    }

    public static Resources LJ() {
        Application applicationLIZ;
        Resources resources;
        if (!C1482800oa3.LJI || (applicationLIZ = C1482800oa3.LIZ()) == null || (resources = applicationLIZ.getResources()) == null) {
            Resources resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem();
            Intrinsics.checkNotNullExpressionValue(resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem, "getSystem()");
            return resourcesCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem;
        }
        return resources;
    }

    public static DisplayMetrics LIZIZ() {
        Application applicationLIZ;
        Context applicationContext;
        Resources resources;
        DisplayMetrics displayMetrics;
        if (!AnnieConfigSettingKeys.ANNIE_METRICS_ADAPTER.LIZ().booleanValue()) {
            DisplayMetrics displayMetrics2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics2, "getSystem().displayMetrics");
            return displayMetrics2;
        }
        if (!C1482800oa3.LJI || (applicationLIZ = C1482800oa3.LIZ()) == null || (applicationContext = applicationLIZ.getApplicationContext()) == null || (resources = applicationContext.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            DisplayMetrics displayMetrics3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics3, "getSystem().displayMetrics");
            return displayMetrics3;
        }
        return displayMetrics;
    }

    public static int LJII() {
        Integer numValueOf;
        int i = LIZ;
        if (i != 0) {
            return i;
        }
        int iIntValue = 0;
        try {
            Resources resources = C1482800oa3.LIZ().getResources();
            Integer numValueOf2 = null;
            if (resources != null && (numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android"))) != null && numValueOf.intValue() > 0) {
                int iIntValue2 = numValueOf.intValue();
                Resources resources2 = C1482800oa3.LIZ().getResources();
                if (resources2 != null) {
                    numValueOf2 = Integer.valueOf(resources2.getDimensionPixelSize(iIntValue2));
                }
                Intrinsics.checkNotNull(numValueOf2);
                iIntValue = numValueOf2.intValue();
            }
            LIZ = iIntValue;
            return iIntValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.uti.res9", "gstabarhe", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static int LIZ(float f) {
        return (int) ((f * LIZIZ().density) + 0.5f);
    }

    public static float LJIIIZ(int i) {
        return i / LIZIZ().density;
    }

    public static DisplayMetrics LIZLLL(Context context) {
        WindowManager windowManager;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (context == null) {
            return displayMetrics;
        }
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
        } else {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            windowManager = (WindowManager) systemService;
        }
        if (windowManager == null) {
            return displayMetrics;
        }
        windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics;
    }

    public static float LJIIIIZZ(Context context) {
        int iIntValue = DisplayMetrics.DENSITY_DEVICE_STABLE;
        if (Build.VERSION.SDK_INT < 24 || DisplayMetrics.DENSITY_DEVICE_STABLE == 160) {
            try {
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{"ro.sf.lcd_density"});
                Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Int");
                iIntValue = ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.uti.res9", "gsysvzo", "java/lang/Exception", ProfileManager.VERSION);
                return 1.0f;
            }
        }
        if (iIntValue != 0 && context != null) {
            return context.getResources().getConfiguration().densityDpi / iIntValue;
        }
        return 1.0f;
    }

    public static Drawable LIZJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getDrawable(i);
    }
}
