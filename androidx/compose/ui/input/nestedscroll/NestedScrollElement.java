package androidx.compose.ui.input.nestedscroll;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C372000EbT;
import X.InterfaceC372020EbV;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class NestedScrollElement extends AbstractC389240F7v<NestedScrollNode> {
    public final InterfaceC372020EbV LIZIZ;
    public final NestedScrollDispatcher LIZJ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new NestedScrollNode(this.LIZIZ, this.LIZJ);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZIZ.hashCode() * 31;
        NestedScrollDispatcher nestedScrollDispatcher = this.LIZJ;
        if (nestedScrollDispatcher != null) {
            iHashCode = nestedScrollDispatcher.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof NestedScrollElement)) {
            return false;
        }
        NestedScrollElement nestedScrollElement = (NestedScrollElement) obj;
        if (!Intrinsics.areEqual(nestedScrollElement.LIZIZ, this.LIZIZ) || !Intrinsics.areEqual(nestedScrollElement.LIZJ, this.LIZJ)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        NestedScrollNode nestedScrollNode = (NestedScrollNode) c0fk7;
        InterfaceC372020EbV interfaceC372020EbV = this.LIZIZ;
        NestedScrollDispatcher nestedScrollDispatcher = this.LIZJ;
        nestedScrollNode.n = interfaceC372020EbV;
        NestedScrollDispatcher nestedScrollDispatcher2 = nestedScrollNode.o;
        if (nestedScrollDispatcher2.LIZ == nestedScrollNode) {
            nestedScrollDispatcher2.LIZ = null;
        }
        if (nestedScrollDispatcher == null) {
            nestedScrollNode.o = new NestedScrollDispatcher();
        } else if (!Intrinsics.areEqual(nestedScrollDispatcher, nestedScrollDispatcher2)) {
            nestedScrollNode.o = nestedScrollDispatcher;
        }
        if (nestedScrollNode.f1548m) {
            NestedScrollDispatcher nestedScrollDispatcher3 = nestedScrollNode.o;
            nestedScrollDispatcher3.LIZ = nestedScrollNode;
            nestedScrollDispatcher3.LIZIZ = new ALambdaS839S0100000_8(nestedScrollNode, 42);
            nestedScrollNode.o.LIZJ = nestedScrollNode.LJLLJ();
        }
    }

    public NestedScrollElement(C372000EbT c372000EbT, NestedScrollDispatcher nestedScrollDispatcher) {
        this.LIZIZ = c372000EbT;
        this.LIZJ = nestedScrollDispatcher;
    }
}
