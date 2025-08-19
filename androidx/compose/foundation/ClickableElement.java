package androidx.compose.foundation;

import X.AbstractC389240F7v;
import X.C0FK7;
import X.C371060EZx;
import X.C373030Ed8;
import X.C393320FNn;
import X.InterfaceC370670EYk;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class ClickableElement extends AbstractC389240F7v<C371060EZx> {
    public final InterfaceC370670EYk LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final C393320FNn LJ;
    public final Function0<Unit> LJFF;

    public ClickableElement() {
        throw null;
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C371060EZx(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF);
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        int iHashCode2 = this.LIZIZ.hashCode() * 31;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = (iHashCode2 + i) * 31;
        String str = this.LIZLLL;
        int i3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i4 = (i2 + iHashCode) * 31;
        C393320FNn c393320FNn = this.LJ;
        if (c393320FNn != null) {
            i3 = c393320FNn.LIZ;
        }
        return ((i4 + i3) * 31) + this.LJFF.hashCode();
    }

    @Override // X.AbstractC389240F7v
    public final void LJIJJLI(C0FK7 c0fk7) {
        C371060EZx c371060EZx = (C371060EZx) c0fk7;
        InterfaceC370670EYk interfaceC370670EYk = this.LIZIZ;
        boolean z = this.LIZJ;
        String str = this.LIZLLL;
        C393320FNn c393320FNn = this.LJ;
        Function0<Unit> function0 = this.LJFF;
        if (!Intrinsics.areEqual(c371060EZx.p, interfaceC370670EYk)) {
            c371060EZx.LLFFF();
            c371060EZx.p = interfaceC370670EYk;
        }
        if (c371060EZx.q != z) {
            if (!z) {
                c371060EZx.LLFFF();
            }
            c371060EZx.q = z;
        }
        c371060EZx.r = function0;
        C373030Ed8 c373030Ed8 = c371060EZx.f1530t;
        c373030Ed8.n = z;
        c373030Ed8.o = str;
        c373030Ed8.p = c393320FNn;
        c373030Ed8.q = function0;
        c373030Ed8.r = null;
        c373030Ed8.s = null;
        ClickablePointerInputNode clickablePointerInputNode = c371060EZx.u;
        clickablePointerInputNode.p = z;
        clickablePointerInputNode.r = function0;
        clickablePointerInputNode.q = interfaceC370670EYk;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClickableElement.class != obj.getClass()) {
            return false;
        }
        ClickableElement clickableElement = (ClickableElement) obj;
        if (Intrinsics.areEqual(this.LIZIZ, clickableElement.LIZIZ) && this.LIZJ == clickableElement.LIZJ && Intrinsics.areEqual(this.LIZLLL, clickableElement.LIZLLL) && Intrinsics.areEqual(this.LJ, clickableElement.LJ) && Intrinsics.areEqual(this.LJFF, clickableElement.LJFF)) {
            return true;
        }
        return false;
    }

    public ClickableElement(InterfaceC370670EYk interfaceC370670EYk, boolean z, String str, C393320FNn c393320FNn, Function0 function0) {
        this.LIZIZ = interfaceC370670EYk;
        this.LIZJ = z;
        this.LIZLLL = str;
        this.LJ = c393320FNn;
        this.LJFF = function0;
    }
}
