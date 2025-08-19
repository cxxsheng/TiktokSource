package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0F3X;
import X.C0FK7;
import X.C387140Ezt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public final class IntrinsicWidthElement extends AbstractC389240F7v<C0F3X> {
    public final IntrinsicSize LIZIZ;
    public final boolean LIZJ = true;
    public final Function1<C387140Ezt, Unit> LIZLLL;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C0F3X(this.LIZIZ, this.LIZJ);
    }

    public final int hashCode() {
        int i;
        int iHashCode = this.LIZIZ.hashCode() * 31;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return iHashCode + i;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        C0F3X c0f3x = (C0F3X) c0fk7;
        c0f3x.n = this.LIZIZ;
        c0f3x.o = this.LIZJ;
    }

    public final boolean equals(Object obj) {
        IntrinsicWidthElement intrinsicWidthElement;
        if (this == obj) {
            return true;
        }
        if (obj instanceof IntrinsicWidthElement) {
            intrinsicWidthElement = (IntrinsicWidthElement) obj;
        } else {
            intrinsicWidthElement = null;
        }
        if (intrinsicWidthElement != null && this.LIZIZ == intrinsicWidthElement.LIZIZ && this.LIZJ == intrinsicWidthElement.LIZJ) {
            return true;
        }
        return false;
    }

    public IntrinsicWidthElement(IntrinsicSize intrinsicSize, Function1 function1) {
        this.LIZIZ = intrinsicSize;
        this.LIZLLL = function1;
    }
}
