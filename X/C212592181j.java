package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.181j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212592181j {
    public static final Object LIZ(C0FRQ c0frq, C0FH9 c0fh9) {
        Intrinsics.checkNotNull(c0fh9, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        if (c0frq.containsKey(c0fh9)) {
            Intrinsics.checkNotNull(c0fh9, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
            C0EV9 c0ev9 = (C0EV9) c0frq.get(c0fh9);
            if (c0ev9 != null) {
                return c0ev9.getValue();
            }
            return null;
        }
        return c0fh9.LIZ.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final X.C0FRQ LIZIZ(X.C393570FOm<?>[] r7, X.C0FRQ r8, X.C0FRQ r9) {
        /*
            X.181X r0 = X.C181X.d
            r0.getClass()
            X.181Y r6 = new X.181Y
            r6.<init>(r0)
            int r5 = r7.length
            r4 = 0
        Lc:
            if (r4 >= r5) goto L38
            r3 = r7[r4]
            X.181l<T> r2 = r3.LIZ
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.ProvidableCompositionLocal<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            boolean r0 = r3.LIZJ
            if (r0 != 0) goto L26
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            boolean r0 = r8.containsKey(r2)
            if (r0 != 0) goto L35
        L26:
            java.lang.Object r1 = r9.get(r2)
            X.0EV9 r1 = (X.C0EV9) r1
            T r0 = r3.LIZIZ
            X.0EV9 r0 = r2.LIZ(r0, r1)
            r6.put(r2, r0)
        L35:
            int r4 = r4 + 1
            goto Lc
        L38:
            X.181X r0 = r6.build()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C212592181j.LIZIZ(X.0FOm[], X.0FRQ, X.0FRQ):X.0FRQ");
    }
}
