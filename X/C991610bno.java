package X;

import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991610bno extends C992170boi {
    @Override // X.C992170boi
    public final int LJJIIJ() {
        return Integer.MIN_VALUE;
    }

    @Override // X.C992170boi
    public final boolean LJJIIJZLJL() {
        return false;
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LIZLLL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C991710bny c991710bny = this.LIZ.g;
        if (c991710bny != null && c991710bny.LJIIJ > 0 && c991710bny.LJI == 2) {
            c991710bny.LIZ.stopScroll();
        }
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LJII(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.LJII(contextState);
        Map<String, Object> mapLIZIZ = this.LIZIZ.LIZIZ();
        if (mapLIZIZ != null && Intrinsics.areEqual(mapLIZIZ.get("has_more"), Boolean.TRUE)) {
            this.LIZ.a.tryLoadMore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C991610bno(C991430bnW context, GuessLikeNode node) {
        super(context, node);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
    }
}
