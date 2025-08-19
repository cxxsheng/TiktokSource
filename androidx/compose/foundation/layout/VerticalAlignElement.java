package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0F1O;
import X.C0F6A;
import X.C0FK7;
import X.InterfaceC387330F0m;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class VerticalAlignElement extends AbstractC389240F7v<C0F6A> {
    public final InterfaceC387330F0m LIZIZ = C0F1O.LJIIJ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C0F6A(this.LIZIZ);
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        ((C0F6A) c0fk7).n = this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        VerticalAlignElement verticalAlignElement;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof VerticalAlignElement) && (verticalAlignElement = (VerticalAlignElement) obj) != null) {
            return Intrinsics.areEqual(this.LIZIZ, verticalAlignElement.LIZIZ);
        }
        return false;
    }
}
