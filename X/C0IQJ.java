package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.updatesdk.service.appmgr.bean.a;
import java.lang.reflect.Method;
import java.util.Locale;

/* renamed from: X.0IQJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQJ {
    public static Class<?> LIZ = null;
    public static Method LIZIZ = null;
    public static Method LIZJ = null;
    public static Method LIZLLL = null;
    public static Method LJ = null;
    public static int LJFF = 33554432;

    public static void LIZIZ(Object obj, String str) {
        LJ(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK, obj, "JAJMediaCodec", str);
    }

    public static void LIZ(Object obj, String str, String str2) {
        LJ(67108864, obj, str, str2);
    }

    public static void LIZJ(Object obj, String str, String str2) {
        LJ(42926080, obj, str, str2);
    }

    public static void LIZLLL(Object obj, String str, String str2) {
        LJ(50331648, obj, str, str2);
    }

    public static void LJ(int i, Object obj, String str, String str2) {
        int iHashCode;
        if (i < (LJFF & (-65536))) {
            return;
        }
        if (LIZ == null) {
            try {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.ttvideoengine.utils.TTVideoEngineLog");
                LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    LIZJ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("d", String.class, String.class);
                    LIZIZ = LIZ.getMethod("i", String.class, String.class);
                    LIZLLL = LIZ.getMethod("w", String.class, String.class);
                    LJ = LIZ.getMethod("e", String.class, String.class);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.ut.AVLogger", "l", "java/lang/Exception", ProfileManager.VERSION);
                LIZ = null;
                return;
            }
        }
        Locale locale = Locale.US;
        Object[] objArr = new Object[3];
        objArr[0] = str;
        if (obj == null) {
            iHashCode = 0;
        } else {
            iHashCode = obj.hashCode();
        }
        objArr[1] = Integer.valueOf(iHashCode);
        objArr[2] = str2;
        String str3 = String.format(locale, "<%s,%x>%s", objArr);
        try {
            if (i != 0 && i != 16777216) {
                if (i != 33554432 && i != 34603008 && i != 42860544 && i != 42926080) {
                    if (i != 50331648) {
                        if (i == 67108864) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LJ, LIZ, new Object[]{"ttmj", str3});
                            return;
                        }
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZLLL, LIZ, new Object[]{"ttmj", str3});
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZIZ, LIZ, new Object[]{"ttmj", str3});
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(LIZJ, LIZ, new Object[]{"ttmj", str3});
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.ttm2.ut.AVLogger", "l", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
