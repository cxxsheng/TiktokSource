package X;

import com.ss.android.ugc.aweme.rank.impl.common.PitayaTaskDepend;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ED, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ED implements C13EE {
    public static final C13ED LIZ = new C13ED();

    @Override // X.C13EE
    public final InterfaceC19932112s0 getDolphinFeaturesService() {
        return null;
    }

    @Override // X.C13EE
    public final C13DN getFeatureCenter() {
        return null;
    }

    @Override // X.C13EE
    public final InterfaceC19932112s0 registerFeatureService(C13EJ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // X.C13EE
    public final void registerSeqFeatureMessageHandler(C13EO c13eo, String appId, String business) {
        PitayaTaskDepend taskDepend = PitayaTaskDepend.LIZ;
        Intrinsics.checkNotNullParameter(taskDepend, "taskDepend");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(business, "business");
    }
}
