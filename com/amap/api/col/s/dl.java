package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import java.io.ByteArrayOutputStream;

/* loaded from: classes41.dex */
public final class dl {
    public Context a;
    public String b;
    public String c;
    public String d;
    public String e;

    public static byte[] a(int i) {
        return new byte[]{(byte) ((i >> 24) & 255), (byte) ((i >> 16) & 255), (byte) ((i >> 8) & 255), (byte) (i & 255)};
    }

    public final byte[] a() {
        ByteArrayOutputStream byteArrayOutputStream;
        int iCurrentTimeMillis = 0;
        byte[] bArr = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
            }
            try {
                bw.a(byteArrayOutputStream, this.c);
                bw.a(byteArrayOutputStream, this.d);
                bw.a(byteArrayOutputStream, this.b);
                bw.a(byteArrayOutputStream, String.valueOf(bo.n(this.a)));
                try {
                    iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                } catch (Throwable unused) {
                }
                byteArrayOutputStream.write(a(iCurrentTimeMillis));
                byteArrayOutputStream.write(b(this.e));
                byteArrayOutputStream.write(bw.a(this.e));
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
                byteArrayOutputStream2 = byteArrayOutputStream;
                try {
                    cl.c(th, "se", "tds");
                    if (byteArrayOutputStream2 != null) {
                        byteArrayOutputStream2.close();
                        return bArr;
                    }
                    return bArr;
                } catch (Throwable th3) {
                    if (byteArrayOutputStream2 != null) {
                        try {
                            byteArrayOutputStream2.close();
                            throw th3;
                        } catch (Throwable th4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                            throw th3;
                        }
                    }
                    throw th3;
                }
            }
        } catch (Throwable th5) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th5);
        }
    }

    public final void a(String str) {
        if (!TextUtils.isEmpty(str) && str.length() <= 65536) {
            this.e = str;
            return;
        }
        throw new bj("无效的参数 - IllegalArgumentException");
    }

    private byte[] b(String str) {
        if (TextUtils.isEmpty(str)) {
            return new byte[]{0, 0};
        }
        byte[] bArrA = bw.a(this.e);
        if (bArrA == null) {
            return new byte[]{0, 0};
        }
        return bw.a(bArrA.length);
    }

    public dl(Context context, String str, String str2, String str3) throws bj {
        if (!TextUtils.isEmpty(str3) && str3.length() <= 256) {
            this.a = context.getApplicationContext();
            this.c = str;
            this.d = str2;
            this.b = str3;
            return;
        }
        throw new bj("无效的参数 - IllegalArgumentException");
    }
}
