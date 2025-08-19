package X;

import com.bytedance.android.live.recharge.core.RechargeScope;
import com.bytedance.android.scope.ScopeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21154617jh implements C07VH, InterfaceC1610706Cg {
    public final C21154517jg a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final RechargeScope LIZLLL() {
        RechargeScope rechargeScope = this.a.a;
        if (rechargeScope == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_rechargeScope");
            return null;
        }
        return rechargeScope;
    }

    public static InterfaceC21150917j6 LIZ() {
        InterfaceC15980067j.LJJLIL.getClass();
        return (InterfaceC21150917j6) ((InterfaceC1458510nws) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC21150917j6.class));
    }

    public final InterfaceC21184817oZ LJIIIZ() {
        RechargeScope rechargeScopeLIZLLL = LIZLLL();
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(rechargeScopeLIZLLL, InterfaceC21184817oZ.class);
        Intrinsics.checkNotNull(objLJFF);
        return (InterfaceC21184817oZ) ((AnonymousClass0782) objLJFF);
    }

    public C21154617jh(C21154517jg rechargeLoaderService) {
        Intrinsics.checkNotNullParameter(rechargeLoaderService, "rechargeLoaderService");
        this.a = rechargeLoaderService;
    }
}
