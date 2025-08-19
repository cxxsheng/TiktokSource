package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0FK7;

/* loaded from: classes54.dex */
public final class FillElement extends AbstractC389240F7v<FillNode> {
    public final Direction LIZIZ;
    public final float LIZJ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new FillNode(this.LIZIZ, this.LIZJ);
    }

    public final int hashCode() {
        return (this.LIZIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZJ);
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        FillNode fillNode = (FillNode) c0fk7;
        fillNode.n = this.LIZIZ;
        fillNode.o = this.LIZJ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        if (this.LIZIZ == fillElement.LIZIZ && this.LIZJ == fillElement.LIZJ) {
            return true;
        }
        return false;
    }

    public FillElement(Direction direction, float f) {
        this.LIZIZ = direction;
        this.LIZJ = f;
    }
}
