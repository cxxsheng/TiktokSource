package X;

import android.net.Uri;

/* renamed from: X.02Hl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C605002Hl {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str) {
        String queryParameter;
        if (str == null || (queryParameter = Uri.parse(str).getQueryParameter("bundle")) == null) {
            return "";
        }
        return queryParameter;
    }

    public static String LIZJ(String str) {
        String queryParameter;
        if (str == null || (queryParameter = Uri.parse(str).getQueryParameter("channel")) == null) {
            return "";
        }
        return queryParameter;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0052 A[Catch: all -> 0x0080, TryCatch #0 {all -> 0x0080, blocks: (B:11:0x0011, B:13:0x002c, B:20:0x003a, B:27:0x0048, B:33:0x006e, B:34:0x007c, B:32:0x0052), top: B:42:0x0011 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r6) {
        /*
            r4 = 0
            if (r6 == 0) goto Lf
            int r0 = r6.length()
            if (r0 == 0) goto Lf
            r0 = 0
        La:
            java.lang.String r5 = ""
            if (r0 == 0) goto L11
            return r5
        Lf:
            r0 = 1
            goto La
        L11:
            android.net.Uri r1 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = "channel"
            java.lang.String r3 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = "bundle"
            java.lang.String r2 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L80
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = "default_bid"
            java.lang.String r1 = com.bytedance.ies.bullet.service.base.utils.ExtKt.getCDN(r1, r0)     // Catch: java.lang.Throwable -> L80
            if (r3 == 0) goto L33
            int r0 = r3.length()     // Catch: java.lang.Throwable -> L80
            if (r0 == 0) goto L33
            goto L35
        L33:
            r0 = 1
            goto L36
        L35:
            r0 = 0
        L36:
            if (r0 == 0) goto L52
            if (r2 == 0) goto L41
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L80
            if (r0 == 0) goto L41
            goto L43
        L41:
            r0 = 1
            goto L44
        L43:
            r0 = 0
        L44:
            if (r0 == 0) goto L52
            if (r1 == 0) goto L4e
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L80
            if (r0 != 0) goto L4f
        L4e:
            r4 = 1
        L4f:
            if (r4 != 0) goto L7c
            goto L6e
        L52:
            android.net.Uri$Builder r1 = new android.net.Uri$Builder     // Catch: java.lang.Throwable -> L80
            r1.<init>()     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = "lynxview"
            android.net.Uri$Builder r0 = r1.scheme(r0)     // Catch: java.lang.Throwable -> L80
            android.net.Uri$Builder r0 = r0.authority(r3)     // Catch: java.lang.Throwable -> L80
            android.net.Uri$Builder r0 = r0.path(r2)     // Catch: java.lang.Throwable -> L80
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Throwable -> L80
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L80
            goto L7c
        L6e:
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> L80
            java.lang.String r0 = "parse(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L80
            java.lang.String r6 = com.bytedance.ies.bullet.service.base.utils.ExtKt.removeQuery(r1)     // Catch: java.lang.Throwable -> L80
        L7c:
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L80
            goto L93
        L80:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.cu.mob.poi205"
            java.lang.String r2 = "gideur"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r6)
        L93:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r6)
            if (r0 != 0) goto L9a
            r5 = r6
        L9a:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C605002Hl.LIZ(java.lang.String):java.lang.String");
    }
}
