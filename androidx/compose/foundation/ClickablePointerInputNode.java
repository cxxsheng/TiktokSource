package androidx.compose.foundation;

import X.C0EX3;
import X.C0F47;
import X.C371020EZt;
import X.C371070EZy;
import X.C387380F0r;
import X.InterfaceC370670EYk;
import X.InterfaceC371230EaE;
import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS892S0100000_8;

/* loaded from: classes54.dex */
public final class ClickablePointerInputNode extends AbstractClickablePointerInputNode {
    @Override // androidx.compose.foundation.AbstractClickablePointerInputNode
    public final Object LLFFF(InterfaceC371230EaE interfaceC371230EaE, Continuation<? super Unit> continuation) {
        C371020EZt c371020EZt = this.s;
        long jLIZ = interfaceC371230EaE.LIZ();
        long jLIZ2 = C371070EZy.LIZ(((int) (jLIZ >> 32)) / 2, C0F47.LIZIZ(jLIZ) / 2);
        c371020EZt.LIZJ = C0EX3.LIZ((int) (jLIZ2 >> 32), C387380F0r.LIZJ(jLIZ2));
        Object objLIZIZ = TapGestureDetectorKt.LIZIZ(interfaceC371230EaE, new ClickablePointerInputNode$pointerInput$2(this, null), new ALambdaS892S0100000_8(this, 10), continuation);
        if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZIZ;
        }
        return Unit.INSTANCE;
    }

    public ClickablePointerInputNode(boolean z, InterfaceC370670EYk interfaceC370670EYk, Function0<Unit> function0, C371020EZt c371020EZt) {
        super(z, interfaceC370670EYk, function0, c371020EZt);
    }
}
