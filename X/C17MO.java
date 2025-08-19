package X;

import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.livesdk.rank.RankScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17MO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17MO implements C07VH, C17W3 {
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
        RankScope.__ScopeImpl __scopeimpl = new RankScope.__ScopeImpl(this.a);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
    }

    public C17MO(RevenueInstanceScope instanceScope, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(instanceScope, "instanceScope");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = instanceScope;
        this.b = roomDataService;
    }
}
