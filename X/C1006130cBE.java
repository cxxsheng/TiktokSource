package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;

/* renamed from: X.0cBE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1006130cBE {
    public static int LIZ = -1;
    public static boolean LIZIZ;

    public static boolean LIZLLL(double d, double d2) {
        return d >= -90.0d && d <= 90.0d && d2 >= -180.0d && d2 <= 180.0d;
    }

    public static boolean LIZ() {
        Keva repo;
        try {
            PoiSetting poiSettingLIZ = C16KL.LIZ();
            if (poiSettingLIZ == null) {
                poiSettingLIZ = C16IF.LIZ;
            }
            int iIntValue = poiSettingLIZ.LJIJ().intValue();
            if (iIntValue == 0 || (repo = Keva.getRepo("poi_repo")) == null) {
                return true;
            }
            long j = repo.getLong("show_location_dialog_time", 0L);
            if (j == 0) {
                return true;
            }
            if (System.currentTimeMillis() - j > iIntValue * 86400000) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.loc2.loc10", "cansloc1di", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return true;
        }
    }

    public static boolean LIZIZ() {
        Keva repo;
        try {
            PoiSetting poiSettingLIZ = C16KL.LIZ();
            if (poiSettingLIZ == null) {
                poiSettingLIZ = C16IF.LIZ;
            }
            int iIntValue = poiSettingLIZ.LJIJ().intValue();
            if (iIntValue == 0 || (repo = Keva.getRepo("poi_repo")) == null) {
                return true;
            }
            long j = repo.getLong("show_location_setting_dialog_time", 0L);
            if (j == 0) {
                return true;
            }
            if (System.currentTimeMillis() - j > iIntValue * 86400000) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.loc2.loc10", "cansloc1setdi", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return true;
        }
    }

    public static boolean LIZJ(Activity activity) {
        if (!HeliosOptimize.shouldSkip(102609, activity)) {
            Object[] objArr = {"android.permission.ACCESS_FINE_LOCATION"};
            if (!HeliosOptimize.shouldSkip(102609, activity, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Z");
                extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(133600916));
                extraInfo.setHashTokenValue(133600916);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(102609, "android/app/Activity", "shouldShowRequestPermissionRationale", activity, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                }
            }
        }
        return activity.shouldShowRequestPermissionRationale("android.permission.ACCESS_FINE_LOCATION");
    }

    public static void LJ(Activity activity, C0L2B c0l2b) {
        if (activity != null && LIZ == 0) {
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (companion.isLocationPermissionsGranted() && companion.isLocationServiceEnabled()) {
                LIZ = -1;
                c0l2b.onPermissionGranted();
            }
        }
    }
}
