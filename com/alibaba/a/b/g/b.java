package com.alibaba.a.b.g;

import com.GlobalProxyLancet;
import com.alibaba.a.b.d.a;
import com.alibaba.a.b.d.e;
import com.alibaba.a.b.d.i;
import com.alibaba.a.b.d.l;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes41.dex */
public abstract class b implements Runnable {
    public static volatile boolean a;
    public static int c;
    public static boolean f;
    public CallbackRunnable _d_p;
    public int b = -1;
    public float d = 200.0f;
    public int e;

    private int a(Boolean bool, long j) {
        if (j < 0) {
            return this.b;
        }
        float f2 = this.e / j;
        if (!bool.booleanValue()) {
            this.b /= 2;
            c++;
        } else {
            if (j > 45000) {
                return this.b;
            }
            this.b = (int) (((f2 * 45000.0f) / this.d) - c);
        }
        int i = this.b;
        if (i < 1) {
            this.b = 1;
            c = 0;
        } else if (i > 350) {
            this.b = 350;
        }
        i.a("UploadTask", "winsize:", Integer.valueOf(this.b));
        return this.b;
    }

    private int a(List<com.alibaba.a.b.e.b> list) {
        if (list == null) {
            return 0;
        }
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            String str = list.get(i2).b;
            if (str != null && "6005".equalsIgnoreCase(str)) {
                i++;
            }
        }
        return i;
    }

    private a.C0013a a(String str, Map<String, Object> map) {
        if (str != null) {
            byte[] bArr = e.a(2, str, map, false).b;
            i.a("UploadTask", "url:", str);
            if (bArr != null) {
                try {
                    String str2 = new String(bArr, "UTF-8");
                    i.a("UploadTask", "result:", str2);
                    return com.alibaba.a.b.d.a.a(str2);
                } catch (UnsupportedEncodingException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return a.C0013a.c;
    }

    private List<String> a(com.alibaba.a.b.e.b bVar) {
        return com.alibaba.a.b.a.a.b(bVar.b);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(3:33|29|3)|(3:35|4|5)|28|32|18|24|19|20|(1:(0))) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private byte[] a(java.lang.String r5) throws java.lang.Throwable {
        /*
            r4 = this;
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            r2 = 0
            java.util.zip.GZIPOutputStream r1 = new java.util.zip.GZIPOutputStream     // Catch: java.io.IOException -> L21 java.lang.Throwable -> L26
            r1.<init>(r3)     // Catch: java.io.IOException -> L21 java.lang.Throwable -> L26
            java.lang.String r0 = "UTF-8"
            byte[] r0 = r5.getBytes(r0)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            r1.write(r0)     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            r1.flush()     // Catch: java.lang.Throwable -> L1b java.io.IOException -> L1e
            r1.close()     // Catch: java.lang.Exception -> L32
            goto L32
        L1b:
            r0 = move-exception
            r2 = r1
            goto L27
        L1e:
            r0 = move-exception
            r2 = r1
            goto L22
        L21:
            r0 = move-exception
        L22:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> L26
            goto L2d
        L26:
            r0 = move-exception
        L27:
            if (r2 == 0) goto L2c
            r2.close()     // Catch: java.lang.Exception -> L2c
        L2c:
            throw r0
        L2d:
            if (r2 == 0) goto L32
            r2.close()     // Catch: java.lang.Exception -> L32
        L32:
            byte[] r1 = r3.toByteArray()
            java.lang.String r0 = "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK"
            byte[] r0 = com.alibaba.a.b.d.n.a(r1, r0)
            r3.close()     // Catch: java.lang.Exception -> L3f
        L3f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.a.b.g.b.a(java.lang.String):byte[]");
    }

    private Map<String, Object> b(List<com.alibaba.a.b.e.b> list) throws Throwable {
        if (list == null || list.size() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            List<String> listA = a(list.get(i));
            if (listA != null) {
                for (int i2 = 0; i2 < listA.size(); i2++) {
                    StringBuilder sb = (StringBuilder) map.get(listA.get(i2));
                    if (sb == null) {
                        sb = new StringBuilder();
                        map.put(listA.get(i2), sb);
                    } else {
                        sb.append("\n");
                    }
                    sb.append(list.get(i).a());
                }
            }
        }
        HashMap map2 = new HashMap();
        this.e = 0;
        for (Object obj : map.keySet()) {
            byte[] bArrA = a(((StringBuilder) map.get(obj)).toString());
            map2.put(obj, bArrA);
            this.e += bArrA.length;
        }
        float size = this.e / list.size();
        this.d = size;
        i.a("UploadTask", "averagePackageSize:", Float.valueOf(size));
        return map2;
    }

    public static boolean c() {
        return a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:63|(4:65|71|(1:73)|74)(2:66|(1:96)(4:68|(2:70|97)|84|80))|75|87|76|98|80) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00db, code lost:
    
        if (r11.size() != 0) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01bd, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01be, code lost:
    
        com.alibaba.a.b.d.i.a("UploadTask", "thread sleep interrupted", r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01d0, code lost:
    
        com.alibaba.a.b.g.b.a = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void d() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.a.b.g.b.d():void");
    }

    private int e() {
        if (this.b == -1) {
            String strA = l.a();
            this.b = "wifi".equalsIgnoreCase(strA) ? 20 : "4G".equalsIgnoreCase(strA) ? 16 : "3G".equalsIgnoreCase(strA) ? 12 : 8;
        }
        return this.b;
    }

    public abstract void a();

    public abstract void b();

    @Override // java.lang.Runnable
    public void run() {
        try {
            d();
            a();
        } catch (Throwable unused) {
        }
    }
}
