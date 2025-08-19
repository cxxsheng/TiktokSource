package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;

/* renamed from: X.0HKT, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HKT {
    public static int LIZ = 1;
    public static int LIZIZ;

    public static boolean LJ(long j, long j2) {
        return (j & j2) != 0;
    }

    public static int LIZLLL() {
        boolean zBooleanValue;
        int i;
        if (C2378381Hwn.LLL == 1 && (i = LIZIZ) > 0) {
            return i;
        }
        try {
            boolean zBooleanValue2 = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils").getMethod("isUserAgreePrivacyPolicy", new Class[0]), null, new Object[0])).booleanValue();
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("TTVideoEngineUtils", "isUserAgreePrivacyPolicy:" + zBooleanValue2);
            }
            if (!zBooleanValue2) {
                return 1;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ut.ttv5", "gsen2sce", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("TTVideoEngineUtils", "get PrivacyPolicy failed:" + e.toString());
            }
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName == null) {
                return -1;
            }
            try {
                boolean zBooleanValue3 = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService").getMethod("isTeenModeON", new Class[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("teenModeService", new Class[0]), null, new Object[0]), new Object[0])).booleanValue();
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d("TTVideoEngineUtils", "isTeenModeOn:" + zBooleanValue3);
                }
                if (zBooleanValue3) {
                    return 2;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.tt.ut.ttv5", "gsen2sce", "java/lang/Exception", ProfileManager.VERSION);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.e("TTVideoEngineUtils", "get teenModeService failed:" + e2.toString());
                }
            }
            try {
                zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService").getMethod("isGuestMode", new Class[0]), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("businessService", new Class[0]), null, new Object[0]), new Object[0])).booleanValue();
                TTVideoEngineLog.d("TTVideoEngineUtils", "isGuestMode:" + zBooleanValue);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.tt.ut.ttv5", "gsen2sce", "java/lang/Exception", ProfileManager.VERSION);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.e("TTVideoEngineUtils", "get businessService failed:" + e3.toString());
                }
            }
            if (!zBooleanValue) {
                return -1;
            }
            return 3;
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.s.tt.ut.ttv5", "gsen2sce", "java/lang/Exception", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.e("TTVideoEngineUtils", "get ComplianceServiceProvider failed:" + e4.toString());
            }
            return -1;
        }
    }

    public static String LIZ(String str) {
        if (LIZ == 1 && !TextUtils.isEmpty(str) && str.startsWith("http://")) {
            TTVideoEngineLog.i("TTVideoEngineUtils", "fetch api need replace https");
            return str.replaceFirst("http://", "https://");
        }
        return str;
    }

    public static void LIZJ(Object obj, ArrayList arrayList) {
        if (arrayList != null && arrayList.size() < 100) {
            arrayList.add(obj);
        }
    }

    public static void LIZIZ(Object obj, int i, ArrayList arrayList) {
        if (arrayList != null && i >= 0 && arrayList.size() < i) {
            arrayList.add(obj);
        }
    }
}
