package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C386750EzG;
import X.C387140Ezt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes54.dex */
public final class PaddingElement extends AbstractC389240F7v<PaddingNode> {
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final boolean LJFF;
    public final Function1<C387140Ezt, Unit> LJI;

    public PaddingElement() {
        throw null;
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new PaddingNode(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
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
        PaddingNode paddingNode = (PaddingNode) c0fk7;
        paddingNode.n = this.LIZIZ;
        paddingNode.o = this.LIZJ;
        paddingNode.p = this.LIZLLL;
        paddingNode.q = this.LJ;
        paddingNode.r = this.LJFF;
    }

    public final boolean equals(Object obj) {
        PaddingElement paddingElement;
        if (obj instanceof PaddingElement) {
            paddingElement = (PaddingElement) obj;
        } else {
            paddingElement = null;
        }
        if (paddingElement == null || !C386750EzG.LIZIZ(this.LIZIZ, paddingElement.LIZIZ) || !C386750EzG.LIZIZ(this.LIZJ, paddingElement.LIZJ) || !C386750EzG.LIZIZ(this.LIZLLL, paddingElement.LIZLLL) || !C386750EzG.LIZIZ(this.LJ, paddingElement.LJ) || this.LJFF != paddingElement.LJFF) {
            return false;
        }
        return true;
    }

    public PaddingElement(float f, float f2, float f3, float f4, Function1 function1) {
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = true;
        this.LJI = function1;
        if ((f >= 0.0f || C386750EzG.LIZIZ(f, Float.NaN)) && ((f2 >= 0.0f || C386750EzG.LIZIZ(f2, Float.NaN)) && ((f3 >= 0.0f || C386750EzG.LIZIZ(f3, Float.NaN)) && (f4 >= 0.0f || C386750EzG.LIZIZ(f4, Float.NaN))))) {
            return;
        }
        "Padding must be non-negative".toString();
        throw new IllegalArgumentException("Padding must be non-negative");
    }
}
