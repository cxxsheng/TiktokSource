package X;

import com.bytedance.locallife.aweme.groupon.basic.data.NearbyC2CardState;
import com.bytedance.locallife.aweme.groupon.guesslike.data.ditoprotocol.GuessLikeNode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bgN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987000bgN extends C992170boi {
    public final C962920b3X LJIJI;

    @Override // X.C992170boi
    public final int LJJIIJ() {
        return 6;
    }

    @Override // X.C992170boi
    public final boolean LJJIIJZLJL() {
        return false;
    }

    @Override // X.C992170boi, X.InterfaceC992220bon
    public final void LIZLLL(NearbyC2CardState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        InterfaceC985750beM interfaceC985750beM = this.LIZ.h;
        if (interfaceC985750beM != null) {
            interfaceC985750beM.IB();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C987000bgN(C991430bnW context, GuessLikeNode node, C962920b3X c962920b3X) {
        super(context, node);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(node, "node");
        this.LJIJI = c962920b3X;
    }
}
