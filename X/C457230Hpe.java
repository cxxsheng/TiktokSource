package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Hpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457230Hpe implements C0IC6 {
    public static C457230Hpe LIZIZ;
    public final String LIZ;

    @Override // X.C0IC6
    public final String LIZ() {
        return this.LIZ;
    }

    public C457230Hpe() {
        try {
            if (System.getProperty("java.vm.name") == null || !System.getProperty("java.vm.name").toLowerCase().contains("lemur")) {
                if (System.getProperty("ro.yunos.version") == null) {
                    return;
                }
            }
            String strLIZIZ = LIZIZ("ro.aliyun.clouduuid");
            this.LIZ = strLIZIZ;
            if (TextUtils.isEmpty(strLIZIZ)) {
                this.LIZ = LIZIZ("ro.sys.aliyun.clouduuid");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AliYunUUIDHandler", "isAliYunOs", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static String LIZIZ(String str) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class, String.class), null, new Object[]{str, "false"});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.com.app1.AliYunUUIDHandler", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
            return "false";
        }
    }
}
