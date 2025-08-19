package X;

import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: X.14Vs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20318914Vs {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final ArrayList<Integer[]> LIZLLL;
    public final HashMap<String, Integer> LJ;
    public final HashMap<String, Integer> LJFF;
    public boolean LJI;

    public C20318914Vs(int i, int i2) {
        int iMax = Math.max(1, (int) (Math.max(i, i2) / 100.0f));
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = iMax;
        this.LIZLLL = new ArrayList<>();
        this.LJ = new HashMap<>();
        this.LJFF = new HashMap<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r7, int r8, int r9, int r10, int r11, java.lang.String r12, boolean r13) {
        /*
            r6 = this;
            java.lang.String r0 = "element"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r1 = 0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r5 = 1
            if (r11 == 0) goto L36
            java.util.ArrayList<java.lang.Integer[]> r4 = r6.LIZLLL
            r0 = 5
            java.lang.Integer[] r3 = new java.lang.Integer[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r3[r1] = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
            r3[r5] = r0
            r1 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r9)
            r3[r1] = r0
            r1 = 3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r3[r1] = r0
            r1 = 4
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            r3[r1] = r0
            r4.add(r3)
        L36:
            if (r13 == 0) goto L6d
            if (r11 != r5) goto L6d
            r6.LJI = r5
        L3c:
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = r6.LJFF
            java.lang.Object r0 = r1.get(r12)
            if (r0 != 0) goto L45
            r0 = r2
        L45:
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r12, r0)
        L54:
            java.util.HashMap<java.lang.String, java.lang.Integer> r1 = r6.LJ
            java.lang.Object r0 = r1.get(r12)
            if (r0 == 0) goto L5d
            r2 = r0
        L5d:
            java.lang.Number r2 = (java.lang.Number) r2
            int r0 = r2.intValue()
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.put(r12, r0)
            return
        L6d:
            if (r11 != r5) goto L54
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20318914Vs.LIZ(int, int, int, int, int, java.lang.String, boolean):void");
    }
}
