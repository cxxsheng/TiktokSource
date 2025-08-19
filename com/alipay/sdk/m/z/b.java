package com.alipay.sdk.m.z;

/* loaded from: classes.dex */
public final class b {
    /* JADX WARN: Can't wrap try/catch for region: R(2:(3:31|7|(1:9)(0))|27) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(java.lang.String r7, java.lang.String r8) throws java.lang.Throwable {
        /*
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r5 = 0
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L38
            r4.<init>(r7, r8)     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L38
            boolean r0 = r4.exists()     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L38
            if (r0 != 0) goto L12
            return r5
        L12:
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L38
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L38
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L38
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L38
            java.lang.String r0 = "UTF-8"
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L38
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L30 java.io.IOException -> L38
        L23:
            java.lang.String r0 = r3.readLine()     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L37
            if (r0 == 0) goto L3b
            r6.append(r0)     // Catch: java.lang.Throwable -> L2d java.io.IOException -> L37
            goto L23
        L2d:
            r0 = move-exception
            r5 = r3
            goto L31
        L30:
            r0 = move-exception
        L31:
            if (r5 == 0) goto L36
            r5.close()     // Catch: java.lang.Throwable -> L36
        L36:
            throw r0
        L37:
            r5 = r3
        L38:
            if (r5 == 0) goto L3e
            r3 = r5
        L3b:
            r3.close()     // Catch: java.lang.Throwable -> L3e
        L3e:
            java.lang.String r0 = r6.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.z.b.a(java.lang.String, java.lang.String):java.lang.String");
    }
}
