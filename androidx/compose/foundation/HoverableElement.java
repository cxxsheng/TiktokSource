package androidx.compose.foundation;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.InterfaceC370670EYk;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class HoverableElement extends AbstractC389240F7v<HoverableNode> {
    public final InterfaceC370670EYk LIZIZ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new HoverableNode(this.LIZIZ);
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode() * 31;
    }

    public HoverableElement(InterfaceC370670EYk interfaceC370670EYk) {
        this.LIZIZ = interfaceC370670EYk;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        HoverableNode hoverableNode = (HoverableNode) c0fk7;
        InterfaceC370670EYk interfaceC370670EYk = this.LIZIZ;
        if (!Intrinsics.areEqual(hoverableNode.n, interfaceC370670EYk)) {
            hoverableNode.LLFII();
            hoverableNode.n = interfaceC370670EYk;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof HoverableElement) && Intrinsics.areEqual(((HoverableElement) obj).LIZIZ, this.LIZIZ)) {
            return true;
        }
        return false;
    }
}
