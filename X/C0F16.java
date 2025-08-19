package X;

import java.util.List;

/* renamed from: X.0F16, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F16 implements InterfaceC385590ExO {
    public final int LIZ;
    public final Object LIZIZ;
    public final List<C0FCX> LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final Object LJIIIIZZ;
    public final C0F17 LJIIIZ;
    public boolean LJIIJ = true;
    public final int LJIIJJI;
    public final int LJIIL;
    public int LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public long LJIIZILJ;

    @Override // X.InterfaceC385590ExO
    public final long LIZ() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC385590ExO
    public final int getIndex() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ.size();
    }

    public final String toString() {
        return super.toString();
    }

    public final int LIZJ() {
        if (!this.LIZLLL) {
            return (int) (this.LJIIZILJ >> 32);
        }
        return C387380F0r.LIZJ(this.LJIIZILJ);
    }

    public final int LIZIZ(long j) {
        if (this.LIZLLL) {
            return C387380F0r.LIZJ(j);
        }
        return (int) (j >> 32);
    }

    public final void LJ(int i, int i2, int i3) {
        long jLIZ;
        this.LJIILIIL = i3;
        this.LJIILJJIL = -this.LJI;
        this.LJIILL = i3 + this.LJII;
        if (this.LIZLLL) {
            jLIZ = C371070EZy.LIZ(i2, i);
        } else {
            jLIZ = C371070EZy.LIZ(i, i2);
        }
        this.LJIIZILJ = jLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0F16(int r8, java.lang.Object r9, java.util.List<? extends X.C0FCX> r10, boolean r11, int r12, int r13, int r14, int r15, int r16, java.lang.Object r17, X.C0F17 r18) {
        /*
            r7 = this;
            r7.<init>()
            r7.LIZ = r8
            r7.LIZIZ = r9
            r7.LIZJ = r10
            r7.LIZLLL = r11
            r7.LJ = r13
            r7.LJFF = r14
            r7.LJI = r15
            r0 = r16
            r7.LJII = r0
            r0 = r17
            r7.LJIIIIZZ = r0
            r0 = r18
            r7.LJIIIZ = r0
            r6 = 1
            r7.LJIIJ = r6
            boolean r0 = r10.isEmpty()
            r5 = 0
            if (r0 != 0) goto L5e
            java.lang.Object r0 = r10.get(r5)
            X.0FCX r0 = (X.C0FCX) r0
            if (r11 == 0) goto L5b
            int r0 = r0.b
        L31:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r10)
            if (r6 > r3) goto L60
            r2 = 1
        L3c:
            java.lang.Object r1 = r10.get(r2)
            X.0FCX r1 = (X.C0FCX) r1
            boolean r0 = r7.LIZLLL
            if (r0 == 0) goto L58
            int r0 = r1.b
        L48:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.compareTo(r4)
            if (r0 <= 0) goto L53
            r4 = r1
        L53:
            if (r2 == r3) goto L60
            int r2 = r2 + 1
            goto L3c
        L58:
            int r0 = r1.a
            goto L48
        L5b:
            int r0 = r0.a
            goto L31
        L5e:
            r0 = 0
            goto L66
        L60:
            if (r4 == 0) goto L5e
            int r0 = r4.intValue()
        L66:
            r7.LJIIJJI = r0
            int r0 = r0 + r12
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r5)
            r7.LJIIL = r0
            java.util.List<X.0FCX> r4 = r7.LIZJ
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lb5
            java.lang.Object r1 = r4.get(r5)
            X.0FCX r1 = (X.C0FCX) r1
            boolean r0 = r7.LIZLLL
            if (r0 == 0) goto Lac
            int r0 = r1.a
        L83:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            int r2 = kotlin.collections.CollectionsKt.getLastIndex(r4)
            if (r6 > r2) goto Laf
        L8d:
            java.lang.Object r1 = r4.get(r6)
            X.0FCX r1 = (X.C0FCX) r1
            boolean r0 = r7.LIZLLL
            if (r0 == 0) goto La9
            int r0 = r1.a
        L99:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.compareTo(r3)
            if (r0 <= 0) goto La4
            r3 = r1
        La4:
            if (r6 == r2) goto Laf
            int r6 = r6 + 1
            goto L8d
        La9:
            int r0 = r1.b
            goto L99
        Lac:
            int r0 = r1.b
            goto L83
        Laf:
            if (r3 == 0) goto Lb5
            int r5 = r3.intValue()
        Lb5:
            r0 = -1
            r7.LJIILIIL = r0
            boolean r0 = r7.LIZLLL
            if (r0 == 0) goto Lc6
            int r0 = r7.LJIIJJI
            X.C386400Eyh.LIZ(r5, r0)
        Lc1:
            long r0 = X.C387380F0r.LIZIZ
            r7.LJIIZILJ = r0
            return
        Lc6:
            int r0 = r7.LJIIJJI
            X.C386400Eyh.LIZ(r0, r5)
            goto Lc1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0F16.<init>(int, java.lang.Object, java.util.List, boolean, int, int, int, int, int, java.lang.Object, X.0F17):void");
    }
}
