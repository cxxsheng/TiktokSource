package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.util.RomUtils;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0q3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1539780q3x {
    public static final /* synthetic */ int LIZ = 0;

    public static int LJFF() {
        Resources resourcesLJ = C1539540q3Z.LJ();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesLJ, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return resourcesLJ.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static int LJ() {
        DisplayMetrics displayMetrics;
        Application applicationLIZ;
        Context applicationContext;
        Resources resources;
        if (!AnnieConfigSettingKeys.ANNIE_METRICS_ADAPTER.LIZ().booleanValue()) {
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics, "getSystem().displayMetrics");
        } else if (!C1482800oa3.LJI || (applicationLIZ = C1482800oa3.LIZ()) == null || (applicationContext = applicationLIZ.getApplicationContext()) == null || (resources = applicationContext.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
            Intrinsics.checkNotNullExpressionValue(displayMetrics, "getSystem().displayMetrics");
        }
        return displayMetrics.heightPixels;
    }

    public static int LIZLLL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static boolean LIZ(Context context) throws Resources.NotFoundException {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "config_showNavigationBar", "bool", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            z = resources.getBoolean(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            z = false;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"qemu.hw.mainkeys"});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.String");
            str = (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann.uti.scr55", "chdevhanavbar", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Intrinsics.areEqual(ProfileManager.VERSION, str)) {
            return false;
        }
        if (Intrinsics.areEqual("0", str)) {
            return true;
        }
        return z;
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
            Intrinsics.checkNotNullExpressionValue(windowManager, "{\n            if (contex…r\n            }\n        }");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.Display");
                Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(\"android.view.Display\")");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getRealMetrics", DisplayMetrics.class), defaultDisplay, new Object[]{displayMetrics});
                return displayMetrics.heightPixels;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.uti.scr55", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
                int iLJ = LJ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iLJ;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ann.uti.scr55", "gfuscrhe", "java/lang/Exception", ProfileManager.VERSION);
            return LJ();
        }
    }

    public static int LIZJ(Context context) {
        int dimensionPixelSize;
        if (context == null) {
            return 0;
        }
        if (((Boolean) RomUtils.LIZ.getValue()).booleanValue() && Settings.Global.getInt(context.getContentResolver(), "hide_gesture_line", 0) == 1) {
            return 0;
        }
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "navigation_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        } else {
            dimensionPixelSize = 0;
        }
        Rect rect = new Rect();
        if (context instanceof Activity) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()), rect);
            return RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast((LIZIZ(context) - LJFF()) - rect.height(), 0), dimensionPixelSize);
        }
        if (!LIZ(context)) {
            return 0;
        }
        return dimensionPixelSize;
    }
}
