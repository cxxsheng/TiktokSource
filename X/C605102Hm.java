package X;

import android.net.Uri;

/* renamed from: X.02Hm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C605102Hm {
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

    /* JADX WARN: Removed duplicated region for block: B:32:0x004f A[Catch: all -> 0x007d, TryCatch #0 {all -> 0x007d, blocks: (B:11:0x0011, B:13:0x0029, B:20:0x0037, B:27:0x0045, B:33:0x006b, B:34:0x0079, B:32:0x004f), top: B:42:0x0011 }] */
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
            android.net.Uri r1 = android.net.Uri.parse(r6)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = "channel"
            java.lang.String r3 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = "bundle"
            java.lang.String r2 = r1.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = "default_bid"
            java.lang.String r1 = com.bytedance.ies.bullet.service.base.utils.ExtKt.getCDN(r1, r0)     // Catch: java.lang.Throwable -> L7d
            if (r3 == 0) goto L30
            int r0 = r3.length()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L30
            goto L32
        L30:
            r0 = 1
            goto L33
        L32:
            r0 = 0
        L33:
            if (r0 == 0) goto L4f
            if (r2 == 0) goto L3e
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L7d
            if (r0 == 0) goto L3e
            goto L40
        L3e:
            r0 = 1
            goto L41
        L40:
            r0 = 0
        L41:
            if (r0 == 0) goto L4f
            if (r1 == 0) goto L4b
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L7d
            if (r0 != 0) goto L4c
        L4b:
            r4 = 1
        L4c:
            if (r4 != 0) goto L79
            goto L6b
        L4f:
            android.net.Uri$Builder r1 = new android.net.Uri$Builder     // Catch: java.lang.Throwable -> L7d
            r1.<init>()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = "lynxview"
            android.net.Uri$Builder r0 = r1.scheme(r0)     // Catch: java.lang.Throwable -> L7d
            android.net.Uri$Builder r0 = r0.authority(r3)     // Catch: java.lang.Throwable -> L7d
            android.net.Uri$Builder r0 = r0.path(r2)     // Catch: java.lang.Throwable -> L7d
            android.net.Uri r0 = r0.build()     // Catch: java.lang.Throwable -> L7d
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L7d
            goto L79
        L6b:
            android.net.Uri r1 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r0 = "parse(cdnUrl)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L7d
            java.lang.String r6 = com.bytedance.ies.bullet.service.base.utils.ExtKt.removeQuery(r1)     // Catch: java.lang.Throwable -> L7d
        L79:
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L7d
            goto L90
        L7d:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.cu.mob.poi205"
            java.lang.String r2 = "gideur"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r6)
        L90:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r6)
            if (r0 != 0) goto L97
            r5 = r6
        L97:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C605102Hm.LIZ(java.lang.String):java.lang.String");
    }
}
