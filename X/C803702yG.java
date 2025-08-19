package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.locallife.ab.LocalLifeBcmChainConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C803702yG extends AbstractC8145030a {
    public static final C803702yG c = new C803702yG();
    public static final String d = "local_life_bcm_chain_gzip_type";

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return d;
    }

    @Override // X.AbstractC8145030a
    public final void LJIIIZ(C030M context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LocalLifeBcmChainConfig.LIZ().LIZIZ().contains(context.LIZ)) {
            this.a.LIZ(ProfileManager.VERSION);
        } else {
            this.a.LIZ("0");
        }
    }
}
