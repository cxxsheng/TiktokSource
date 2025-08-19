package X;

import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Fk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21040917Fk implements C07VH, InterfaceC1650830sx4 {
    public final C20897116jG a;
    public RevenueDataScope b;

    @Override // X.InterfaceC1650830sx4
    public final RevenueDataScope d4() {
        return this.b;
    }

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
        C20897116jG livePlayScopeInstance = this.a;
        Intrinsics.checkNotNullParameter(livePlayScopeInstance, "livePlayScopeInstance");
        ScopeManager.LIZ.getClass();
        RevenueDataScope.__ScopeImpl __scopeimpl = new RevenueDataScope.__ScopeImpl(ScopeManager.LJ);
        C21041217Fn c21041217Fn = new C21041217Fn();
        C21041117Fm c21041117Fm = livePlayScopeInstance.LIZ;
        if (c21041117Fm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataCenter");
            c21041117Fm = null;
        }
        Intrinsics.checkNotNullParameter(c21041117Fm, "<set-?>");
        c21041217Fn.LIZ = c21041117Fm;
        __scopeimpl.setLinkDataScopeInstance(c21041217Fn);
        __scopeimpl.__buildScope();
        C21234017wV.LIZ(__scopeimpl);
        this.b = __scopeimpl;
    }

    public C21040917Fk(C20897116jG livePlayScopeInstance) {
        Intrinsics.checkNotNullParameter(livePlayScopeInstance, "livePlayScopeInstance");
        this.a = livePlayScopeInstance;
    }
}
