package X;

/* renamed from: X.01Ly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C361901Ly {
    /* JADX WARN: Removed duplicated region for block: B:13:0x006e  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.Long, X.C361801Lx> LIZ(java.util.Map<java.lang.Long, X.C361501Lu> r12) {
        /*
            java.lang.String r0 = "roomToTags"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            int r0 = r12.size()
            int r0 = kotlin.collections.MapsKt.mapCapacity(r0)
            r2.<init>(r0)
            java.util.Set r0 = r12.entrySet()
            java.util.Iterator r5 = r0.iterator()
        L1b:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r3 = r0.getKey()
            java.lang.Object r0 = r0.getValue()
            X.01Lu r0 = (X.C361501Lu) r0
            java.util.List r1 = r0.LIZ()
            if (r1 == 0) goto L6e
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L46:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r0 = r1.next()
            X.01Lz r0 = (X.C362001Lz) r0
            X.01M0 r6 = new X.01M0
            long r7 = r0.LIZJ()
            java.lang.String r9 = r0.LIZLLL()
            r10 = 0
            long r11 = r0.LIZ()
            r6.<init>(r7, r9, r10, r11)
            r4.add(r6)
            goto L46
        L68:
            java.util.List r1 = kotlin.collections.CollectionsKt.toMutableList(r4)
            if (r1 != 0) goto L73
        L6e:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
        L73:
            X.01Lx r0 = new X.01Lx
            r0.<init>(r1)
            r2.put(r3, r0)
            goto L1b
        L7c:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C361901Ly.LIZ(java.util.Map):java.util.Map");
    }
}
