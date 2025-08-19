package X;

import android.app.LoadedApk;
import android.content.pm.ApplicationInfo;
import android.content.res.CompatibilityInfo;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.mira.Mira;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0HqT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457740HqT {
    public static Class LIZ;
    public static Object LIZIZ;
    public static volatile Object LIZJ;

    public static String LIZ(ApplicationInfo applicationInfo) {
        if (HeliosOptimize.shouldSkip(101319, applicationInfo)) {
            return applicationInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101319, applicationInfo, objArr)) {
            return applicationInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(250043258);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = applicationInfo.packageName;
        heliosApiHook.postInvoke(101319, "android/content/pm/ApplicationInfo", "packageName", applicationInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static Object LIZIZ() throws IllegalAccessException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (LIZJ == null) {
            try {
                Object objLIZIZ = C457750HqU.LIZIZ();
                ApplicationInfo applicationInfo = Mira.LIZ.getApplicationInfo();
                Class<?> cls = objLIZIZ.getClass();
                Class[] clsArr = new Class[2];
                clsArr[0] = ApplicationInfo.class;
                if (LIZ == null) {
                    try {
                        LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.CompatibilityInfo");
                    } catch (ClassNotFoundException unused) {
                    }
                }
                clsArr[1] = LIZ;
                Object objInvoke = C02TI.LIZ(cls, "getPackageInfoNoCheck", clsArr).invoke(objLIZIZ, applicationInfo, null);
                Method methodLIZJ = C02TM.LIZJ(objInvoke.getClass(), "getCompatibilityInfo", new Class[0]);
                methodLIZJ.setAccessible(true);
                LIZJ = methodLIZJ.invoke(objInvoke, new Object[0]);
                if (LIZJ == null) {
                    if (LIZIZ == null) {
                        try {
                            if (LIZ == null) {
                                try {
                                    LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.CompatibilityInfo");
                                } catch (ClassNotFoundException unused2) {
                                }
                            }
                            LIZIZ = C02TL.LIZLLL(LIZ, "DEFAULT_COMPATIBILITY_INFO");
                        } catch (IllegalAccessException unused3) {
                        }
                    }
                    LIZJ = LIZIZ;
                }
            } catch (Exception unused4) {
            }
        }
        return LIZJ;
    }

    public static Object LIZJ() {
        CompatibilityInfo compatibilityInfo;
        if (LIZJ == null) {
            try {
                LoadedApk loadedApkLIZLLL = C457770HqW.LIZLLL(LIZ(Mira.LIZ.getApplicationInfo()));
                if (loadedApkLIZLLL == null) {
                    compatibilityInfo = null;
                } else {
                    compatibilityInfo = loadedApkLIZLLL.getCompatibilityInfo();
                }
                LIZJ = compatibilityInfo;
                if (LIZJ == null) {
                    if (LIZIZ == null) {
                        try {
                            if (LIZ == null) {
                                try {
                                    LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.res.CompatibilityInfo");
                                } catch (ClassNotFoundException unused) {
                                }
                            }
                            LIZIZ = C02TL.LIZLLL(LIZ, "DEFAULT_COMPATIBILITY_INFO");
                        } catch (IllegalAccessException unused2) {
                        }
                    }
                    LIZJ = LIZIZ;
                }
            } catch (Exception unused3) {
            }
        }
        return LIZJ;
    }
}
