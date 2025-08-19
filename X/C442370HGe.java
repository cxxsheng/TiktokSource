package X;

import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442370HGe {
    public static final C442460HGn LIZ = new AbstractC442510HGs<Boolean>() { // from class: X.0HGn
        @Override // X.AbstractC442510HGs
        public final Boolean LIZ(Object[] objArr) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
                return Boolean.valueOf("harmony".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0])));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdinstall.uti.RomUtils$1", "c", "java/lang/Throwable", ProfileManager.VERSION);
                C0I9Q.LIZLLL("isn't harmony");
                return Boolean.FALSE;
            }
        }
    };

    public static String LIZ() {
        String strLIZIZ = LIZIZ("persist.pxr.product.forcename");
        if (TextUtils.isEmpty(strLIZIZ)) {
            strLIZIZ = LIZIZ("pxr.vendorhw.product.name");
        }
        if (TextUtils.isEmpty(strLIZIZ)) {
            return Build.PRODUCT;
        }
        return strLIZIZ;
    }

    public static boolean LJ() {
        int i = Build.VERSION.SDK_INT;
        if (i < 30) {
            if (i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean LJFF() {
        if (!"oppo".equalsIgnoreCase(Build.MANUFACTURER)) {
            String str = Build.BRAND;
            if (!"oppo".equalsIgnoreCase(str) && !"realme".equalsIgnoreCase(str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LJI() {
        String str = Build.DISPLAY;
        if ((TextUtils.isEmpty(str) || !str.contains("Flyme")) && !"flyme".equals(Build.USER)) {
            return false;
        }
        return true;
    }

    public static boolean LJIIIIZZ() {
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build").getName().length() <= 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.uti.rom4", "ismiu", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJIIIZ() {
        if (!Build.MANUFACTURER.equalsIgnoreCase("XIAOMI")) {
            String str = Build.BRAND;
            if (!str.equalsIgnoreCase("XIAOMI") && !str.equalsIgnoreCase("REDMI")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LJII() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("honor")) {
            String str2 = Build.MANUFACTURER;
            if ((TextUtils.isEmpty(str2) || !str2.toLowerCase().startsWith("honor")) && !"HONOR".equalsIgnoreCase(str2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LIZLLL() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
            String str = (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"ro.build.version.emui"});
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("honor# oldHonor device, version is");
                sb.append(str);
                C0I9Q.LIZ(StringBuilderCache.release(sb));
                return true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.uti.rom4", "hasHWVersion", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Honor# ");
            sb2.append(e.getMessage());
            C0I9Q.LIZJ(StringBuilderCache.release(sb2), e);
        }
        return false;
    }

    public static String LIZJ(String str) {
        return (String) C0H94.LIZ(str);
    }

    public static String LIZIZ(String str) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class, String.class), null, new Object[]{str, ""});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.uti.rom4", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }
}
