package X;

import com.bytedance.ies.safemode.SmartProtected.state.ExceptionManager;
import com.bytedance.ies.safemode.SmartProtected.state.SmartProtectedStateMachine;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1HkT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2370741HkT implements InterfaceC2371071Hl0 {
    public SmartProtectedStateMachine LIZ;

    @SerializedName("stateParam")
    @Expose
    public C2370731HkS LIZIZ;

    @Override // X.InterfaceC2371071Hl0
    public void LIZLLL(long j, String str, String str2) {
    }

    public void LJFF() {
    }

    public void LJI(InterfaceC2371071Hl0 interfaceC2371071Hl0, C2370731HkS c2370731HkS) {
    }

    public void LJII(InterfaceC2371071Hl0 interfaceC2371071Hl0) {
    }

    @Override // X.InterfaceC2371071Hl0
    public final C2370731HkS getParam() {
        return this.LIZIZ;
    }

    public final ExceptionManager LJ() {
        return ExceptionManager.LIZIZ(this.LIZ.LJIIJ);
    }

    @Override // X.InterfaceC2371071Hl0
    public void LIZIZ(InterfaceC2371071Hl0 interfaceC2371071Hl0) {
        LJII(interfaceC2371071Hl0);
    }

    @Override // X.InterfaceC2371071Hl0
    public final void LIZ(SmartProtectedStateMachine smartProtectedStateMachine) {
        this.LIZ = smartProtectedStateMachine;
        LJFF();
    }

    @Override // X.InterfaceC2371071Hl0
    public final void LIZJ(InterfaceC2371071Hl0 interfaceC2371071Hl0, C2370731HkS c2370731HkS) {
        this.LIZIZ = c2370731HkS;
        LJI(interfaceC2371071Hl0, c2370731HkS);
    }

    public final synchronized void LJIIIIZZ(InterfaceC2371071Hl0 interfaceC2371071Hl0, C2370731HkS c2370731HkS) {
        if (interfaceC2371071Hl0 == null) {
            return;
        }
        if (this.LIZ.LIZ() == this) {
            this.LIZ.LJIIIZ(interfaceC2371071Hl0, c2370731HkS);
        }
    }
}
