package X;

import java.net.CookieHandler;

/* renamed from: X.0HI2, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HI2 {
    public static CookieHandler LIZ;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059 A[Catch: all -> 0x00cd, TryCatch #1 {all -> 0x00cd, blocks: (B:8:0x002f, B:10:0x0038, B:16:0x004e, B:21:0x0059, B:22:0x0061, B:24:0x0067, B:26:0x0086, B:28:0x008e, B:30:0x0096, B:32:0x009e, B:33:0x00a3, B:35:0x00a9, B:37:0x00b1, B:38:0x00b6, B:39:0x00bc, B:12:0x0041), top: B:47:0x002f, inners: #0 }] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map<java.lang.String, java.lang.String> LIZ(java.lang.String r9, boolean r10) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "gcoohea"
            java.lang.String r4 = "c.b.a.li.int.se.upl3.upl18"
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.net.URI r2 = X.C443340HJx.LIZ(r9)
            java.lang.String r1 = "TraceClientMonitor"
            if (r10 == 0) goto L24
            java.net.CookieHandler r0 = X.C0HI2.LIZ
            if (r0 != 0) goto L2f
            java.net.CookieHandler r0 = java.net.CookieHandler.getDefault()
            X.C0HI2.LIZ = r0
            java.lang.String r0 = "get CookieHandler Once"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            goto L2f
        L24:
            java.net.CookieHandler r0 = java.net.CookieHandler.getDefault()
            X.C0HI2.LIZ = r0
            java.lang.String r0 = "get CookieHandler EveryTime"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
        L2f:
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> Lcd
            r1.<init>()     // Catch: java.lang.Throwable -> Lcd
            java.net.CookieHandler r0 = X.C0HI2.LIZ     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L49
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.io.IOException -> L40 java.lang.Throwable -> Lcd
            java.util.Map r1 = r0.get(r2, r1)     // Catch: java.io.IOException -> L40 java.lang.Throwable -> Lcd
            goto L4a
        L40:
            r1 = move-exception
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Throwable -> Lcd
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)     // Catch: java.lang.Throwable -> Lcd
        L49:
            r1 = 0
        L4a:
            r10 = 0
            r9 = 1
            if (r1 == 0) goto L56
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto L56
            r0 = 0
            goto L57
        L56:
            r0 = 1
        L57:
            if (r0 != 0) goto Ld6
            java.util.Set r0 = r1.entrySet()     // Catch: java.lang.Throwable -> Lcd
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> Lcd
        L61:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Ld6
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> Lcd
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r7 = r0.getKey()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> Lcd
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> Lcd
            java.util.List r1 = (java.util.List) r1     // Catch: java.lang.Throwable -> Lcd
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcd
            r8.<init>()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = "X-SS-Cookie"
            boolean r0 = kotlin.text.StringsKt.equals(r0, r7, r9)     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto L96
            java.lang.String r0 = "Cookie"
            boolean r0 = kotlin.text.StringsKt.equals(r0, r7, r9)     // Catch: java.lang.Throwable -> Lcd
            if (r0 != 0) goto L96
            java.lang.String r0 = "Cookie2"
            boolean r0 = kotlin.text.StringsKt.equals(r0, r7, r9)     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto L61
        L96:
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> Lcd
            r0 = r0 ^ 1
            if (r0 == 0) goto L61
            java.util.Iterator r3 = r1.iterator()     // Catch: java.lang.Throwable -> Lcd
            r2 = 0
        La3:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> Lcd
            if (r0 == 0) goto Lbc
            java.lang.Object r1 = r3.next()     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lcd
            if (r2 <= 0) goto Lb6
            java.lang.String r0 = "; "
            r8.append(r0)     // Catch: java.lang.Throwable -> Lcd
        Lb6:
            r8.append(r1)     // Catch: java.lang.Throwable -> Lcd
            int r2 = r2 + 1
            goto La3
        Lbc:
            kotlin.Pair[] r1 = new kotlin.Pair[r9]     // Catch: java.lang.Throwable -> Lcd
            java.lang.String r0 = r8.toString()     // Catch: java.lang.Throwable -> Lcd
            kotlin.Pair r0 = kotlin.TuplesKt.to(r7, r0)     // Catch: java.lang.Throwable -> Lcd
            r1[r10] = r0     // Catch: java.lang.Throwable -> Lcd
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r1)     // Catch: java.lang.Throwable -> Lcd
            return r0
        Lcd:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        Ld6:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HI2.LIZ(java.lang.String, boolean):java.util.Map");
    }
}
