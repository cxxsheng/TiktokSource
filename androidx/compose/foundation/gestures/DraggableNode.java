package androidx.compose.foundation.gestures;

import X.C371190EaA;
import X.C371410EaW;
import X.InterfaceC370670EYk;
import X.InterfaceC371150Ea6;
import X.InterfaceC371210EaC;
import X.InterfaceC371220EaD;
import X.InterfaceC371400EaV;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.DraggableNode;
import androidx.compose.foundation.gestures.Orientation;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* loaded from: classes54.dex */
public final class DraggableNode extends AbstractDraggableNode {
    public InterfaceC371150Ea6 D;
    public Orientation E;
    public InterfaceC371210EaC F;
    public final C371190EaA G;
    public final InterfaceC371400EaV H;

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    public final InterfaceC371400EaV LLI() {
        return this.H;
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    public final Unit LLFZ(InterfaceC371220EaD interfaceC371220EaD, C371410EaW c371410EaW) {
        interfaceC371220EaD.LIZ(c371410EaW.LIZ);
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.gestures.AbstractDraggableNode
    public final Object LLFII(Function2<? super InterfaceC371220EaD, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Unit> continuation) {
        Object objLIZ = this.D.LIZ(MutatePriority.UserInput, new DraggableNode$drag$2(this, function2, null), continuation);
        if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0EaA] */
    public DraggableNode(ScrollDraggableState scrollDraggableState, Function1 function1, Orientation orientation, boolean z, InterfaceC370670EYk interfaceC370670EYk, Function0 function0, Function3 function3, Function3 function32) {
        InterfaceC371400EaV interfaceC371400EaV;
        super(function1, z, interfaceC370670EYk, function0, function3, function32);
        this.D = scrollDraggableState;
        this.E = orientation;
        this.F = DraggableKt.LIZ;
        this.G = new InterfaceC371220EaD() { // from class: X.0EaA
            @Override // X.InterfaceC371220EaD
            public final void LIZ(long j) {
                float fLIZLLL;
                DraggableNode draggableNode = this.LIZ;
                InterfaceC371210EaC interfaceC371210EaC = draggableNode.F;
                if (draggableNode.E == Orientation.Vertical) {
                    fLIZLLL = C0EYM.LJ(j);
                } else {
                    fLIZLLL = C0EYM.LIZLLL(j);
                }
                interfaceC371210EaC.LIZIZ(fLIZLLL);
            }
        };
        if (orientation == Orientation.Vertical) {
            interfaceC371400EaV = DragGestureDetectorKt.LIZIZ;
        } else {
            interfaceC371400EaV = DragGestureDetectorKt.LIZ;
        }
        this.H = interfaceC371400EaV;
    }
}
