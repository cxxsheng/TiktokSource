package X;

import com.bytedance.android.live.profit.fansclub.FansClubScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17NA, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17NA implements C07VH, C17W3 {
    public final RevenueInstanceScope a;
    public final InterfaceC1642330sjM b;
    public final InterfaceC1640640sgd c;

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

    public final DataCenter getDataCenter() {
        return this.b.getDataCenter();
    }

    @Override // X.C17W3
    public final void LJIILL() {
        FansClubScope.__ScopeImpl __scopeimpl = new FansClubScope.__ScopeImpl(this.a);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
    }

    public C17NA(RevenueInstanceScope instScope, InterfaceC1642330sjM roomDataService, InterfaceC1640640sgd vsService) {
        Intrinsics.checkNotNullParameter(instScope, "instScope");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(vsService, "vsService");
        this.a = instScope;
        this.b = roomDataService;
        this.c = vsService;
    }
}
