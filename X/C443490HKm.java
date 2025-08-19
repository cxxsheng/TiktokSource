package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0HKm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443490HKm {
    public static String LIZ(String str) {
        String str2 = File.separator;
        if (str.endsWith(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("config.json");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(str2);
        sb2.append("config.json");
        return StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073 A[Catch: IOException -> 0x0077, TRY_LEAVE, TryCatch #3 {IOException -> 0x0077, blocks: (B:34:0x006e, B:36:0x0073), top: B:45:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(java.lang.String r9) {
        /*
            java.lang.String r8 = "1"
            java.lang.String r7 = "java/io/IOException"
            java.lang.String r6 = "reaconjfi"
            java.lang.String r5 = "c.b.a.li.gi.pla.bu.ef.ut.FileUtils"
            java.io.File r0 = new java.io.File
            r0.<init>(r9)
            boolean r0 = r0.exists()
            r4 = 0
            if (r0 == 0) goto L7f
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L44
            r3.<init>(r9)     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L44
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L6a
            java.lang.String r0 = "UTF-8"
            r2.<init>(r3, r0)     // Catch: java.io.IOException -> L3c java.lang.Throwable -> L6a
            int r0 = r3.available()     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L68
            char[] r1 = new char[r0]     // Catch: java.io.IOException -> L39 java.lang.Throwable -> L68
            r2.read(r1)     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L68
            r2.close()     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L68
            r3.close()     // Catch: java.io.IOException -> L37 java.lang.Throwable -> L68
            r2.close()     // Catch: java.io.IOException -> L59
            r3.close()     // Catch: java.io.IOException -> L59
            goto L60
        L37:
            r0 = move-exception
            goto L48
        L39:
            r0 = move-exception
            r1 = r4
            goto L48
        L3c:
            r0 = move-exception
            r2 = r4
            r1 = r4
            goto L48
        L40:
            r1 = move-exception
            r3 = r4
            r2 = r3
            goto L6c
        L44:
            r0 = move-exception
            r2 = r4
            r3 = r4
            r1 = r4
        L48:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L68
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L68
            if (r2 == 0) goto L53
            r2.close()     // Catch: java.io.IOException -> L59
        L53:
            if (r3 == 0) goto L60
            r3.close()     // Catch: java.io.IOException -> L59
            goto L60
        L59:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L60:
            if (r1 == 0) goto L7f
            java.lang.String r0 = new java.lang.String
            r0.<init>(r1)
            return r0
        L68:
            r1 = move-exception
            goto L6c
        L6a:
            r1 = move-exception
            r2 = r4
        L6c:
            if (r2 == 0) goto L71
            r2.close()     // Catch: java.io.IOException -> L77
        L71:
            if (r3 == 0) goto L7e
            r3.close()     // Catch: java.io.IOException -> L77
            throw r1
        L77:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r5, r6, r7, r8)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L7e:
            throw r1
        L7f:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C443490HKm.LIZJ(java.lang.String):java.lang.String");
    }

    public static String LIZIZ(String str, String str2) {
        String str3 = File.separator;
        if (str.endsWith(str3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(str3);
        sb2.append(str2);
        return StringBuilderCache.release(sb2);
    }
}
