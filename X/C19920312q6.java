package X;

import bolts.Continuation;

/* renamed from: X.12q6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19920312q6<TTaskResult, TContinuationResult> implements Continuation {
    public static final C19920312q6<TTaskResult, TContinuationResult> a = new C19920312q6<>();

    /* JADX WARN: Removed duplicated region for block: B:10:0x005a A[Catch: Exception -> 0x007a, all -> 0x008f, TryCatch #1 {Exception -> 0x007a, blocks: (B:7:0x0053, B:10:0x005a), top: B:27:0x0053 }] */
    @Override // bolts.Continuation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object then(bolts.Task r16) {
        /*
            r15 = this;
            com.ss.android.ugc.aweme.praise.IPraiseKeva r2 = com.ss.android.ugc.aweme.praise.PraiseKeva.LJIIL()
            r3 = 1
            r2.LJ(r3)
            long r0 = java.lang.System.currentTimeMillis()
            r2.LJI(r0)
            r8 = 0
            java.util.Calendar r4 = java.util.Calendar.getInstance()     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            r4.setTimeInMillis(r0)     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            r0 = 11
            r2 = 0
            r4.set(r0, r2)     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            r0 = 12
            r4.set(r0, r2)     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            r0 = 13
            r4.set(r0, r2)     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            r0 = 14
            r4.set(r0, r2)     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            X.0Vxz r0 = X.C819120Vxz.LIZ()     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            android.database.sqlite.SQLiteDatabase r5 = r0.b     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            if (r5 == 0) goto L8e
            r6 = 1
            java.lang.String r7 = "app_open"
            java.lang.String r9 = "open_time = ?"
            java.lang.String[] r10 = new java.lang.String[r3]     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            long r0 = r4.getTimeInMillis()     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            r10[r2] = r0     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            r11 = r8
            r12 = r8
            r13 = r8
            r14 = r8
            android.database.Cursor r5 = r5.query(r6, r7, r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Exception -> L7c java.lang.Throwable -> L96
            if (r5 == 0) goto L5a
            int r0 = r5.getCount()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L8f
            if (r0 == 0) goto L5a
            goto L8b
        L5a:
            android.content.ContentValues r3 = new android.content.ContentValues     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L8f
            r3.<init>()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L8f
            java.lang.String r2 = "open_time"
            long r0 = r4.getTimeInMillis()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L8f
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L8f
            r3.put(r2, r0)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L8f
            X.0Vxz r0 = X.C819120Vxz.LIZ()     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L8f
            android.database.sqlite.SQLiteDatabase r1 = r0.a     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L8f
            java.lang.String r0 = "app_open"
            r1.insert(r0, r8, r3)     // Catch: java.lang.Exception -> L7a java.lang.Throwable -> L8f
            if (r5 == 0) goto L8e
            goto L8b
        L7a:
            r4 = move-exception
            goto L7e
        L7c:
            r4 = move-exception
            r5 = r8
        L7e:
            java.lang.String r3 = "c.s.a.u.aw.sha.com3.MAShareComponent$recordLaunchDate$1"
            java.lang.String r2 = "the2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L8f
            if (r5 == 0) goto L8e
        L8b:
            r5.close()
        L8e:
            return r8
        L8f:
            r0 = move-exception
            if (r5 == 0) goto L97
            r5.close()
            throw r0
        L96:
            r0 = move-exception
        L97:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19920312q6.then(bolts.Task):java.lang.Object");
    }
}
