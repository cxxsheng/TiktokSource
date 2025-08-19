package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0F6O;
import X.C0FK7;

/* loaded from: classes54.dex */
public final class LayoutWeightElement extends AbstractC389240F7v<C0F6O> {
    public final float LIZIZ;
    public final boolean LIZJ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C0F6O(this.LIZIZ, this.LIZJ);
    }

    public final int hashCode() {
        int i;
        int iFloatToIntBits = Float.floatToIntBits(this.LIZIZ) * 31;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return iFloatToIntBits + i;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        C0F6O c0f6o = (C0F6O) c0fk7;
        c0f6o.n = this.LIZIZ;
        c0f6o.o = this.LIZJ;
    }

    public final boolean equals(Object obj) {
        LayoutWeightElement layoutWeightElement;
        if (this == obj) {
            return true;
        }
        if (obj instanceof LayoutWeightElement) {
            layoutWeightElement = (LayoutWeightElement) obj;
        } else {
            layoutWeightElement = null;
        }
        if (layoutWeightElement != null && this.LIZIZ == layoutWeightElement.LIZIZ && this.LIZJ == layoutWeightElement.LIZJ) {
            return true;
        }
        return false;
    }

    public LayoutWeightElement(float f, boolean z) {
        this.LIZIZ = f;
        this.LIZJ = z;
    }
}
