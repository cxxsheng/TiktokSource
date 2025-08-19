package X;

/* renamed from: X.038e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8357038e {
    /* JADX WARN: Removed duplicated region for block: B:10:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.HashMap<java.lang.String, java.lang.String> LIZ(com.ss.android.ugc.aweme.listen.v2.EntranceParam r6) {
        /*
            r5 = 0
            if (r6 == 0) goto L2d
            java.lang.String r0 = r6.q     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L2d
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L32
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L32
            java.util.HashMap r3 = new java.util.HashMap     // Catch: java.lang.Throwable -> L32
            r3.<init>()     // Catch: java.lang.Throwable -> L32
            java.util.Iterator r2 = r4.keys()     // Catch: java.lang.Throwable -> L32
        L15:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L32
            if (r0 == 0) goto L2e
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L32
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L32
            java.lang.Object r0 = r4.get(r1)     // Catch: java.lang.Throwable -> L32
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L32
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> L32
            goto L15
        L2d:
            r3 = r5
        L2e:
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L32
            goto L45
        L32:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.lis1.v2.ent75"
            java.lang.String r0 = "gtra1ima"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        L45:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r3)
            if (r0 != 0) goto L4c
            r5 = r3
        L4c:
            java.util.HashMap r5 = (java.util.HashMap) r5
            if (r5 != 0) goto L55
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L55:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C8357038e.LIZ(com.ss.android.ugc.aweme.listen.v2.EntranceParam):java.util.HashMap");
    }
}
