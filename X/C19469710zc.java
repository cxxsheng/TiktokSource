package X;

/* renamed from: X.10zc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19469710zc {
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(java.util.List<? extends com.ss.android.ugc.aweme.profile.model.User> r11) {
        /*
            if (r11 == 0) goto Lbd
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r11.iterator()
        Lb:
            boolean r0 = r4.hasNext()
            r9 = 0
            if (r0 == 0) goto L39
            java.lang.Object r2 = r4.next()
            r1 = r2
            com.ss.android.ugc.aweme.profile.model.User r1 = (com.ss.android.ugc.aweme.profile.model.User) r1
            boolean r0 = r1.isCache
            if (r0 != 0) goto Lb
            java.lang.String r0 = r1.getUid()
            if (r0 == 0) goto Lb
            int r0 = r0.length()
            if (r0 == 0) goto Lb
            java.util.List r0 = r1.getNotSeenItemIdList()
            if (r0 == 0) goto Lb
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lb
            r3.add(r2)
            goto Lb
        L39:
            r8 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r8)
            int r1 = kotlin.collections.MapsKt.mapCapacity(r0)
            r0 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>(r0)
            java.util.Iterator r11 = r3.iterator()
        L52:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lb3
            java.lang.Object r10 = r11.next()
            com.ss.android.ugc.aweme.profile.model.User r10 = (com.ss.android.ugc.aweme.profile.model.User) r10
            java.lang.String r6 = r10.getUid()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            X.140Q r0 = X.C140Q.b
            java.lang.String r1 = r10.getUid()
            X.140V r0 = r0.a
            r0.LJ(r1)
            java.util.List r1 = r10.getNotSeenItemIdList()
            if (r1 == 0) goto Lab
            java.util.ArrayList r5 = new java.util.ArrayList
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r8)
            r5.<init>(r0)
            java.util.Iterator r4 = r1.iterator()
        L83:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto La5
            java.lang.Object r0 = r4.next()
            java.lang.Long r0 = (java.lang.Long) r0
            X.10zo r3 = new X.10zo
            java.lang.String r2 = r0.toString()
            java.lang.String r1 = r10.getUid()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 12
            r3.<init>(r2, r1, r9, r0)
            r5.add(r3)
            goto L83
        La5:
            java.util.Set r0 = kotlin.collections.CollectionsKt.toSet(r5)
            if (r0 != 0) goto Laf
        Lab:
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
        Laf:
            r7.put(r6, r0)
            goto L52
        Lb3:
            X.140Q r0 = X.C140Q.b
            r0.getClass()
            X.140V r0 = r0.a
            r0.LIZLLL(r7)
        Lbd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19469710zc.LIZ(java.util.List):void");
    }
}
