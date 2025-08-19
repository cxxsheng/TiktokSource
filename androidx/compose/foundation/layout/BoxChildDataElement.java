package androidx.compose.foundation.layout;

import X.AbstractC389240F7v;
import X.C0F1P;
import X.C0F24;
import X.C0F3Y;
import X.C0FK7;
import X.C387140Ezt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class BoxChildDataElement extends AbstractC389240F7v<C0F3Y> {
    public final C0F24 LIZIZ;
    public final boolean LIZJ;
    public final Function1<C387140Ezt, Unit> LIZLLL;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C0F3Y(this.LIZIZ, this.LIZJ);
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
        C0F3Y c0f3y = (C0F3Y) c0fk7;
        c0f3y.n = this.LIZIZ;
        c0f3y.o = this.LIZJ;
    }

    public final boolean equals(Object obj) {
        BoxChildDataElement boxChildDataElement;
        if (this == obj) {
            return true;
        }
        if (obj instanceof BoxChildDataElement) {
            boxChildDataElement = (BoxChildDataElement) obj;
        } else {
            boxChildDataElement = null;
        }
        if (boxChildDataElement != null && Intrinsics.areEqual(this.LIZIZ, boxChildDataElement.LIZIZ) && this.LIZJ == boxChildDataElement.LIZJ) {
            return true;
        }
        return false;
    }

    public BoxChildDataElement(C0F1P c0f1p, boolean z, Function1 function1) {
        this.LIZIZ = c0f1p;
        this.LIZJ = z;
        this.LIZLLL = function1;
    }
}
