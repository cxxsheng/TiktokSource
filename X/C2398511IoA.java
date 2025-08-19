package X;

import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IoA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2398511IoA {
    public final InterfaceC2398521IoB LIZ;
    public final StateMachine<AbstractC2398571IoG, AbstractC2398541IoD, AbstractC2398561IoF> LIZIZ;

    public final void LIZ() {
        if (Intrinsics.areEqual(this.LIZIZ.LIZIZ(), C2398621IoL.LIZ)) {
            this.LIZIZ.transition(C2398531IoC.LIZ, null);
        }
    }

    public C2398511IoA(C1601000reh controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
        this.LIZIZ = C909600ZfX.LIZ(new ALambdaS937S0100000_53(this, 46));
    }
}
