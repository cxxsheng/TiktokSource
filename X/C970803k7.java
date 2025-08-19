package X;

import Y.ACallableS44S0300000_1;
import Y.AContinuationS657S0100000_1;
import bolts.Task;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03k7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C970803k7 implements InterfaceC1107450eoe {
    public final String LIZ = "ExecutorImpl";

    @Override // X.InterfaceC1107450eoe
    public final void LIZIZ(long j, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZLLL(j, null, block);
    }

    @Override // X.InterfaceC1107450eoe
    public final void LIZJ(long j, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZ(j, null, block);
    }

    @Override // X.InterfaceC1107450eoe
    public final void LIZ(long j, Function1 function1, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ACallableS44S0300000_1 aCallableS44S0300000_1 = new ACallableS44S0300000_1(block, this, function1, 5);
        if (j > 0) {
            Task.delay(j).continueWithTask(new AContinuationS657S0100000_1(aCallableS44S0300000_1, 10), Task.UI_THREAD_EXECUTOR);
        } else {
            Task.call(aCallableS44S0300000_1, Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // X.InterfaceC1107450eoe
    public final void LIZLLL(long j, Function1 function1, Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        ACallableS44S0300000_1 aCallableS44S0300000_1 = new ACallableS44S0300000_1(block, this, function1, 4);
        if (j > 0) {
            Task.delay(j).continueWithTask(new AContinuationS657S0100000_1(aCallableS44S0300000_1, 9), Task.BACKGROUND_EXECUTOR);
        } else {
            Task.call(aCallableS44S0300000_1, Task.BACKGROUND_EXECUTOR);
        }
    }
}
