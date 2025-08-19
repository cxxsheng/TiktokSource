package X;

import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.ies.safemode.SmartProtected.state.SmartProtectedStateMachine;

/* renamed from: X.1Hkc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2370831Hkc extends AbstractC2370741HkT {
    @Override // X.AbstractC2370741HkT
    public final void LJII(InterfaceC2371071Hl0 interfaceC2371071Hl0) {
    }

    @Override // X.InterfaceC2371071Hl0
    public final String getName() {
        return "InitState";
    }

    @Override // X.AbstractC2370741HkT
    public final void LJI(InterfaceC2371071Hl0 interfaceC2371071Hl0, C2370731HkS c2370731HkS) {
        C2370751HkU.LIZIZ().getClass();
        if (!C337201Cl.LIZ) {
            ExceptionManager.LIZIZ(this.LIZ.LJIIJ).LJI();
        }
        if (interfaceC2371071Hl0 != null && interfaceC2371071Hl0.getClass() != C2370831Hkc.class) {
            SmartProtectedStateMachine smartProtectedStateMachine = this.LIZ;
            if (smartProtectedStateMachine != null) {
                smartProtectedStateMachine.LJIIIZ(interfaceC2371071Hl0, interfaceC2371071Hl0.getParam());
                return;
            } else {
                C2370841Hkd.LIZLLL("InitState", "stateMachine is null on onEnterState");
                return;
            }
        }
        SmartProtectedStateMachine smartProtectedStateMachine2 = this.LIZ;
        smartProtectedStateMachine2.LJIIIZ(smartProtectedStateMachine2.LIZIZ, new C2370731HkS());
    }
}
