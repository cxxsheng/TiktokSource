package com.alipay.sdk.m.p;

import com.alipay.sdk.m.u.n;
import java.io.ByteArrayInputStream;
import java.util.Locale;

/* loaded from: classes21.dex */
public final class c {
    public boolean a;
    public String b = n.a(24);

    public c(boolean z) {
        this.a = z;
    }

    public static int a(String str) {
        return Integer.parseInt(str);
    }

    public static String a(int i) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] a(byte[]... r7) throws java.lang.Throwable {
        /*
            r1 = 0
            if (r7 == 0) goto L5d
            int r0 = r7.length
            if (r0 == 0) goto L5d
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L45
            r6.<init>()     // Catch: java.lang.Exception -> L3b java.lang.Throwable -> L45
            java.io.DataOutputStream r5 = new java.io.DataOutputStream     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L38
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L35 java.lang.Exception -> L38
            int r4 = r7.length     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L42
            r3 = 0
        L12:
            if (r3 >= r4) goto L28
            r2 = r7[r3]     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L42
            int r0 = r2.length     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L42
            java.lang.String r0 = a(r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L42
            byte[] r0 = r0.getBytes()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L42
            r5.write(r0)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L42
            r5.write(r2)     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L42
            int r3 = r3 + 1
            goto L12
        L28:
            r5.flush()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L42
            byte[] r1 = r6.toByteArray()     // Catch: java.lang.Exception -> L33 java.lang.Throwable -> L42
            r6.close()     // Catch: java.lang.Exception -> L59
            goto L59
        L33:
            r0 = move-exception
            goto L3e
        L35:
            r0 = move-exception
            r5 = r1
            goto L43
        L38:
            r0 = move-exception
            r5 = r1
            goto L3e
        L3b:
            r0 = move-exception
            r6 = r1
            r5 = r1
        L3e:
            com.alipay.sdk.m.u.e.a(r0)     // Catch: java.lang.Throwable -> L42
            goto L52
        L42:
            r0 = move-exception
        L43:
            r1 = r6
            goto L47
        L45:
            r0 = move-exception
            r5 = r1
        L47:
            if (r1 == 0) goto L4c
            r1.close()     // Catch: java.lang.Exception -> L4c
        L4c:
            if (r5 == 0) goto L51
            r5.close()     // Catch: java.lang.Exception -> L51
        L51:
            throw r0
        L52:
            if (r6 == 0) goto L57
            r6.close()     // Catch: java.lang.Exception -> L57
        L57:
            if (r5 == 0) goto L5c
        L59:
            r5.close()     // Catch: java.lang.Exception -> L5c
        L5c:
            return r1
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.m.p.c.a(byte[][]):byte[]");
    }

    public static byte[] a(String str, String str2) {
        return com.alipay.sdk.m.n.d.a(str, str2);
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0064: IF  (r4 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:52:? (LINE:33947748), block:B:24:0x0064 */
    public b a(d dVar, String str) {
        ByteArrayInputStream byteArrayInputStream;
        String str2;
        String str3;
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream(dVar.a());
                try {
                    byte[] bArr = new byte[5];
                    byteArrayInputStream.read(bArr);
                    byte[] bArr2 = new byte[a(new String(bArr))];
                    byteArrayInputStream.read(bArr2);
                    str2 = new String(bArr2);
                } catch (Exception e) {
                    e = e;
                    str2 = null;
                }
                try {
                    byte[] bArr3 = new byte[5];
                    byteArrayInputStream.read(bArr3);
                    int iA = a(new String(bArr3));
                    if (iA > 0) {
                        byte[] bArrB = new byte[iA];
                        byteArrayInputStream.read(bArrB);
                        if (this.a) {
                            bArrB = a(this.b, bArrB, str);
                        }
                        if (dVar.b()) {
                            bArrB = com.alipay.sdk.m.n.b.b(bArrB);
                        }
                        str3 = new String(bArrB);
                    } else {
                        str3 = null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    com.alipay.sdk.m.u.e.a(e);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    str3 = null;
                    if (str2 == null && str3 == null) {
                        return null;
                    }
                    return new b(str2, str3);
                }
                try {
                    byteArrayInputStream.close();
                } catch (Exception unused2) {
                    if (str2 == null) {
                        return null;
                    }
                    return new b(str2, str3);
                }
            } finally {
            }
        } catch (Exception e3) {
            e = e3;
            byteArrayInputStream = null;
            str2 = null;
        } catch (Throwable th) {
            throw th;
        }
        return new b(str2, str3);
    }

    public static byte[] b(String str, byte[] bArr, String str2) {
        return com.alipay.sdk.m.n.e.b(str, bArr, str2);
    }

    public static byte[] a(String str, byte[] bArr, String str2) {
        return com.alipay.sdk.m.n.e.a(str, bArr, str2);
    }

    public d a(b bVar, boolean z, String str) {
        byte[] bArrA;
        if (bVar == null) {
            return null;
        }
        byte[] bytes = bVar.b().getBytes();
        byte[] bytes2 = bVar.a().getBytes();
        if (z) {
            try {
                bytes2 = com.alipay.sdk.m.n.b.a(bytes2);
            } catch (Exception unused) {
                z = false;
            }
        }
        if (this.a) {
            bArrA = a(bytes, a(this.b, com.alipay.sdk.m.l.a.f), b(this.b, bytes2, str));
        } else {
            bArrA = a(bytes, bytes2);
        }
        return new d(z, bArrA);
    }
}
