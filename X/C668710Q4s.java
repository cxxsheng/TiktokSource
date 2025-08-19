package X;

import java.util.List;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C668710Q4s {
    public final Triple<Integer, Integer, String> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final C668780Q4z LJ;
    public final C0Q51 LJFF;
    public final C0Q50 LJI;
    public final List<C668730Q4u> LJII;
    public final C0Q5K LJIIIIZZ;
    public final C0Q52 LJIIIZ;

    public final C0Q53 LIZJ(Pair pair) {
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        this.LJIIIZ.getClass();
        return new C0Q53(new C0Q55(0, 0), new C0Q56(iIntValue, iIntValue2));
    }

    public static C0Q56 LIZ(C0Q53 c0q53, float f) {
        int i;
        int i2;
        if (f > 1.0f) {
            C0Q56 c0q56 = c0q53.LIZIZ;
            i2 = c0q56.LIZIZ;
            i = (int) (i2 * f);
            int i3 = c0q56.LIZ;
            if (i < i3) {
                i2 = (int) (i3 / f);
                i = i3;
            }
        } else {
            C0Q56 c0q562 = c0q53.LIZIZ;
            i = c0q562.LIZ;
            i2 = (int) (i / f);
            int i4 = c0q562.LIZIZ;
            if (i2 < i4) {
                i = (int) (i4 * f);
                i2 = i4;
            }
        }
        return new C0Q56(i, i2);
    }

    public static C0Q56 LIZIZ(C0Q53 c0q53, float f) {
        int i;
        int i2;
        if (f > 1.0f) {
            C0Q56 c0q56 = c0q53.LIZIZ;
            i2 = c0q56.LIZ;
            i = (int) (i2 / f);
            int i3 = c0q56.LIZIZ;
            if (i > i3) {
                i2 = (int) (i3 * f);
                i = i3;
            }
        } else {
            C0Q56 c0q562 = c0q53.LIZIZ;
            i = c0q562.LIZIZ;
            i2 = (int) (i * f);
            int i4 = c0q562.LIZ;
            if (i2 > i4) {
                i = (int) (i4 / f);
                i2 = i4;
            }
        }
        return new C0Q56(i2, i);
    }

    public final C0Q53 LJ(C0Q53 c0q53, C668780Q4z c668780Q4z) {
        C0Q55 c0q55 = c0q53.LIZ;
        int i = c0q55.LIZ;
        int i2 = c0q55.LIZIZ;
        C0Q56 c0q56 = c0q53.LIZIZ;
        int iLIZJ = c0q56.LIZ;
        int iLIZJ2 = c0q56.LIZIZ;
        float fIntValue = this.LIZ.getSecond().intValue() / C1621630sBy.LJIL();
        if (c668780Q4z.LJ() > 0) {
            int iLIZJ3 = (int) (C1621630sBy.LIZJ(c668780Q4z.LJ()) * fIntValue);
            iLIZJ2 -= iLIZJ3;
            i2 += iLIZJ3;
        }
        if (c668780Q4z.LIZIZ() > 0) {
            iLIZJ2 -= (int) (C1621630sBy.LIZJ(c668780Q4z.LIZIZ()) * fIntValue);
        }
        if (c668780Q4z.LIZJ() > 0) {
            int iLIZJ4 = (int) (C1621630sBy.LIZJ(c668780Q4z.LIZJ()) * fIntValue);
            iLIZJ -= iLIZJ4;
            i += iLIZJ4;
        }
        if (c668780Q4z.LIZLLL() > 0) {
            iLIZJ -= (int) (C1621630sBy.LIZJ(c668780Q4z.LIZLLL()) * fIntValue);
        }
        return new C0Q53(new C0Q55(i, i2), new C0Q56(iLIZJ, iLIZJ2));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e A[PHI: r0 r2 r6
      0x003e: PHI (r0v8 int) = (r0v3 int), (r0v3 int), (r0v3 int), (r0v14 int), (r0v14 int), (r0v14 int) binds: [B:35:0x006e, B:36:0x0070, B:37:0x0072, B:18:0x0038, B:19:0x003a, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r2v2 int) = (r2v1 int), (r2v1 int), (r2v1 int), (r2v4 int), (r2v4 int), (r2v4 int) binds: [B:35:0x006e, B:36:0x0070, B:37:0x0072, B:18:0x0038, B:19:0x003a, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r6v3 int) = (r6v1 int), (r6v1 int), (r6v1 int), (r6v4 int), (r6v4 int), (r6v4 int) binds: [B:35:0x006e, B:36:0x0070, B:37:0x0072, B:18:0x0038, B:19:0x003a, B:20:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0045 A[PHI: r5 r6
      0x0045: PHI (r5v4 int) = (r5v2 int), (r5v6 int), (r5v0 int) binds: [B:22:0x0043, B:45:0x0080, B:44:0x007e] A[DONT_GENERATE, DONT_INLINE]
      0x0045: PHI (r6v8 int) = (r6v6 int), (r6v10 int), (r6v10 int) binds: [B:22:0x0043, B:45:0x0080, B:44:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075 A[PHI: r6
      0x0075: PHI (r6v10 int) = (r6v0 int), (r6v1 int), (r6v1 int), (r6v4 int), (r6v4 int), (r6v0 int) binds: [B:26:0x0053, B:34:0x006c, B:37:0x0072, B:17:0x0036, B:20:0x003c, B:7:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0Q55 LIZLLL(X.C0Q56 r14, X.C0Q53 r15) {
        /*
            r13 = this;
            X.0Q55 r0 = r15.LIZ
            int r6 = r0.LIZ
            int r5 = r0.LIZIZ
            int r4 = r13.LIZLLL
            r9 = 1
            r10 = 4
            r11 = 8
            r3 = 6
            r8 = 2
            r7 = 5
            if (r4 == r7) goto L19
            if (r4 == r8) goto L19
            if (r4 == r11) goto L19
            if (r4 == r10) goto L19
            if (r4 != r3) goto L75
        L19:
            int r0 = r13.LIZJ
            r12 = 1073741824(0x40000000, float:2.0)
            if (r0 != r9) goto L53
            int r2 = r14.LIZ
            X.0Q56 r1 = r15.LIZIZ
            int r0 = r1.LIZ
            if (r2 >= r0) goto L32
            if (r4 == r7) goto L2d
            if (r4 == r8) goto L2d
            if (r4 != r11) goto L32
        L2d:
            int r0 = r0 - r2
            float r0 = (float) r0
            float r0 = r0 / r12
            int r0 = (int) r0
            int r6 = r6 + r0
        L32:
            int r2 = r14.LIZIZ
            int r0 = r1.LIZIZ
            if (r2 >= r0) goto L75
            if (r4 == r7) goto L3e
            if (r4 == r10) goto L3e
            if (r4 != r3) goto L75
        L3e:
            int r0 = r0 - r2
            float r0 = (float) r0
            float r0 = r0 / r12
            int r0 = (int) r0
            int r5 = r5 + r0
        L43:
            if (r4 != r3) goto L4d
        L45:
            X.0Q56 r0 = r15.LIZIZ
            int r1 = r0.LIZ
            int r0 = r14.LIZ
            int r1 = r1 - r0
            int r6 = r6 + r1
        L4d:
            X.0Q55 r0 = new X.0Q55
            r0.<init>(r6, r5)
            return r0
        L53:
            if (r0 != r8) goto L75
            int r2 = r14.LIZ
            X.0Q56 r1 = r15.LIZIZ
            int r0 = r1.LIZ
            if (r2 <= r0) goto L68
            if (r4 == r7) goto L63
            if (r4 == r8) goto L63
            if (r4 != r11) goto L68
        L63:
            int r0 = r0 - r2
            float r0 = (float) r0
            float r0 = r0 / r12
            int r0 = (int) r0
            int r6 = r6 + r0
        L68:
            int r2 = r14.LIZIZ
            int r0 = r1.LIZIZ
            if (r2 <= r0) goto L75
            if (r4 == r7) goto L3e
            if (r4 == r10) goto L3e
            if (r4 != r3) goto L75
            goto L3e
        L75:
            r2 = 3
            if (r4 == r9) goto L83
            if (r4 == r2) goto L83
            if (r4 == r8) goto L83
            r0 = 9
            if (r4 == r0) goto L45
        L80:
            if (r4 == r2) goto L45
            goto L43
        L83:
            X.0Q56 r0 = r15.LIZIZ
            int r1 = r0.LIZIZ
            int r0 = r14.LIZIZ
            int r1 = r1 - r0
            int r5 = r5 + r1
            goto L80
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C668710Q4s.LIZLLL(X.0Q56, X.0Q53):X.0Q55");
    }

    public C668710Q4s(Triple<Integer, Integer, String> absContainerWHAndReason, int i, int i2, int i3, C668780Q4z uiMarginParams, C0Q51 canvasParams, C0Q50 contentParams, List<C668730Q4u> regionListParams, C0Q5K monitorProvider, C0Q52 configParams) {
        Intrinsics.checkNotNullParameter(absContainerWHAndReason, "absContainerWHAndReason");
        Intrinsics.checkNotNullParameter(uiMarginParams, "uiMarginParams");
        Intrinsics.checkNotNullParameter(canvasParams, "canvasParams");
        Intrinsics.checkNotNullParameter(contentParams, "contentParams");
        Intrinsics.checkNotNullParameter(regionListParams, "regionListParams");
        Intrinsics.checkNotNullParameter(monitorProvider, "monitorProvider");
        Intrinsics.checkNotNullParameter(configParams, "configParams");
        this.LIZ = absContainerWHAndReason;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = uiMarginParams;
        this.LJFF = canvasParams;
        this.LJI = contentParams;
        this.LJII = regionListParams;
        this.LJIIIIZZ = monitorProvider;
        this.LJIIIZ = configParams;
    }
}
