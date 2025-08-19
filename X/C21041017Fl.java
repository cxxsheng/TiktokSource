package X;

import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21041017Fl implements C07VH, InterfaceC1458120nwF {
    public final InterfaceC1487320ohL a;
    public RevenueDataScope b;

    @Override // X.C07VH
    public final void onStop() {
        RevenueDataScope revenueDataScope = this.b;
        if (revenueDataScope != null) {
            C21234017wV.LIZJ(revenueDataScope);
        }
        this.b = null;
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1487320ohL roomService = this.a;
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        ScopeManager.LIZ.getClass();
        RevenueDataScope.__ScopeImpl __scopeimpl = new RevenueDataScope.__ScopeImpl(ScopeManager.LJ);
        C21041217Fn c21041217Fn = new C21041217Fn();
        c21041217Fn.LIZ = new C21041117Fm(roomService.getDataCenter());
        __scopeimpl.setLinkDataScopeInstance(c21041217Fn);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        this.b = __scopeimpl;
    }

    public C21041017Fl(InterfaceC1487320ohL roomService) {
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = roomService;
    }
}
