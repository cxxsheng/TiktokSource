package X;

import android.text.TextUtils;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0HSs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445630HSs {
    public static List<String> LIZ;

    public static boolean LIZIZ(List list, List list2) {
        if (list.size() != list2.size()) {
            return false;
        }
        Collections.sort(list);
        Collections.sort(list2);
        for (int i = 0; i < list.size(); i++) {
            if (!TextUtils.equals((CharSequence) list.get(i), (CharSequence) list2.get(i))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(android.app.Application r10, java.io.File r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445630HSs.LIZ(android.app.Application, java.io.File):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZJ(java.util.jar.JarFile r12, java.util.jar.JarEntry r13, byte[] r14) throws java.lang.Throwable {
        /*
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r4 = "1"
            java.lang.String r3 = "loadEntryCertificates"
            java.lang.String r2 = "c.b.hot3.ru.che1.SignChecker"
            r7 = 0
            java.io.InputStream r5 = r12.getInputStream(r13)     // Catch: java.io.IOException -> L26 java.lang.Throwable -> L9b
        Ld:
            int r1 = r5.read(r14)     // Catch: java.io.IOException -> L24 java.lang.Throwable -> L98
            r0 = -1
            if (r1 != r0) goto Ld
            java.security.cert.Certificate[] r10 = r13.getCertificates()     // Catch: java.io.IOException -> L24 java.lang.Throwable -> L98
            r5.close()     // Catch: java.io.IOException -> L1c
            goto L3c
        L1c:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r6, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            goto L3c
        L24:
            r0 = move-exception
            goto L28
        L26:
            r0 = move-exception
            r5 = r7
        L28:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r6, r4)     // Catch: java.lang.Throwable -> L98
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L98
            if (r5 == 0) goto L3b
            r5.close()     // Catch: java.io.IOException -> L34
            goto L3b
        L34:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r6, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L3b:
            r10 = r7
        L3c:
            if (r10 != 0) goto L3f
            return r7
        L3f:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            int r9 = r10.length     // Catch: java.security.cert.CertificateEncodingException -> L8e
            r7 = 0
        L46:
            if (r7 >= r9) goto L97
            r0 = r10[r7]     // Catch: java.security.cert.CertificateEncodingException -> L8e
            byte[] r12 = r0.getEncoded()     // Catch: java.security.cert.CertificateEncodingException -> L8e
            int r11 = r12.length     // Catch: java.security.cert.CertificateEncodingException -> L8e
            int r0 = r11 * 2
            char[] r6 = new char[r0]     // Catch: java.security.cert.CertificateEncodingException -> L8e
            r5 = 0
        L54:
            if (r5 >= r11) goto L7d
            r14 = r12[r5]     // Catch: java.security.cert.CertificateEncodingException -> L8e
            int r0 = r14 >> 4
            r0 = r0 & 15
            int r1 = r5 * 2
            r13 = 10
            if (r0 < r13) goto L66
            int r0 = r0 + 97
            int r0 = r0 - r13
            goto L68
        L66:
            int r0 = r0 + 48
        L68:
            char r0 = (char) r0     // Catch: java.security.cert.CertificateEncodingException -> L8e
            r6[r1] = r0     // Catch: java.security.cert.CertificateEncodingException -> L8e
            r0 = r14 & 15
            int r1 = r1 + 1
            if (r0 < r13) goto L75
            int r0 = r0 + 97
            int r0 = r0 - r13
            goto L77
        L75:
            int r0 = r0 + 48
        L77:
            char r0 = (char) r0     // Catch: java.security.cert.CertificateEncodingException -> L8e
            r6[r1] = r0     // Catch: java.security.cert.CertificateEncodingException -> L8e
            int r5 = r5 + 1
            goto L54
        L7d:
            java.lang.String r1 = new java.lang.String     // Catch: java.security.cert.CertificateEncodingException -> L8e
            r1.<init>(r6)     // Catch: java.security.cert.CertificateEncodingException -> L8e
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.security.cert.CertificateEncodingException -> L8e
            if (r0 != 0) goto L8b
            r8.add(r1)     // Catch: java.security.cert.CertificateEncodingException -> L8e
        L8b:
            int r7 = r7 + 1
            goto L46
        L8e:
            r1 = move-exception
            java.lang.String r0 = "java/security/cert/CertificateEncodingException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L97:
            return r8
        L98:
            r1 = move-exception
            r7 = r5
            goto L9c
        L9b:
            r1 = move-exception
        L9c:
            if (r7 == 0) goto La9
            r7.close()     // Catch: java.io.IOException -> La2
            throw r1
        La2:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r6, r4)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        La9:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445630HSs.LIZJ(java.util.jar.JarFile, java.util.jar.JarEntry, byte[]):java.util.List");
    }
}
