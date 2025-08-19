package X;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0Ea0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371090Ea0 implements InterfaceC370670EYk {
    public final MutableSharedFlow<C0EYY> LIZ = SharedFlowKt.MutableSharedFlow$default(0, 16, BufferOverflow.DROP_OLDEST, 1, null);

    @Override // X.C0EYV
    public final MutableSharedFlow LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC370670EYk
    public final boolean LIZ(C0EYY c0eyy) {
        return this.LIZ.tryEmit(c0eyy);
    }

    @Override // X.InterfaceC370670EYk
    public final Object LIZJ(C0EYY c0eyy, Continuation<? super Unit> continuation) {
        Object objEmit = this.LIZ.emit(c0eyy, continuation);
        if (objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objEmit;
        }
        return Unit.INSTANCE;
    }
}
