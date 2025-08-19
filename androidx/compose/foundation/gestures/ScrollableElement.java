package androidx.compose.foundation.gestures;

import X.AbstractC389240F7v;
import X.C0EYM;
import X.C0FK7;
import X.C371510Eag;
import X.C373240EdT;
import X.InterfaceC370670EYk;
import X.InterfaceC371170Ea8;
import X.InterfaceC371300EaL;
import X.InterfaceC371310EaM;
import X.InterfaceC371540Eaj;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class ScrollableElement extends AbstractC389240F7v<ScrollableNode> {
    public final InterfaceC371170Ea8 LIZIZ;
    public final Orientation LIZJ;
    public final InterfaceC371310EaM LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final InterfaceC371540Eaj LJI;
    public final InterfaceC370670EYk LJII;
    public final InterfaceC371300EaL LJIIIIZZ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new ScrollableNode(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2;
        int iHashCode3 = ((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31;
        InterfaceC371310EaM interfaceC371310EaM = this.LIZLLL;
        int iHashCode4 = 0;
        if (interfaceC371310EaM != null) {
            iHashCode = interfaceC371310EaM.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (iHashCode3 + iHashCode) * 31;
        int i3 = 1231;
        if (this.LJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i4 = (i2 + i) * 31;
        if (!this.LJFF) {
            i3 = 1237;
        }
        int i5 = (i4 + i3) * 31;
        InterfaceC371540Eaj interfaceC371540Eaj = this.LJI;
        if (interfaceC371540Eaj != null) {
            iHashCode2 = interfaceC371540Eaj.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i6 = (i5 + iHashCode2) * 31;
        InterfaceC370670EYk interfaceC370670EYk = this.LJII;
        if (interfaceC370670EYk != null) {
            iHashCode4 = interfaceC370670EYk.hashCode();
        }
        return ((i6 + iHashCode4) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollableElement)) {
            return false;
        }
        ScrollableElement scrollableElement = (ScrollableElement) obj;
        if (Intrinsics.areEqual(this.LIZIZ, scrollableElement.LIZIZ) && this.LIZJ == scrollableElement.LIZJ && Intrinsics.areEqual(this.LIZLLL, scrollableElement.LIZLLL) && this.LJ == scrollableElement.LJ && this.LJFF == scrollableElement.LJFF && Intrinsics.areEqual(this.LJI, scrollableElement.LJI) && Intrinsics.areEqual(this.LJII, scrollableElement.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, scrollableElement.LJIIIIZZ)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        InterfaceC371540Eaj interfaceC371540Eaj;
        boolean z;
        ScrollableNode scrollableNode = (ScrollableNode) c0fk7;
        InterfaceC371170Ea8 interfaceC371170Ea8 = this.LIZIZ;
        Orientation orientation = this.LIZJ;
        InterfaceC371310EaM interfaceC371310EaM = this.LIZLLL;
        boolean z2 = this.LJ;
        boolean z3 = this.LJFF;
        InterfaceC371540Eaj interfaceC371540Eaj2 = this.LJI;
        InterfaceC370670EYk interfaceC370670EYk = this.LJII;
        InterfaceC371300EaL interfaceC371300EaL = this.LJIIIIZZ;
        if (scrollableNode.s != z2) {
            scrollableNode.z.b = z2;
            scrollableNode.B.n = z2;
        }
        if (interfaceC371540Eaj2 == null) {
            interfaceC371540Eaj = scrollableNode.x;
        } else {
            interfaceC371540Eaj = interfaceC371540Eaj2;
        }
        ScrollingLogic scrollingLogic = scrollableNode.y;
        NestedScrollDispatcher nestedScrollDispatcher = scrollableNode.w;
        scrollingLogic.LIZ = interfaceC371170Ea8;
        scrollingLogic.LIZIZ = orientation;
        scrollingLogic.LIZJ = interfaceC371310EaM;
        scrollingLogic.LIZLLL = z3;
        scrollingLogic.LJ = interfaceC371540Eaj;
        scrollingLogic.LJFF = nestedScrollDispatcher;
        ScrollableGesturesNode scrollableGesturesNode = scrollableNode.C;
        DraggableNode draggableNode = scrollableGesturesNode.v;
        ScrollDraggableState scrollDraggableState = scrollableGesturesNode.s;
        Function0<Boolean> function0 = scrollableGesturesNode.f5064t;
        Function3<CoroutineScope, C0EYM, Continuation<? super Unit>, Object> function3 = ScrollableKt.LIZIZ;
        Function3<CoroutineScope, C371510Eag, Continuation<? super Unit>, Object> function32 = scrollableGesturesNode.u;
        Function1<C373240EdT, Boolean> function1 = ScrollableKt.LIZ;
        if (!Intrinsics.areEqual(draggableNode.D, scrollDraggableState)) {
            draggableNode.D = scrollDraggableState;
            z = true;
        } else {
            z = false;
        }
        draggableNode.p = function1;
        if (draggableNode.E != orientation) {
            draggableNode.E = orientation;
            z = true;
        }
        if (draggableNode.q != z2) {
            draggableNode.q = z2;
            if (!z2) {
                draggableNode.LLFFF();
            }
            z = true;
        }
        if (!Intrinsics.areEqual(draggableNode.r, interfaceC370670EYk)) {
            draggableNode.LLFFF();
            draggableNode.r = interfaceC370670EYk;
        }
        draggableNode.s = function0;
        draggableNode.f5062t = function3;
        draggableNode.u = function32;
        if (draggableNode.v) {
            draggableNode.v = false;
        } else {
            if (z) {
            }
            ContentInViewNode contentInViewNode = scrollableNode.A;
            contentInViewNode.n = orientation;
            contentInViewNode.o = interfaceC371170Ea8;
            contentInViewNode.p = z3;
            contentInViewNode.q = interfaceC371300EaL;
            scrollableNode.p = interfaceC371170Ea8;
            scrollableNode.q = orientation;
            scrollableNode.r = interfaceC371310EaM;
            scrollableNode.s = z2;
            scrollableNode.f5065t = z3;
            scrollableNode.u = interfaceC371540Eaj2;
            scrollableNode.v = interfaceC370670EYk;
        }
        draggableNode.A.LJJIJL();
        ContentInViewNode contentInViewNode2 = scrollableNode.A;
        contentInViewNode2.n = orientation;
        contentInViewNode2.o = interfaceC371170Ea8;
        contentInViewNode2.p = z3;
        contentInViewNode2.q = interfaceC371300EaL;
        scrollableNode.p = interfaceC371170Ea8;
        scrollableNode.q = orientation;
        scrollableNode.r = interfaceC371310EaM;
        scrollableNode.s = z2;
        scrollableNode.f5065t = z3;
        scrollableNode.u = interfaceC371540Eaj2;
        scrollableNode.v = interfaceC370670EYk;
    }

    public ScrollableElement(InterfaceC371170Ea8 interfaceC371170Ea8, Orientation orientation, InterfaceC371310EaM interfaceC371310EaM, boolean z, boolean z2, InterfaceC371540Eaj interfaceC371540Eaj, InterfaceC370670EYk interfaceC370670EYk, InterfaceC371300EaL interfaceC371300EaL) {
        this.LIZIZ = interfaceC371170Ea8;
        this.LIZJ = orientation;
        this.LIZLLL = interfaceC371310EaM;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = interfaceC371540Eaj;
        this.LJII = interfaceC370670EYk;
        this.LJIIIIZZ = interfaceC371300EaL;
    }
}
