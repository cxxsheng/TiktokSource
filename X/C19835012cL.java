package X;

/* renamed from: X.12cL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19835012cL {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0077, code lost:
    
        if (r2.equals("http") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        if (r2.equals("https") != false) goto L35;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.net.Uri r8, X.InterfaceC19835312cO r9) {
        /*
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r2 = r8.getScheme()
            if (r2 == 0) goto L17
            int r0 = r2.hashCode()
            switch(r0) {
                case -1915761397: goto L1f;
                case -1393621159: goto L31;
                case 3213448: goto L71;
                case 99617003: goto L7a;
                default: goto L17;
            }
        L17:
            java.lang.String r1 = "BDLynxActivity"
            java.lang.String r0 = "processUri fail: not supported scheme"
            X.C19836212cX.LIZIZ(r1, r0)
        L1e:
            return
        L1f:
            java.lang.String r0 = "sslocal"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L17
            java.lang.String r0 = r8.getQuery()
            if (r0 == 0) goto L1e
            r9.LIZ(r0)
            return
        L31:
            java.lang.String r1 = "bdlynx"
            boolean r0 = r2.equals(r1)
            if (r0 == 0) goto L17
            java.lang.String r0 = r8.getScheme()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            java.lang.String r1 = "lynxview"
            java.lang.String r0 = r8.getAuthority()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L1e
            r0 = 1
            r2 = 0
            if (r0 == 0) goto L1e
            java.lang.String r0 = "groupid"
            java.lang.String r7 = r8.getQueryParameter(r0)
            if (r7 == 0) goto L1e
            int r0 = r7.length()
            if (r0 == 0) goto L1e
            java.lang.String r0 = "cardid"
            java.lang.String r6 = r8.getQueryParameter(r0)
            if (r6 != 0) goto L6b
            java.lang.String r6 = ""
        L6b:
            X.12cB r5 = new X.12cB
            r5.<init>()
            goto L8f
        L71:
            java.lang.String r0 = "http"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L82
            goto L17
        L7a:
            java.lang.String r0 = "https"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L17
        L82:
            java.lang.String r1 = r8.toString()
            java.lang.String r0 = "uri.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r9.LIZIZ(r1)
            return
        L8f:
            java.lang.String r0 = "providers"
            java.util.List r1 = r8.getQueryParameters(r0)     // Catch: java.lang.Exception -> Lc3
            if (r1 == 0) goto L9e
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Exception -> Lc3
            if (r0 != 0) goto L9e
            r2 = r1
        L9e:
            r5.LIZIZ = r2     // Catch: java.lang.Exception -> Lc3
            X.12cR r1 = new X.12cR     // Catch: java.lang.Exception -> Lc3
            java.lang.String r0 = "url"
            r8.getQueryParameter(r0)     // Catch: java.lang.Exception -> Lc3
            r1.<init>()     // Catch: java.lang.Exception -> Lc3
            java.util.List r1 = kotlin.collections.CollectionsKt.listOf(r1)     // Catch: java.lang.Exception -> Lc3
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Exception -> Lc3
            r5.LIZ = r1     // Catch: java.lang.Exception -> Lc3
            java.lang.String r0 = "accesskey"
            r8.getQueryParameter(r0)     // Catch: java.lang.Exception -> Lc3
            java.lang.String r0 = "lynxcardpath"
            java.lang.String r0 = r8.getQueryParameter(r0)     // Catch: java.lang.Exception -> Lc3
            r5.LJ = r0     // Catch: java.lang.Exception -> Lc3
            goto Lcf
        Lc3:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.sd.bdl1.con.BDLynxScheme"
            java.lang.String r0 = "processBDLynxUri"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lcf:
            java.lang.String r0 = "post_url"
            r8.getQueryParameter(r0)
            X.12cN r0 = new X.12cN
            r0.<init>(r7, r6, r5)
            r9.LIZJ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19835012cL.LIZ(android.net.Uri, X.12cO):void");
    }
}
