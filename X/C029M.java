package X;

/* renamed from: X.029M, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029M {
    /* JADX WARN: Removed duplicated region for block: B:5:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.String LIZ(java.lang.Iterable<? extends T> r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.StringBuffer r6 = new java.lang.StringBuffer
            r6.<init>()
            java.util.Iterator r5 = r7.iterator()
        Le:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r5.next()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L31
            r1.append(r0)     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = ",\n"
            r1.append(r0)     // Catch: java.lang.Throwable -> L31
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L31
            r6.append(r0)     // Catch: java.lang.Throwable -> L31
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L31
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L31
            goto L44
        L31:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pl.pl.tt.ttm6"
            java.lang.String r2 = "eletstr"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L44:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto Le
            goto Le
        L4b:
            java.lang.String r1 = r6.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C029M.LIZ(java.lang.Iterable):java.lang.String");
    }
}
