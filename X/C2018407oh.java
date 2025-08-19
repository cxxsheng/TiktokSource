package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.07oh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2018407oh {
    public static float LIZ = 1.0f;

    public static final boolean LIZIZ(int i, Function1<? super Integer, Unit> function1) {
        if (i == 0) {
            return true;
        }
        if (function1 == null) {
            return false;
        }
        function1.invoke(Integer.valueOf(i));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C2016707oQ LIZ(float r3, float r4, float r5, float r6) {
        /*
            float r2 = r3 / r5
            float r1 = r4 / r6
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 <= 0) goto L1b
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 <= 0) goto L1d
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 <= 0) goto L21
        L10:
            float r6 = r6 / r4
            float r3 = r3 * r6
            float r5 = r5 / r3
        L13:
            X.C2018407oh.LIZ = r5
            X.07oQ r0 = new X.07oQ
            r0.<init>(r5, r6)
            return r0
        L1b:
            if (r0 < 0) goto L28
        L1d:
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 >= 0) goto L28
        L21:
            float r0 = r5 / r3
            float r4 = r4 * r0
            float r5 = r6 / r4
            r6 = r0
            goto L13
        L28:
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 >= 0) goto L39
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 >= 0) goto L10
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 >= 0) goto L39
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 >= 0) goto L10
            goto L21
        L39:
            r6 = 1065353216(0x3f800000, float:1.0)
            r5 = 1065353216(0x3f800000, float:1.0)
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2018407oh.LIZ(float, float, float, float):X.07oQ");
    }
}
