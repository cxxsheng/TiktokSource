package X;

import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.ALambdaS54S0210000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n7x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426940n7x extends AbstractC1409440mfj<C1460560o0B, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        boolean zBooleanValue;
        Boolean boolIsMatchRoom;
        C1460560o0B params = (C1460560o0B) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1578100r3l.LIZ(null) == null) {
            finishWithFailure();
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (boolIsMatchRoom = interfaceC1591810rPsLJ.isMatchRoom()) != null) {
            zBooleanValue = boolIsMatchRoom.booleanValue();
        } else {
            zBooleanValue = false;
        }
        InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epLIZ = C1578100r3l.LIZ(null);
        if (interfaceC1702406epLIZ != null) {
            interfaceC1702406epLIZ.LIZ(new ALambdaS54S0210000_30(params, this, zBooleanValue, 7));
        }
    }
}
