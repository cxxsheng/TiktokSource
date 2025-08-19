package X;

import java.util.List;
import java.util.Map;

/* renamed from: X.0peG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523850peG {
    public Map<String, Integer> LIZ;
    public Map<String, Integer> LIZIZ;
    public List<String> LIZJ;
    public List<String> LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b A[Catch: all -> 0x008a, TryCatch #0 {all -> 0x008a, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0019, B:8:0x001f, B:11:0x0031, B:13:0x0038, B:15:0x003d, B:18:0x0044, B:22:0x0050, B:24:0x005b, B:26:0x0066, B:36:0x0083, B:28:0x006f, B:30:0x0073, B:33:0x007a), top: B:42:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f A[Catch: all -> 0x008a, PHI: r9
      0x006f: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v2 java.lang.String), (r9v3 java.lang.String) binds: [B:20:0x004c, B:27:0x006d, B:23:0x0059] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x008a, blocks: (B:3:0x0006, B:5:0x000a, B:6:0x0019, B:8:0x001f, B:11:0x0031, B:13:0x0038, B:15:0x003d, B:18:0x0044, B:22:0x0050, B:24:0x005b, B:26:0x0066, B:36:0x0083, B:28:0x006f, B:30:0x0073, B:33:0x007a), top: B:42:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            r6 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            java.util.List<java.lang.String> r1 = r6.LIZLLL     // Catch: java.lang.Throwable -> L8a
            if (r1 == 0) goto L38
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L8a
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)     // Catch: java.lang.Throwable -> L8a
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L8a
            java.util.Iterator r2 = r1.iterator()     // Catch: java.lang.Throwable -> L8a
        L19:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L38
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L8a
            com.bytedance.ies.argus.util.CommonUtils r0 = com.bytedance.ies.argus.util.CommonUtils.LIZ     // Catch: java.lang.Throwable -> L8a
            r0.getClass()     // Catch: java.lang.Throwable -> L8a
            boolean r0 = com.bytedance.ies.argus.util.CommonUtils.LJ(r7, r1)     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L31
            goto L37
        L31:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8a
            r3.add(r0)     // Catch: java.lang.Throwable -> L8a
            goto L19
        L37:
            return r5
        L38:
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r6.LIZ     // Catch: java.lang.Throwable -> L8a
            r2 = 1
            if (r0 == 0) goto L44
            boolean r0 = r0.containsKey(r8)     // Catch: java.lang.Throwable -> L8a
            if (r0 != r2) goto L44
            return r2
        L44:
            java.util.Map<java.lang.String, java.lang.Integer> r0 = X.C1IWU.LIZ     // Catch: java.lang.Throwable -> L8a
            boolean r0 = r0.containsKey(r8)     // Catch: java.lang.Throwable -> L8a
            if (r0 != 0) goto L89
            if (r9 != 0) goto L6f
            if (r8 == 0) goto L5b
            com.bytedance.ies.argus.util.CommonUtils r0 = com.bytedance.ies.argus.util.CommonUtils.LIZ     // Catch: java.lang.Throwable -> L8a
            r0.getClass()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r9 = com.bytedance.ies.argus.util.CommonUtils.LIZLLL(r8)     // Catch: java.lang.Throwable -> L8a
            if (r9 != 0) goto L6f
        L5b:
            com.bytedance.ies.argus.util.CommonUtils r1 = com.bytedance.ies.argus.util.CommonUtils.LIZ     // Catch: java.lang.Throwable -> L8a
            r1.getClass()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r0 = com.bytedance.ies.argus.util.CommonUtils.LIZIZ(r7)     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L83
            r1.getClass()     // Catch: java.lang.Throwable -> L8a
            java.lang.String r9 = com.bytedance.ies.argus.util.CommonUtils.LIZLLL(r0)     // Catch: java.lang.Throwable -> L8a
            if (r9 == 0) goto L83
        L6f:
            java.util.Map<java.lang.String, java.lang.Integer> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L7a
            boolean r0 = r0.containsKey(r9)     // Catch: java.lang.Throwable -> L8a
            if (r0 != r2) goto L7a
            return r2
        L7a:
            java.util.Map<java.lang.String, java.lang.Integer> r0 = X.C1IWU.LIZIZ     // Catch: java.lang.Throwable -> L8a
            boolean r0 = r0.containsKey(r9)     // Catch: java.lang.Throwable -> L8a
            if (r0 == 0) goto L83
            return r2
        L83:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8a
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L8a
            return r5
        L89:
            return r2
        L8a:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.ar.uti.UrlListVerifyHelper$InnerDomainVerifier"
            java.lang.String r2 = "ver"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1523850peG.LIZ(java.lang.String, java.lang.String, java.lang.String):boolean");
    }
}
