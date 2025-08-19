package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C386750EzG;
import X.C387140Ezt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public final class SizeElement extends AbstractC389240F7v<SizeNode> {
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final boolean LJFF;
    public final Function1<C387140Ezt, Unit> LJI;

    public SizeElement() {
        throw null;
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new SizeNode(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
    }

    public final int hashCode() {
        int i;
        int iFloatToIntBits = ((((((Float.floatToIntBits(this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31;
        if (this.LJFF) {
            i = 1231;
        } else {
            i = 1237;
        }
        return iFloatToIntBits + i;
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        SizeNode sizeNode = (SizeNode) c0fk7;
        sizeNode.n = this.LIZIZ;
        sizeNode.o = this.LIZJ;
        sizeNode.p = this.LIZLLL;
        sizeNode.q = this.LJ;
        sizeNode.r = this.LJFF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeElement)) {
            return false;
        }
        SizeElement sizeElement = (SizeElement) obj;
        if (C386750EzG.LIZIZ(this.LIZIZ, sizeElement.LIZIZ) && C386750EzG.LIZIZ(this.LIZJ, sizeElement.LIZJ) && C386750EzG.LIZIZ(this.LIZLLL, sizeElement.LIZLLL) && C386750EzG.LIZIZ(this.LJ, sizeElement.LJ) && this.LJFF == sizeElement.LJFF) {
            return true;
        }
        return false;
    }

    public SizeElement(float f, float f2, float f3, float f4, boolean z, Function1 function1) {
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = z;
        this.LJI = function1;
    }

    public SizeElement(float f, float f2, float f3, float f4, Function1 function1, int i) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, true, function1);
    }
}
