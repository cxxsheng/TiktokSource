package X;

import com.bytedance.android.live.incentive.core.IncentiveScope;
import com.bytedance.android.live.recharge.core.RechargeScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21161117kk implements C07VH, InterfaceC21161617kp {
    public final RechargeScope a;
    public IncentiveScope b;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        IncentiveScope.__ScopeImpl __scopeimpl = new IncentiveScope.__ScopeImpl(this.a);
        __scopeimpl.__buildScope();
        this.b = __scopeimpl;
        C21234017wV.LIZ(__scopeimpl);
        C21161317km.b = this;
    }

    public C21161117kk(RechargeScope rechargeScope) {
        Intrinsics.checkNotNullParameter(rechargeScope, "rechargeScope");
        this.a = rechargeScope;
    }

    @Override // X.InterfaceC21161617kp
    public final <T extends InterfaceC921800ZzD> T getService(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        ScopeManager scopeManager = ScopeManager.LIZ;
        IncentiveScope incentiveScope = this.b;
        if (incentiveScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("incentiveScope");
            incentiveScope = null;
        }
        scopeManager.getClass();
        return (T) ScopeManager.LJFF(incentiveScope, serviceCls);
    }
}
