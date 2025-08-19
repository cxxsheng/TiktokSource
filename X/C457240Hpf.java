package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Hpf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457240Hpf {
    public static volatile C457240Hpf LIZIZ;
    public final String LIZ;

    public C457240Hpf() {
        try {
            if (System.getProperty("java.vm.name") == null || !System.getProperty("java.vm.name").toLowerCase().contains("lemur")) {
                if (System.getProperty("ro.yunos.version") == null) {
                    return;
                }
            }
            String strLIZ = LIZ("ro.aliyun.clouduuid");
            this.LIZ = strLIZ;
            if (TextUtils.isEmpty(strLIZ)) {
                this.LIZ = LIZ("ro.sys.aliyun.clouduuid");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.loa.AliYunUUIDHandler", "isAliYunOs", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static String LIZ(String str) {
        try {
            return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class, String.class), null, new Object[]{str, "false"});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.loa.AliYunUUIDHandler", "gsyspro1", "java/lang/Exception", ProfileManager.VERSION);
            return "false";
        }
    }
}
