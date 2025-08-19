package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C386750EzG;

/* loaded from: classes54.dex */
public final class UnspecifiedConstraintsElement extends AbstractC389240F7v<UnspecifiedConstraintsNode> {
    public final float LIZIZ;
    public final float LIZJ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new UnspecifiedConstraintsNode(this.LIZIZ, this.LIZJ);
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        UnspecifiedConstraintsNode unspecifiedConstraintsNode = (UnspecifiedConstraintsNode) c0fk7;
        unspecifiedConstraintsNode.n = this.LIZIZ;
        unspecifiedConstraintsNode.o = this.LIZJ;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        if (!C386750EzG.LIZIZ(this.LIZIZ, unspecifiedConstraintsElement.LIZIZ) || !C386750EzG.LIZIZ(this.LIZJ, unspecifiedConstraintsElement.LIZJ)) {
            return false;
        }
        return true;
    }

    public UnspecifiedConstraintsElement(float f, float f2) {
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
