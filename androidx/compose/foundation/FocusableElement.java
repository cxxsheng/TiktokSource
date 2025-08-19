package androidx.compose.foundation;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C370570EYa;
import X.C370680EYl;
import X.InterfaceC370670EYk;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class FocusableElement extends AbstractC389240F7v<FocusableNode> {
    public final InterfaceC370670EYk LIZIZ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new FocusableNode(this.LIZIZ);
    }

    public final int hashCode() {
        InterfaceC370670EYk interfaceC370670EYk = this.LIZIZ;
        if (interfaceC370670EYk != null) {
            return interfaceC370670EYk.hashCode();
        }
        return 0;
    }

    public FocusableElement(InterfaceC370670EYk interfaceC370670EYk) {
        this.LIZIZ = interfaceC370670EYk;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof FocusableElement) && Intrinsics.areEqual(this.LIZIZ, ((FocusableElement) obj).LIZIZ)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        C370680EYl c370680EYl;
        InterfaceC370670EYk interfaceC370670EYk = this.LIZIZ;
        FocusableInteractionNode focusableInteractionNode = ((FocusableNode) c0fk7).r;
        if (!Intrinsics.areEqual(focusableInteractionNode.n, interfaceC370670EYk)) {
            InterfaceC370670EYk interfaceC370670EYk2 = focusableInteractionNode.n;
            if (interfaceC370670EYk2 != null && (c370680EYl = focusableInteractionNode.o) != null) {
                interfaceC370670EYk2.LIZ(new C370570EYa(c370680EYl));
            }
            focusableInteractionNode.o = null;
            focusableInteractionNode.n = interfaceC370670EYk;
        }
    }
}
