package androidx.compose.foundation;

import X.AbstractC389240F7v;
import X.C0EY0;
import X.C0F22;
import X.C0FBA;
import X.C0FK7;
import X.C387140Ezt;
import X.C388370F4m;
import X.InterfaceC388400F4p;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class BackgroundElement extends AbstractC389240F7v<C388370F4m> {
    public final long LIZIZ;
    public final C0F22 LIZJ;
    public final float LIZLLL;
    public final InterfaceC388400F4p LJ;
    public final Function1<C387140Ezt, Unit> LJFF;

    public BackgroundElement() {
        throw null;
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C388370F4m(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ);
    }

    public final int hashCode() {
        int iHashCode;
        long j = this.LIZIZ;
        int i = C0FBA.LJIIIIZZ;
        int iM2052hashCodeimpl = ULong.m2052hashCodeimpl(j) * 31;
        C0F22 c0f22 = this.LIZJ;
        if (c0f22 != null) {
            iHashCode = c0f22.hashCode();
        } else {
            iHashCode = 0;
        }
        return ((((iM2052hashCodeimpl + iHashCode) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ.hashCode();
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        C388370F4m c388370F4m = (C388370F4m) c0fk7;
        c388370F4m.n = this.LIZIZ;
        c388370F4m.o = this.LIZJ;
        c388370F4m.p = this.LIZLLL;
        c388370F4m.q = this.LJ;
    }

    public final boolean equals(Object obj) {
        BackgroundElement backgroundElement;
        if (obj instanceof BackgroundElement) {
            backgroundElement = (BackgroundElement) obj;
        } else {
            backgroundElement = null;
        }
        if (backgroundElement == null) {
            return false;
        }
        long j = this.LIZIZ;
        long j2 = backgroundElement.LIZIZ;
        int i = C0FBA.LJIIIIZZ;
        if (!ULong.m2047equalsimpl0(j, j2) || !Intrinsics.areEqual(this.LIZJ, backgroundElement.LIZJ) || this.LIZLLL != backgroundElement.LIZLLL || !Intrinsics.areEqual(this.LJ, backgroundElement.LJ)) {
            return false;
        }
        return true;
    }

    public BackgroundElement(long j, C0EY0 c0ey0, float f, InterfaceC388400F4p interfaceC388400F4p, Function1 function1, int i) {
        j = (i & 1) != 0 ? C0FBA.LJII : j;
        c0ey0 = (i & 2) != 0 ? null : c0ey0;
        this.LIZIZ = j;
        this.LIZJ = c0ey0;
        this.LIZLLL = f;
        this.LJ = interfaceC388400F4p;
        this.LJFF = function1;
    }
}
