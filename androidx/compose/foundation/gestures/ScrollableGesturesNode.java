package androidx.compose.foundation.gestures;

import X.C0FKA;
import X.C371510Eag;
import X.InterfaceC370670EYk;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class ScrollableGesturesNode extends C0FKA {
    public final ScrollingLogic p;
    public final NestedScrollDispatcher q;
    public final InterfaceC370670EYk r;
    public final ScrollDraggableState s;

    /* renamed from: t, reason: collision with root package name */
    public final Function0<Boolean> f5064t;
    public final Function3<CoroutineScope, C371510Eag, Continuation<? super Unit>, Object> u;
    public final DraggableNode v;

    public ScrollableGesturesNode(ScrollingLogic scrollingLogic, Orientation orientation, boolean z, NestedScrollDispatcher nestedScrollDispatcher, InterfaceC370670EYk interfaceC370670EYk) {
        this.p = scrollingLogic;
        this.q = nestedScrollDispatcher;
        this.r = interfaceC370670EYk;
        LLFF(new MouseWheelScrollNode(scrollingLogic));
        ScrollDraggableState scrollDraggableState = new ScrollDraggableState(scrollingLogic);
        this.s = scrollDraggableState;
        ALambdaS839S0100000_8 aLambdaS839S0100000_8 = new ALambdaS839S0100000_8(this, 16);
        this.f5064t = aLambdaS839S0100000_8;
        ScrollableGesturesNode$onDragStopped$1 scrollableGesturesNode$onDragStopped$1 = new ScrollableGesturesNode$onDragStopped$1(this, null);
        this.u = scrollableGesturesNode$onDragStopped$1;
        DraggableNode draggableNode = new DraggableNode(scrollDraggableState, ScrollableKt.LIZ, orientation, z, interfaceC370670EYk, aLambdaS839S0100000_8, ScrollableKt.LIZIZ, scrollableGesturesNode$onDragStopped$1);
        LLFF(draggableNode);
        this.v = draggableNode;
    }
}
