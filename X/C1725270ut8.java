package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ut8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725270ut8 implements InterfaceC1725230ut4 {
    public final C1725470utS LIZ;

    @Override // X.InterfaceC1725230ut4
    public final PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.SEIZE;
    }

    @Override // X.InterfaceC1725230ut4
    public final boolean LIZ() {
        boolean zLIZ = true;
        if (this.LIZ.LJII.length() > 0) {
            zLIZ = C1900090zR6.LIZ(this.LIZ.LJIIIZ);
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TicklePlaySource hasDownloader exist: ");
        sb.append(zLIZ);
        sb.append(" lottieName: ");
        sb.append(this.LIZ.LJIIIIZZ);
        sb.append(" lastEmoji: ");
        sb.append(this.LIZ.LJII);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return zLIZ;
    }

    @Override // X.InterfaceC1725230ut4
    public final boolean LJ(InterfaceC1725230ut4 playSource) {
        Intrinsics.checkNotNullParameter(playSource, "playSource");
        return false;
    }

    public C1725270ut8(C1725470utS state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
    }
}
