package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1Exx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302661Exx implements InterfaceC2302571Exo {
    public static List<String> LIZ = CollectionsKt__CollectionsKt.emptyList();

    /* JADX WARN: Removed duplicated region for block: B:46:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0068 A[SYNTHETIC] */
    @Override // X.InterfaceC2302571Exo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C2302601Exr> LIZ(X.InterfaceC2302561Exn r18, X.C2302581Exp r19, boolean r20) {
        /*
            r17 = this;
            com.bytedance.android.bcm.api.model.BcmParams r0 = r18.getBcmParams()
            if (r0 == 0) goto Le2
            java.util.Map r4 = r0.toMap()
            if (r4 == 0) goto Le2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r0 = r19
            java.util.List<X.1Ey3> r0 = r0.LIZ
            java.util.Iterator r7 = r0.iterator()
        L19:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Le1
            java.lang.Object r6 = r7.next()
            X.1Ey3 r6 = (X.C2302721Ey3) r6
            java.lang.String r0 = r6.LIZIZ()
            java.lang.Object r5 = r4.get(r0)
            if (r5 == 0) goto L19
            java.util.List<java.lang.String> r1 = X.C2302661Exx.LIZ
            java.lang.String r0 = r6.LIZIZ()
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L19
            com.bytedance.android.bcm.impl.model.ValueType r0 = r6.LJII()
            int[] r1 = X.C2302711Ey2.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto Lc6
            r0 = 2
            if (r1 != r0) goto L55
            boolean r0 = r5 instanceof java.lang.Integer
            if (r0 != 0) goto L55
            boolean r0 = r5 instanceof java.lang.Long
            if (r0 == 0) goto Lca
        L55:
            java.util.List r1 = r6.LJI()
            if (r1 == 0) goto Lc4
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lc4
            boolean r0 = r1.contains(r5)
        L65:
            r9 = 0
            if (r0 != 0) goto L89
            java.lang.String r1 = r6.LIZIZ()
            com.bytedance.android.bcm.impl.paramcheck.checker.BcmCheckErrorType r0 = com.bytedance.android.bcm.impl.paramcheck.checker.BcmCheckErrorType.VALUE_ERROR
            java.util.List r8 = r6.LJI()
            if (r8 == 0) goto L81
            r12 = 0
            r15 = 63
            r10 = r9
            r11 = r9
            r13 = r9
            r14 = r9
            r16 = r9
            java.lang.String r9 = kotlin.collections.CollectionsKt.joinToString$default(r8, r9, r10, r11, r12, r13, r14, r15, r16)
        L81:
            X.1Exs r0 = X.C2302651Exw.LIZ(r1, r0, r9, r5)
            r3.add(r0)
            goto L19
        L89:
            X.1Exy r0 = r6.LJIIIIZZ
            if (r0 == 0) goto L19
            java.lang.String r2 = r0.LIZIZ()
            if (r2 == 0) goto L19
            boolean r0 = r5 instanceof java.lang.String
            if (r0 == 0) goto L19
            boolean r0 = kotlin.text.StringsKt.isBlank(r2)
            r0 = r0 ^ 1
            if (r0 == 0) goto L19
            kotlin.text.Regex r1 = new kotlin.text.Regex
            r1.<init>(r2)
            r0 = r5
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = r1.matches(r0)
            if (r0 != 0) goto L19
            java.lang.String r2 = r6.LIZIZ()
            com.bytedance.android.bcm.impl.paramcheck.checker.BcmCheckErrorType r1 = com.bytedance.android.bcm.impl.paramcheck.checker.BcmCheckErrorType.VALUE_ERROR
            X.1Exy r0 = r6.LJIIIIZZ
            if (r0 == 0) goto Lbb
            java.lang.String r9 = r0.LIZIZ()
        Lbb:
            X.1Exs r0 = X.C2302651Exw.LIZ(r2, r1, r9, r5)
            r3.add(r0)
            goto L19
        Lc4:
            r0 = 1
            goto L65
        Lc6:
            boolean r0 = r5 instanceof java.lang.String
            if (r0 != 0) goto L55
        Lca:
            java.lang.String r2 = r6.LIZIZ()
            com.bytedance.android.bcm.impl.paramcheck.checker.BcmCheckErrorType r1 = com.bytedance.android.bcm.impl.paramcheck.checker.BcmCheckErrorType.TYPE_ERROR
            com.bytedance.android.bcm.impl.model.ValueType r0 = r6.LJII()
            java.lang.String r0 = r0.name()
            X.1Exs r0 = X.C2302651Exw.LIZ(r2, r1, r0, r5)
            r3.add(r0)
            goto L19
        Le1:
            return r3
        Le2:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2302661Exx.LIZ(X.1Exn, X.1Exp, boolean):java.util.List");
    }
}
