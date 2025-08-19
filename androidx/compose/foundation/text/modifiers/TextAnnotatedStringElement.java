package androidx.compose.foundation.text.modifiers;

import X.AbstractC389240F7v;
import X.C0FHU;
import X.C0FI8;
import X.C0FIF;
import X.C0FK7;
import X.C370530EXw;
import X.C391700FHh;
import X.C391850FHw;
import X.C391860FHx;
import X.InterfaceC376370EiW;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class TextAnnotatedStringElement extends AbstractC389240F7v<TextAnnotatedStringNode> {
    public final C391850FHw LIZIZ;
    public final C0FI8 LIZJ;
    public final InterfaceC376370EiW LIZLLL;
    public final Function1<C391700FHh, Unit> LJ;
    public final int LJFF;
    public final boolean LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final List<C391860FHx<C0FIF>> LJIIIZ = null;
    public final Function1<List<C370530EXw>, Unit> LJIIJ = null;
    public final SelectionController LJIIJJI = null;
    public final C0FHU LJIIL;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new TextAnnotatedStringNode(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL);
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5 = ((((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        Function1<C391700FHh, Unit> function1 = this.LJ;
        int iHashCode6 = 0;
        if (function1 != null) {
            iHashCode = function1.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (((iHashCode5 + iHashCode) * 31) + this.LJFF) * 31;
        if (this.LJI) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (((((i2 + i) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31;
        List<C391860FHx<C0FIF>> list = this.LJIIIZ;
        if (list != null) {
            iHashCode2 = list.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i4 = (i3 + iHashCode2) * 31;
        Function1<List<C370530EXw>, Unit> function12 = this.LJIIJ;
        if (function12 != null) {
            iHashCode3 = function12.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i5 = (i4 + iHashCode3) * 31;
        SelectionController selectionController = this.LJIIJJI;
        if (selectionController != null) {
            iHashCode4 = selectionController.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i6 = (i5 + iHashCode4) * 31;
        C0FHU c0fhu = this.LJIIL;
        if (c0fhu != null) {
            iHashCode6 = c0fhu.hashCode();
        }
        return i6 + iHashCode6;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005b  */
    @Override // X.AbstractC389240F7v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(X.C0FK7 r15) {
        /*
            r14 = this;
            r6 = r15
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r6 = (androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode) r6
            X.0FHU r2 = r14.LJIIL
            X.0FI8 r1 = r14.LIZJ
            X.0FHU r0 = r6.y
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r0 = r0 ^ 1
            r6.y = r2
            if (r0 != 0) goto L5b
            X.0FI8 r0 = r6.o
            if (r1 == r0) goto L57
            X.0FI9 r1 = r1.LIZ
            X.0FI9 r0 = r0.LIZ
            boolean r0 = r1.LIZJ(r0)
            if (r0 == 0) goto L5b
        L21:
            r3 = 0
        L22:
            X.0FHw r1 = r14.LIZIZ
            X.0FHw r0 = r6.n
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L4d
            r5 = 0
        L2d:
            X.0FI8 r7 = r14.LIZJ
            java.util.List<X.0FHx<X.0FIF>> r8 = r14.LJIIIZ
            int r9 = r14.LJIIIIZZ
            int r10 = r14.LJII
            boolean r11 = r14.LJI
            X.0EiW r12 = r14.LIZLLL
            int r13 = r14.LJFF
            boolean r4 = r6.LLI(r7, r8, r9, r10, r11, r12, r13)
            kotlin.jvm.functions.Function1<X.0FHh, kotlin.Unit> r2 = r14.LJ
            kotlin.jvm.functions.Function1<java.util.List<X.0EXw>, kotlin.Unit> r1 = r14.LJIIJ
            androidx.compose.foundation.text.modifiers.SelectionController r0 = r14.LJIIJJI
            boolean r0 = r6.LLFZ(r2, r1, r0)
            r6.LLFF(r3, r5, r4, r0)
            return
        L4d:
            r6.n = r1
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r6.C
            r0 = 0
            r1.setValue(r0)
            r5 = 1
            goto L2d
        L57:
            r1.getClass()
            goto L21
        L5b:
            r3 = 1
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement.LJIJJLI(X.0FK7):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextAnnotatedStringElement)) {
            return false;
        }
        TextAnnotatedStringElement textAnnotatedStringElement = (TextAnnotatedStringElement) obj;
        if (Intrinsics.areEqual(this.LJIIL, textAnnotatedStringElement.LJIIL) && Intrinsics.areEqual(this.LIZIZ, textAnnotatedStringElement.LIZIZ) && Intrinsics.areEqual(this.LIZJ, textAnnotatedStringElement.LIZJ) && Intrinsics.areEqual(this.LJIIIZ, textAnnotatedStringElement.LJIIIZ) && Intrinsics.areEqual(this.LIZLLL, textAnnotatedStringElement.LIZLLL) && Intrinsics.areEqual(this.LJ, textAnnotatedStringElement.LJ) && this.LJFF == textAnnotatedStringElement.LJFF && this.LJI == textAnnotatedStringElement.LJI && this.LJII == textAnnotatedStringElement.LJII && this.LJIIIIZZ == textAnnotatedStringElement.LJIIIIZZ && Intrinsics.areEqual(this.LJIIJ, textAnnotatedStringElement.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, textAnnotatedStringElement.LJIIJJI)) {
            return true;
        }
        return false;
    }

    public TextAnnotatedStringElement(C391850FHw c391850FHw, C0FI8 c0fi8, InterfaceC376370EiW interfaceC376370EiW, Function1 function1, int i, boolean z, int i2, int i3, C0FHU c0fhu) {
        this.LIZIZ = c391850FHw;
        this.LIZJ = c0fi8;
        this.LIZLLL = interfaceC376370EiW;
        this.LJ = function1;
        this.LJFF = i;
        this.LJI = z;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIL = c0fhu;
    }
}
