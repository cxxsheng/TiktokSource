package X;

import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0qdc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561890qdc {
    public static final ConcurrentHashMap<String, Boolean> LIZ = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.net.Uri r10) {
        /*
            if (r10 == 0) goto Lcc
            java.lang.String r0 = java.lang.String.valueOf(r10)
            int r0 = r0.length()
            if (r0 == 0) goto Lcc
            java.lang.String r8 = "offline/"
            kotlin.Pair r0 = com.bytedance.ies.hunter.utils.HunterUtilsKt.LIZIZ(r10)
            if (r0 != 0) goto L1a
            java.lang.String r0 = ""
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r0)
        L1a:
            java.lang.Object r7 = r0.getFirst()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r3 = r0.getSecond()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r6 = "surl"
            java.lang.String r9 = r10.getQueryParameter(r6)
            int r0 = r7.length()
            if (r0 != 0) goto L61
            r0 = 1
        L33:
            java.lang.String r5 = "c.b.ie.hu.loadHelper.HunterPackageStatusHelper"
            java.lang.String r4 = "1"
            if (r0 != 0) goto Lbd
            int r0 = r3.length()
            if (r0 == 0) goto Lbd
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Boolean> r2 = X.C1561890qdc.LIZ
            java.lang.Object r1 = r2.get(r7)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lc0
            X.0qdX r0 = X.C1561920qdf.LJIIJ
            if (r0 == 0) goto L5f
            boolean r1 = r0.LIZLLL(r7, r9)
        L55:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            r2.put(r7, r0)
            if (r1 != 0) goto Lc0
            goto L63
        L5f:
            r1 = 0
            goto L55
        L61:
            r0 = 0
            goto L33
        L63:
            android.content.Context r1 = X.C1561920qdf.LJFF     // Catch: java.lang.Exception -> L92
            boolean r0 = r1 instanceof android.app.Application     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L9a
            android.app.Application r1 = (android.app.Application) r1     // Catch: java.lang.Exception -> L92
            if (r1 == 0) goto L9a
            android.content.res.AssetManager r2 = r1.getAssets()     // Catch: java.lang.Exception -> L92
            if (r2 == 0) goto L9a
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L92
            r1.<init>(r8)     // Catch: java.lang.Exception -> L92
            r1.append(r7)     // Catch: java.lang.Exception -> L92
            r0 = 47
            r1.append(r0)     // Catch: java.lang.Exception -> L92
            r1.append(r3)     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L92
            java.io.InputStream r0 = r2.open(r0)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L9a
            r0.close()
            r3 = 2
            goto L9b
        L92:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "chgecsta"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r1, r4)
        L9a:
            r3 = 0
        L9b:
            java.lang.String r0 = r10.getQueryParameter(r6)     // Catch: java.lang.Throwable -> Lb2
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> Lb2
            if (r0 == 0) goto Lc3
            java.lang.String r0 = "url"
            java.lang.String r0 = r10.getQueryParameter(r0)     // Catch: java.lang.Throwable -> Lb2
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> Lb2
            if (r0 != 0) goto Lba
            goto Lc3
        Lb2:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "chcdn"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r0, r1, r4)
        Lba:
            switch(r3) {
                case 0: goto Lc9;
                case 1: goto Lc0;
                case 2: goto Lc6;
                case 3: goto Lc3;
                case 4: goto Lcc;
                default: goto Lbd;
            }
        Lbd:
            java.lang.String r0 = "schemaError"
            return r0
        Lc0:
            java.lang.String r0 = "gecko"
            return r0
        Lc3:
            java.lang.String r0 = "cdn"
            return r0
        Lc6:
            java.lang.String r0 = "buildIn"
            return r0
        Lc9:
            java.lang.String r0 = "noGeckoPackage"
            return r0
        Lcc:
            java.lang.String r0 = "schemaEmpty"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1561890qdc.LIZ(android.net.Uri):java.lang.String");
    }
}
