package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.rank.impl.common.PitayaTaskDepend;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13EC, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13EC implements C13EE {
    public static final C13EC LIZIZ = new C13EC();
    public static C13EE LIZ = C13ED.LIZ;

    @Override // X.C13EE
    public final InterfaceC19932112s0 getDolphinFeaturesService() {
        return LIZ().getDolphinFeaturesService();
    }

    @Override // X.C13EE
    public final C13DN getFeatureCenter() {
        return LIZ().getFeatureCenter();
    }

    public static C13EE LIZ() throws IllegalAccessException, InstantiationException {
        C13EE c13ee;
        Object objNewInstance;
        if (!Intrinsics.areEqual(LIZ, C13ED.LIZ)) {
            return LIZ;
        }
        try {
            objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.dolphin_core.rerank.DolphinRealService").newInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.dolphin_api.DolphinService", "getRealImpl", "java/lang/Exception", ProfileManager.VERSION);
            c13ee = C13ED.LIZ;
        }
        if (objNewInstance != null) {
            c13ee = (C13EE) objNewInstance;
            LIZ = c13ee;
            return c13ee;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.dolphin_api.IDolphinService");
    }

    @Override // X.C13EE
    public final InterfaceC19932112s0 registerFeatureService(C13EJ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return LIZ().registerFeatureService(config);
    }

    @Override // X.C13EE
    public final void registerSeqFeatureMessageHandler(C13EO c13eo, String appId, String business) {
        PitayaTaskDepend taskDepend = PitayaTaskDepend.LIZ;
        Intrinsics.checkNotNullParameter(taskDepend, "taskDepend");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(business, "business");
        LIZ().registerSeqFeatureMessageHandler(taskDepend, appId, business);
    }
}
