package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01k5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C461001k5 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ec.host.api.version.VersionUtils");
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getVersion", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance(), new Object[0]);
            ALogger.i("getEcomSaaSVersion", "versionClassName com.bytedance.android.ec.host.api.version.VersionUtils version " + objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.ge.saa11", "gecsaa2sve", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("getEcomSaaSVersion", "failed " + th.getMessage());
            return -1;
        }
    }
}
