package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oQ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1476610oQ4 implements InterfaceC1476490oPs {
    public InterfaceC1476330oPc LIZ;

    public abstract Function0<InterfaceC1476330oPc> LIZLLL();

    @Override // X.InterfaceC1476490oPs
    public final void LIZIZ() {
        C1465310o7q.LJFF("SyncCreatePanelFactory", "create panel");
        this.LIZ = LIZLLL().invoke();
    }

    @Override // X.InterfaceC1476490oPs
    public final void LIZ(Function0<Unit> function0, Function1<? super InterfaceC1476330oPc, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        InterfaceC1476330oPc interfaceC1476330oPc = this.LIZ;
        if (interfaceC1476330oPc != null) {
            block.invoke(interfaceC1476330oPc);
        }
    }
}
