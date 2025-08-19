package com.amap.api.col.s;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import java.io.ByteArrayOutputStream;

/* loaded from: classes41.dex */
public final class ds extends du {
    public static int a = 13;
    public static int b = 6;
    public Context e;

    @Override // com.amap.api.col.s.du
    public final byte[] a(byte[] bArr) {
        byte[] bArrA = a(this.e);
        byte[] bArr2 = new byte[bArrA.length + bArr.length];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArr, 0, bArr2, bArrA.length, bArr.length);
        return bArr2;
    }

    public static byte[] a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            try {
                bw.a(byteArrayOutputStream, "1.2." + a + "." + b);
                bw.a(byteArrayOutputStream, "Android");
                bw.a(byteArrayOutputStream, bo.r(context));
                bw.a(byteArrayOutputStream, bo.k(context));
                bw.a(byteArrayOutputStream, bo.h(context));
                bw.a(byteArrayOutputStream, Build.MANUFACTURER);
                bw.a(byteArrayOutputStream, Build.MODEL);
                bw.a(byteArrayOutputStream, Build.DEVICE);
                bw.a(byteArrayOutputStream, bo.t(context));
                bw.a(byteArrayOutputStream, bk.c(context));
                bw.a(byteArrayOutputStream, bk.d(context));
                bw.a(byteArrayOutputStream, bk.f(context));
                byteArrayOutputStream.write(new byte[]{0});
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    cl.c(th, "sm", "gh");
                    byteArrayOutputStream.close();
                    return byteArray;
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                        throw th2;
                    } finally {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        } catch (Throwable th3) {
            return byteArray;
        }
    }

    public ds(Context context, du duVar) {
        super(duVar);
        this.e = context;
    }
}
