package X;

import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Iny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2398391Iny {
    public final InterfaceC2398401Inz LIZ;
    public final StateMachine<AbstractC2398451Io4, AbstractC2398421Io1, AbstractC2398441Io3> LIZIZ;

    public final void LIZ() {
        if (Intrinsics.areEqual(this.LIZIZ.LIZIZ(), C2398501Io9.LIZ)) {
            this.LIZIZ.transition(C2398411Io0.LIZ, null);
        }
    }

    public C2398391Iny(AnonymousClass0754 controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = controller;
        this.LIZIZ = C909600ZfX.LIZ(new ALambdaS937S0100000_53(this, 40));
    }
}
