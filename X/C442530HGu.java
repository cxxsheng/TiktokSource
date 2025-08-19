package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C442530HGu {
    public static final C442520HGt LIZ = new AbstractC442510HGs<Boolean>() { // from class: X.0HGt
        @Override // X.AbstractC442510HGs
        public final Boolean LIZ(Object[] objArr) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.system.BuildEx");
                return Boolean.valueOf("harmony".equals(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getOsBrand", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[0])));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.uti.RomUtils$1", "c", "java/lang/Throwable", ProfileManager.VERSION);
                return Boolean.FALSE;
            }
        }
    };
}
