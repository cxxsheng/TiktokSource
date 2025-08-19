package androidx.compose.foundation.lazy.staggeredgrid;

import X.C0F19;

/* loaded from: classes54.dex */
public final class LazyStaggeredGridMeasureKt {
    public static final int LIZ(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i2 < i4) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    public static final void LJ(int i, int[] iArr) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = iArr[i2] + i;
        }
    }

    public static final int LIZIZ(int[] iArr, long j) {
        int i = (int) (j & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            iMax = Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    public static final boolean LIZLLL(int[] iArr, C0F19 c0f19, int[] iArr2, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (c0f19.LJIILL.LIZLLL(iArr[i2], i2) == -1 && iArr2[i2] != iArr2[i]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (c0f19.LJIILL.LIZLLL(iArr[i3], i3) != -1 && iArr2[i3] >= iArr2[i]) {
                return true;
            }
        }
        int iLJFF = c0f19.LJIILL.LJFF(0);
        if (iLJFF == 0 || iLJFF == -1 || iLJFF == -2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:216:0x03ad, code lost:
    
        r13 = r4.length;
        r9 = -1;
        r11 = 0;
        r10 = com.ss.android.ugc.aweme.setting.UserPublishActiveness.INVALID_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x03b3, code lost:
    
        if (r11 >= r13) goto L514;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x03b5, code lost:
    
        r1 = r4[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x03ba, code lost:
    
        if ((-2147483647) > r1) goto L516;
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x03bc, code lost:
    
        if (r1 >= r10) goto L517;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x03be, code lost:
    
        r9 = r11;
        r10 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:222:0x03c0, code lost:
    
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x03c3, code lost:
    
        r10 = LIZ(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x03c7, code lost:
    
        if (r9 == r10) goto L228;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x03cd, code lost:
    
        if (r4[r9] != r4[r10]) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x03cf, code lost:
    
        r9 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x03d0, code lost:
    
        r1 = r3[r9];
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x03d3, code lost:
    
        if (r1 != (-1)) goto L231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x03d5, code lost:
    
        r1 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x03d7, code lost:
    
        r11 = r33.LJIILL.LIZLLL(r1, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x03dd, code lost:
    
        if (r11 >= 0) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x03df, code lost:
    
        if (r20 != false) goto L236;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x03e5, code lost:
    
        if (LIZLLL(r3, r33, r4, r9) == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x03e7, code lost:
    
        if (r37 == false) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:237:0x03e9, code lost:
    
        r33.LJIILL.LJI();
        r3 = r3.length;
        r6 = new int[r3];
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:238:0x03f2, code lost:
    
        if (r1 >= r3) goto L523;
     */
    /* JADX WARN: Code restructure failed: missing block: B:239:0x03f4, code lost:
    
        r6[r1] = -1;
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:240:0x03fa, code lost:
    
        r20 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:241:0x03fd, code lost:
    
        r0 = r33.LIZ(r33.LIZJ, r11, r9);
        r15 = r33.LJIILL;
        r14 = (int) (r0 & 4294967295L);
        r13 = (int) (r0 >> 32);
        r10 = r14 - r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:242:0x0415, code lost:
    
        if (r10 == 1) goto L257;
     */
    /* JADX WARN: Code restructure failed: missing block: B:243:0x0417, code lost:
    
        r9 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:244:0x0418, code lost:
    
        r15.LJII(r11, r9);
        r9 = r33.LJIILJJIL.LIZIZ(r11, r0);
        r1 = LIZIZ(r4, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0426, code lost:
    
        if (r10 == 1) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0428, code lost:
    
        r15 = r33.LJIILL.LJ(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:247:0x042e, code lost:
    
        if (r13 >= r14) goto L512;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x0432, code lost:
    
        if (r4[r13] == r1) goto L251;
     */
    /* JADX WARN: Code restructure failed: missing block: B:250:0x0434, code lost:
    
        r20 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:251:0x0436, code lost:
    
        r6[r13].addFirst(r9);
        r3[r13] = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:252:0x043d, code lost:
    
        if (r15 != null) goto L255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:253:0x043f, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:254:0x0440, code lost:
    
        r4[r13] = (r9.LJIIL + r1) + r10;
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:255:0x0449, code lost:
    
        r10 = r15[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:256:0x044c, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:257:0x044f, code lost:
    
        r9 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:259:0x0455, code lost:
    
        r5 = r4.length;
        r3 = new int[r5];
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:260:0x0459, code lost:
    
        if (r1 >= r5) goto L524;
     */
    /* JADX WARN: Code restructure failed: missing block: B:261:0x045b, code lost:
    
        r3[r1] = r4[r9];
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:263:0x0467, code lost:
    
        return LIZJ(r33, r7, r6, r3, false);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:325:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x05a5  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x05b9 A[LOOP:25: B:317:0x0567->B:334:0x05b9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:378:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:482:0x05a3 A[EDGE_INSN: B:482:0x05a3->B:328:0x05a3 BREAK  A[LOOP:25: B:317:0x0567->B:334:0x05b9], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v120, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v31, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v32, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v37, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v72 */
    /* JADX WARN: Type inference failed for: r9v73 */
    /* JADX WARN: Type inference failed for: r9v74 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0F1B LIZJ(X.C0F19 r33, int r34, int[] r35, int[] r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 1936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt.LIZJ(X.0F19, int, int[], int[], boolean):X.0F1B");
    }
}
