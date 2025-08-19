package X;

import com.bytedance.android.live.profit.vip.VipScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17HA, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17HA implements C07VH, C17W3 {
    public final RevenueInstanceScope a;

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
        VipScope.__ScopeImpl __scopeimpl = new VipScope.__ScopeImpl(this.a);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
    }

    public C17HA(RevenueInstanceScope instScope) {
        Intrinsics.checkNotNullParameter(instScope, "instScope");
        this.a = instScope;
    }
}
