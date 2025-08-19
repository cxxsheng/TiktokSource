package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.IBdpRuntimeProvider;
import com.bytedance.caijing.sdk.infra.base.core.di.CJPluginAbilityService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11GW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11GW implements CJPluginAbilityService {
    public final String a = "CJPluginAbilityServiceI";

    @Override // com.bytedance.caijing.sdk.infra.base.core.di.CJPluginAbilityService
    public final IBdpRuntimeProvider getPluginRuntimeProvider() {
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.cjplugin.CJPluginProvider").newInstance();
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.bytedance.bdp.bdpbase.manager.IBdpRuntimeProvider");
            return (IBdpRuntimeProvider) objNewInstance;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.cjp.hos1.cjp12", "gplurunpro8", "java/lang/Throwable", ProfileManager.VERSION);
            CJHelper.LIZJ().e(this.a, "get plugin provider fail:" + th);
            return null;
        }
    }
}
