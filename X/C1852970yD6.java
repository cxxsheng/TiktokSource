package X;

import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yD6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852970yD6 extends SkylightVHComponent<C1853070yDG> implements InterfaceC1851900yBN {
    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        return true;
    }

    @Override // X.InterfaceC1851900yBN
    public final boolean LIZ() {
        return CloseFriendsRelationService.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1851900yBN
    public final boolean LJIIIZ() {
        return C8284035j.LIZ();
    }

    @Override // X.InterfaceC1851900yBN
    public final void LIZJ(boolean z) {
        InterfaceC1401760mTL interfaceC1401760mTL = (InterfaceC1401760mTL) LJJJZ(InterfaceC1401760mTL.class);
        if (interfaceC1401760mTL != null) {
            interfaceC1401760mTL.LIZJ(true);
        }
    }

    @Override // X.InterfaceC1851900yBN
    public final boolean LJJIJIIJIL(C1852870yCw model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (LJIIZILJ(model) != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1851900yBN
    public final int LJIIZILJ(C1852870yCw model) {
        SkylightColorRingInfo skylightColorRingInfoLJJIIZI;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1406130maO interfaceC1406130maO = (InterfaceC1406130maO) LJJJZ(InterfaceC1406130maO.class);
        if (interfaceC1406130maO != null && (skylightColorRingInfoLJJIIZI = interfaceC1406130maO.LJJIIZI(model)) != null) {
            return C1853500yDx.LIZIZ.LJIIJ(ColorRingScene.SKY_LINE, skylightColorRingInfoLJJIIZI);
        }
        return 0;
    }

    @Override // X.AbstractC1852350yC6
    public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        SkylightColorRingInfo skylightColorRingInfoLJJIIZI = null;
        if (!(c0bii instanceof C1852870yCw)) {
            return null;
        }
        InterfaceC1406130maO interfaceC1406130maO = (InterfaceC1406130maO) LJJJZ(InterfaceC1406130maO.class);
        if (interfaceC1406130maO != null) {
            skylightColorRingInfoLJJIIZI = interfaceC1406130maO.LJJIIZI((C1852870yCw) c0bii);
        }
        C1853070yDG c1853070yDG = new C1853070yDG(0);
        c1853070yDG.LIZ = skylightColorRingInfoLJJIIZI;
        return c1853070yDG;
    }
}
