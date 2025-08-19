package X;

/* renamed from: X.0iKF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242360iKF {
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(X.C1242550iKY r6, java.util.List r7) {
        /*
            T r4 = r6.LIZ
            boolean r1 = r4 instanceof X.InterfaceC1242780iKv
            r0 = 0
            if (r1 != 0) goto L8
            r4 = r0
        L8:
            X.0iKv r4 = (X.InterfaceC1242780iKv) r4
            if (r4 == 0) goto L99
            java.lang.String r3 = r4.LIZJ()
            boolean r0 = r7.isEmpty()
            r6 = 0
            r5 = 1
            if (r0 != 0) goto L2d
            r1 = r7
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            int r0 = r1.size()
            if (r0 != r5) goto L86
            java.lang.Object r1 = r1.get(r6)
            java.lang.String r0 = "all"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L86
        L2d:
            r0 = 4
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.util.Map r0 = r4.getRequestHeaders()
            X.021d r1 = X.C5628021f.LIZ(r0)
            java.lang.String r0 = "header"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r6] = r0
            java.lang.String r0 = r4.getPath()
            X.021d r1 = X.C5628021f.LIZ(r0)
            java.lang.String r0 = "path"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r2[r5] = r0
            java.util.Map r0 = r4.getQueries()
            X.021d r1 = X.C5628021f.LIZ(r0)
            java.lang.String r0 = "query"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            X.021d r1 = X.C5628021f.LIZ(r3)
            java.lang.String r0 = "body"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 3
            r2[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r2)
        L72:
            kotlin.sequences.Sequence r1 = kotlin.collections.MapsKt.asSequence(r0)
            com.bytedance.squirtle.security.network.v2.provider.ClassifierPluginAdaptKt$valueAdapt$1 r0 = new com.bytedance.squirtle.security.network.v2.provider.ClassifierPluginAdaptKt$valueAdapt$1
            r0.<init>()
            com.bytedance.squirtle.security.network.v2.provider.ClassifierPluginAdaptKt$valueAdapt$1 r0 = (com.bytedance.squirtle.security.network.v2.provider.ClassifierPluginAdaptKt$valueAdapt$1) r0
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.map(r1, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.toMap(r0)
            return r0
        L86:
            kotlin.sequences.Sequence r2 = kotlin.collections.CollectionsKt.asSequence(r7)
            kotlin.jvm.internal.ALambdaS152S1100000_27 r1 = new kotlin.jvm.internal.ALambdaS152S1100000_27
            r0 = 1
            r1.<init>(r4, r3, r0)
            kotlin.sequences.Sequence r0 = kotlin.sequences.SequencesKt.mapNotNull(r2, r1)
            java.util.Map r0 = kotlin.collections.MapsKt.toMap(r0)
            goto L72
        L99:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1242360iKF.LIZ(X.0iKY, java.util.List):java.lang.Object");
    }
}
