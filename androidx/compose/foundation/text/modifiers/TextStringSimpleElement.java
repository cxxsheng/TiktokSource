package androidx.compose.foundation.text.modifiers;

import X.AbstractC389240F7v;
import X.C0FHU;
import X.C0FI8;
import X.C0FK7;
import X.InterfaceC376370EiW;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class TextStringSimpleElement extends AbstractC389240F7v<TextStringSimpleNode> {
    public final String LIZIZ;
    public final C0FI8 LIZJ;
    public final InterfaceC376370EiW LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final int LJI;
    public final int LJII;
    public final C0FHU LJIIIIZZ;

    @Override // X.AbstractC389240F7v
    public final C0FK7 LJIILJJIL() {
        return new TextStringSimpleNode(this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ);
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        int iHashCode2 = ((((((this.LIZIZ.hashCode() * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31;
        if (this.LJFF) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i2 = (((((iHashCode2 + i) * 31) + this.LJI) * 31) + this.LJII) * 31;
        C0FHU c0fhu = this.LJIIIIZZ;
        if (c0fhu != null) {
            iHashCode = c0fhu.hashCode();
        } else {
            iHashCode = 0;
        }
        return i2 + iHashCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TextStringSimpleElement)) {
            return false;
        }
        TextStringSimpleElement textStringSimpleElement = (TextStringSimpleElement) obj;
        if (Intrinsics.areEqual(this.LJIIIIZZ, textStringSimpleElement.LJIIIIZZ) && Intrinsics.areEqual(this.LIZIZ, textStringSimpleElement.LIZIZ) && Intrinsics.areEqual(this.LIZJ, textStringSimpleElement.LIZJ) && Intrinsics.areEqual(this.LIZLLL, textStringSimpleElement.LIZLLL) && this.LJ == textStringSimpleElement.LJ && this.LJFF == textStringSimpleElement.LJFF && this.LJI == textStringSimpleElement.LJI && this.LJII == textStringSimpleElement.LJII) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    @Override // X.AbstractC389240F7v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(X.C0FK7 r12) {
        /*
            r11 = this;
            androidx.compose.foundation.text.modifiers.TextStringSimpleNode r12 = (androidx.compose.foundation.text.modifiers.TextStringSimpleNode) r12
            X.0FHU r2 = r11.LJIIIIZZ
            X.0FI8 r1 = r11.LIZJ
            X.0FHU r0 = r12.u
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r10 = 1
            r0 = r0 ^ 1
            r12.u = r2
            if (r0 != 0) goto Lc5
            X.0FI8 r0 = r12.o
            if (r1 == r0) goto Lc0
            X.0FI9 r1 = r1.LIZ
            X.0FI9 r0 = r0.LIZ
            boolean r0 = r1.LIZJ(r0)
            if (r0 == 0) goto Lc5
        L21:
            r9 = 0
        L22:
            java.lang.String r1 = r11.LIZIZ
            java.lang.String r0 = r12.n
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Lb5
            r8 = 0
        L2d:
            X.0FI8 r7 = r11.LIZJ
            int r6 = r11.LJII
            int r5 = r11.LJI
            boolean r4 = r11.LJFF
            X.0EiW r3 = r11.LIZLLL
            int r2 = r11.LJ
            X.0FI8 r0 = r12.o
            boolean r0 = r0.LIZJ(r7)
            r1 = r0 ^ 1
            r12.o = r7
            int r0 = r12.f5067t
            if (r0 == r6) goto L4a
            r12.f5067t = r6
            r1 = 1
        L4a:
            int r0 = r12.s
            if (r0 == r5) goto L51
            r12.s = r5
            r1 = 1
        L51:
            boolean r0 = r12.r
            if (r0 == r4) goto L58
            r12.r = r4
            r1 = 1
        L58:
            X.0EiW r0 = r12.p
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 != 0) goto L63
            r12.p = r3
            r1 = 1
        L63:
            int r0 = r12.q
            if (r0 != r2) goto Lb2
            r10 = r1
        L68:
            boolean r0 = r12.f1548m
            if (r0 == 0) goto Lb1
            if (r8 != 0) goto L74
            if (r9 == 0) goto L7d
            kotlin.jvm.functions.Function1<? super java.util.List<X.0FHh>, java.lang.Boolean> r0 = r12.x
            if (r0 == 0) goto L7d
        L74:
            androidx.compose.ui.node.LayoutNode r0 = X.C0FK2.LJ(r12)
            r0.LJJIJIIJI()
            if (r8 != 0) goto L7f
        L7d:
            if (r10 == 0) goto Lac
        L7f:
            X.0FHY r7 = r12.LLFF()
            java.lang.String r6 = r12.n
            X.0FI8 r5 = r12.o
            X.0EiW r4 = r12.p
            int r3 = r12.q
            boolean r2 = r12.r
            int r1 = r12.s
            int r0 = r12.f5067t
            r7.LIZ = r6
            r7.LIZIZ = r5
            r7.LIZJ = r4
            r7.LIZLLL = r3
            r7.LJ = r2
            r7.LJFF = r1
            r7.LJI = r0
            r7.LIZJ()
            androidx.compose.ui.node.LayoutNode r0 = X.C0FK2.LJ(r12)
            r0.LJJIJ()
            X.C0FG0.LIZ(r12)
        Lac:
            if (r9 == 0) goto Lb1
            X.C0FG0.LIZ(r12)
        Lb1:
            return
        Lb2:
            r12.q = r2
            goto L68
        Lb5:
            r12.n = r1
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = r12.y
            r0 = 0
            r1.setValue(r0)
            r8 = 1
            goto L2d
        Lc0:
            r1.getClass()
            goto L21
        Lc5:
            r9 = 1
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.modifiers.TextStringSimpleElement.LJIJJLI(X.0FK7):void");
    }

    public TextStringSimpleElement(String str, C0FI8 c0fi8, InterfaceC376370EiW interfaceC376370EiW, int i, boolean z, int i2, int i3, C0FHU c0fhu) {
        this.LIZIZ = str;
        this.LIZJ = c0fi8;
        this.LIZLLL = interfaceC376370EiW;
        this.LJ = i;
        this.LJFF = z;
        this.LJI = i2;
        this.LJII = i3;
        this.LJIIIIZZ = c0fhu;
    }
}
