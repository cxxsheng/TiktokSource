package X;

import com.bytedance.android.live.profit.format.ProfitFormatScope;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;

/* renamed from: X.17QZ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17QZ implements C07VH, InterfaceC1610706Cg {
    public ProfitFormatScope a;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        ProfitFormatScope.__ScopeImpl __scopeimpl = new ProfitFormatScope.__ScopeImpl(RevenueGlobalScope.Companion);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        this.a = __scopeimpl;
    }
}
