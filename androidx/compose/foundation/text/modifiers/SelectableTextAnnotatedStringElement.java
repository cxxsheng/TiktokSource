package androidx.compose.foundation.text.modifiers;

import X.AbstractC389240F7v;
import X.C0FHU;
import X.C0FHW;
import X.C0FI8;
import X.C0FIF;
import X.C0FK7;
import X.C370530EXw;
import X.C389940FAn;
import X.C391700FHh;
import X.C391850FHw;
import X.C391860FHx;
import X.InterfaceC376370EiW;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SelectableTextAnnotatedStringElement extends AbstractC389240F7v<C389940FAn> {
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
    public final SelectionController LJIIJJI;
    public final C0FHU LJIIL;

    public final String toString() {
        return "SelectableTextAnnotatedStringElement(text=" + ((Object) this.LIZIZ) + ", style=" + this.LIZJ + ", fontFamilyResolver=" + this.LIZLLL + ", onTextLayout=" + this.LJ + ", overflow=" + ((Object) C0FHW.LIZ(this.LJFF)) + ", softWrap=" + this.LJI + ", maxLines=" + this.LJII + ", minLines=" + this.LJIIIIZZ + ", placeholders=" + this.LJIIIZ + ", onPlaceholderLayout=" + this.LJIIJ + ", selectionController=" + this.LJIIJJI + ", color=" + this.LJIIL + ')';
    }

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new C389940FAn(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL);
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x006d  */
    @Override // X.AbstractC389240F7v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(X.C0FK7 r17) {
        /*
            r16 = this;
            r6 = r17
            X.0FAn r6 = (X.C389940FAn) r6
            r0 = r16
            X.0FHw r8 = r0.LIZIZ
            X.0FI8 r9 = r0.LIZJ
            java.util.List<X.0FHx<X.0FIF>> r10 = r0.LJIIIZ
            int r11 = r0.LJIIIIZZ
            int r12 = r0.LJII
            boolean r13 = r0.LJI
            X.0EiW r14 = r0.LIZLLL
            int r15 = r0.LJFF
            kotlin.jvm.functions.Function1<X.0FHh, kotlin.Unit> r7 = r0.LJ
            kotlin.jvm.functions.Function1<java.util.List<X.0EXw>, kotlin.Unit> r5 = r0.LJIIJ
            androidx.compose.foundation.text.modifiers.SelectionController r4 = r0.LJIIJJI
            X.0FHU r1 = r0.LJIIL
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r3 = r6.q
            X.0FHU r0 = r3.y
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            r3.y = r1
            if (r0 != 0) goto L6d
            X.0FI8 r0 = r3.o
            if (r9 == r0) goto L69
            X.0FI9 r1 = r9.LIZ
            X.0FI9 r0 = r0.LIZ
            boolean r0 = r1.LIZJ(r0)
            if (r0 == 0) goto L6d
        L3a:
            r2 = 0
        L3b:
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r1 = r6.q
            X.0FHw r0 = r1.n
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 == 0) goto L5f
            r1 = 0
        L46:
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r8 = r6.q
            boolean r8 = r8.LLI(r9, r10, r11, r12, r13, r14, r15)
            androidx.compose.foundation.text.modifiers.TextAnnotatedStringNode r0 = r6.q
            boolean r0 = r0.LLFZ(r7, r5, r4)
            r3.LLFF(r2, r1, r8, r0)
            r6.p = r4
            androidx.compose.ui.node.LayoutNode r0 = X.C0FK2.LJ(r6)
            r0.LJJIJ()
            return
        L5f:
            r1.n = r8
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r1.C
            r0 = 0
            r1.setValue(r0)
            r1 = 1
            goto L46
        L69:
            r9.getClass()
            goto L3a
        L6d:
            r2 = 1
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.SelectableTextAnnotatedStringElement.LJIJJLI(X.0FK7):void");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectableTextAnnotatedStringElement)) {
            return false;
        }
        SelectableTextAnnotatedStringElement selectableTextAnnotatedStringElement = (SelectableTextAnnotatedStringElement) obj;
        if (Intrinsics.areEqual(this.LJIIL, selectableTextAnnotatedStringElement.LJIIL) && Intrinsics.areEqual(this.LIZIZ, selectableTextAnnotatedStringElement.LIZIZ) && Intrinsics.areEqual(this.LIZJ, selectableTextAnnotatedStringElement.LIZJ) && Intrinsics.areEqual(this.LJIIIZ, selectableTextAnnotatedStringElement.LJIIIZ) && Intrinsics.areEqual(this.LIZLLL, selectableTextAnnotatedStringElement.LIZLLL) && Intrinsics.areEqual(this.LJ, selectableTextAnnotatedStringElement.LJ) && this.LJFF == selectableTextAnnotatedStringElement.LJFF && this.LJI == selectableTextAnnotatedStringElement.LJI && this.LJII == selectableTextAnnotatedStringElement.LJII && this.LJIIIIZZ == selectableTextAnnotatedStringElement.LJIIIIZZ && Intrinsics.areEqual(this.LJIIJ, selectableTextAnnotatedStringElement.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, selectableTextAnnotatedStringElement.LJIIJJI)) {
            return true;
        }
        return false;
    }

    public SelectableTextAnnotatedStringElement(C391850FHw c391850FHw, C0FI8 c0fi8, InterfaceC376370EiW interfaceC376370EiW, Function1 function1, int i, boolean z, int i2, int i3, SelectionController selectionController, C0FHU c0fhu) {
        this.LIZIZ = c391850FHw;
        this.LIZJ = c0fi8;
        this.LIZLLL = interfaceC376370EiW;
        this.LJ = function1;
        this.LJFF = i;
        this.LJI = z;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIJJI = selectionController;
        this.LJIIL = c0fhu;
    }
}
