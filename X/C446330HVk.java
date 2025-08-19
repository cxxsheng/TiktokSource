package X;

import O.O;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C446330HVk {
    public static boolean LIZLLL() {
        try {
            if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().uiMode & 48) != 32) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.ut.sys1", "isDarkMode", "java/lang/Exception", ProfileManager.VERSION);
            C0HZA.LJ("SystemUtils", "isDarkModeEnabled: " + e);
            return false;
        }
    }

    public static boolean LJ() {
        String str = SystemProperties.get("ro.adb.secure");
        String str2 = SystemProperties.get("ro.debuggable");
        if (!"0".equals(str) && !ProfileManager.VERSION.equals(str2)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(Context context) {
        if (Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) <= 0) {
            return false;
        }
        return true;
    }

    public static Rect LIZ(Context context) {
        try {
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(C02ZK.LJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.WindowConfiguration"), "getBounds", new Class[0]), C02ZK.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.Configuration"), "windowConfiguration").get(context.getResources().getConfiguration()), new Object[0]);
            if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Rect) {
                return (Rect) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.sys1", "getDeviceRealRect", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("SystemUtils", O.C("[getRealRect]:", th.getLocalizedMessage()));
            return null;
        }
    }

    public static boolean LIZJ(Context context) {
        C0HZA.LJI("SystemUtils", "[isBottomNavigationBarShowing]");
        if (DeviceUtils.getNavigationBarHeight(context) == 0) {
            C0HZA.LJI("SystemUtils", "[isBottomNavigationBarShowing]return false because navigation bar height is 0");
            return false;
        }
        String str = Build.MANUFACTURER;
        if (!TextUtils.equals(str.toLowerCase(), "huawei") && !TextUtils.equals(str.toLowerCase(), "honor")) {
            if (TextUtils.equals(str.toLowerCase(), "xiaomi")) {
                if (Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
                    return false;
                }
                return true;
            }
            if (TextUtils.equals(str.toLowerCase(), "vivo")) {
                if (Settings.Secure.getInt(context.getContentResolver(), "navigation_gesture_on", 0) == 0) {
                    return false;
                }
                return true;
            }
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            int i = displayMetrics.heightPixels;
            int i2 = displayMetrics.widthPixels;
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics2);
            int i3 = displayMetrics2.heightPixels;
            int i4 = displayMetrics2.widthPixels;
            if (i3 > i4) {
                if (DeviceUtils.getNavigationBarHeight(context) + i3 > i) {
                    return false;
                }
            } else if (DeviceUtils.getNavigationBarHeight(context) + i4 > i2) {
                return false;
            }
            if (i2 - i4 <= 0 && i - i3 <= 0) {
                return false;
            }
            return true;
        }
        if (Settings.Global.getInt(context.getContentResolver(), "navigationbar_is_min", 0) != 0) {
            return false;
        }
        return true;
    }
}
