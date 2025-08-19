package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0ZXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905430ZXe {
    public static void LIZ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("linkNativeLibs", String.class, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("INSTANCE").get(null), new Object[]{"texturerender_native", "effect"});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pl.vr.NativeLibLinker", "linkNativeLib", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
