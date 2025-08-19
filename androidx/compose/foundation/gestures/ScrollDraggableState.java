package androidx.compose.foundation.gestures;

import X.InterfaceC371150Ea6;
import X.InterfaceC371210EaC;
import X.InterfaceC371550Eak;
import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes54.dex */
public final class ScrollDraggableState implements InterfaceC371150Ea6, InterfaceC371210EaC {
    public final ScrollingLogic LIZ;
    public InterfaceC371550Eak LIZIZ = ScrollableKt.LIZJ;

    public ScrollDraggableState(ScrollingLogic scrollingLogic) {
        this.LIZ = scrollingLogic;
    }

    @Override // X.InterfaceC371210EaC
    public final void LIZIZ(float f) {
        ScrollingLogic scrollingLogic = this.LIZ;
        scrollingLogic.LIZ(this.LIZIZ, scrollingLogic.LIZLLL(f), 1);
    }

    @Override // X.InterfaceC371150Ea6
    public final Object LIZ(MutatePriority mutatePriority, Function2<? super InterfaceC371210EaC, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objLJ = this.LIZ.LIZ.LJ(mutatePriority, new ScrollDraggableState$drag$2(this, function2, null), continuation);
        if (objLJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJ;
        }
        return Unit.INSTANCE;
    }
}
