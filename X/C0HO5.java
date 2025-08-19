package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HO5, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HO5 extends C0HOC<Boolean> {
    @Override // X.C0HOC
    public final Boolean LIZ(Object[] objArr) {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
            return Boolean.valueOf("harmony".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0])));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.kite_device.uti.RomUtils$1", "c", "java/lang/Throwable", ProfileManager.VERSION);
            C0HQY.LIZIZ("[kite] ", "isn't harmony");
            return Boolean.FALSE;
        }
    }
}
