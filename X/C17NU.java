package X;

import com.bytedance.android.live.profit.vote.VoteScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17NU, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NU implements C07VH, C17W3 {
    public final RevenueInstanceScope a;
    public final InterfaceC1642330sjM b;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
        Integer numLJI;
        IRoom room = this.b.getRoom();
        C17NX c17nxLIZ = C20470514we.LIZ();
        if ((c17nxLIZ == null || (numLJI = c17nxLIZ.LJI()) == null || numLJI.intValue() >= 1) && !room.isMediaRoom() && !room.isStar() && !room.isKoiRoom()) {
            VoteScope.__ScopeImpl __scopeimpl = new VoteScope.__ScopeImpl(this.a);
            __scopeimpl.__buildScope();
            C21234017wV.LIZ(__scopeimpl);
        }
    }

    public C17NU(RevenueInstanceScope scope, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = scope;
        this.b = roomDataService;
    }
}
