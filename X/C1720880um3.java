package X;

import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players.PlaySourceRacePolicy;
import com.ss.android.ugc.aweme.im.sdk.resource.DropDownAnimate;
import com.ss.android.ugc.aweme.im.sdk.resource.KeywordAnimate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0um3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1720880um3 implements InterfaceC1725230ut4 {
    public final DropDownAnimate LIZ;

    @Override // X.InterfaceC1725230ut4
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1725230ut4
    public final PlaySourceRacePolicy LIZJ() {
        return PlaySourceRacePolicy.MERGE_SEIZE;
    }

    public C1720880um3(KeywordAnimate forwardSource) {
        Intrinsics.checkNotNullParameter(forwardSource, "forwardSource");
        this.LIZ = forwardSource;
    }

    @Override // X.InterfaceC1725230ut4
    public final boolean LJ(InterfaceC1725230ut4 playSource) {
        Intrinsics.checkNotNullParameter(playSource, "playSource");
        if (!(playSource instanceof C1720880um3)) {
            return false;
        }
        return Intrinsics.areEqual(((C1720880um3) playSource).LIZ.LIZ(), this.LIZ.LIZ());
    }
}
