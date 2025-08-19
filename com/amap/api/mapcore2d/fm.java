package com.amap.api.mapcore2d;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.ByteArrayOutputStream;

/* loaded from: classes41.dex */
public class fm extends fo {
    public static int a = 13;
    public static int b = 6;
    public Context e;

    @Override // com.amap.api.mapcore2d.fo
    public byte[] a(byte[] bArr) {
        byte[] bArrA = a(this.e);
        byte[] bArr2 = new byte[bArrA.length + bArr.length];
        System.arraycopy(bArrA, 0, bArr2, 0, bArrA.length);
        System.arraycopy(bArr, 0, bArr2, bArrA.length, bArr.length);
        return bArr2;
    }

    private byte[] a(Context context) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = new byte[0];
        try {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("1.2.");
                sb.append(a);
                sb.append(".");
                sb.append(b);
                db.a(byteArrayOutputStream, StringBuilderCache.release(sb));
                db.a(byteArrayOutputStream, "Android");
                db.a(byteArrayOutputStream, cu.v(context));
                db.a(byteArrayOutputStream, cu.m(context));
                db.a(byteArrayOutputStream, cu.h(context));
                db.a(byteArrayOutputStream, Build.MANUFACTURER);
                db.a(byteArrayOutputStream, Build.MODEL);
                db.a(byteArrayOutputStream, Build.DEVICE);
                db.a(byteArrayOutputStream, cu.x(context));
                db.a(byteArrayOutputStream, cq.c(context));
                db.a(byteArrayOutputStream, cq.d(context));
                db.a(byteArrayOutputStream, cq.f(context));
                byteArrayOutputStream.write(new byte[]{0});
                byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    Cdo.c(th, "sm", "gh");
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

    public fm(Context context, fo foVar) {
        super(foVar);
        this.e = context;
    }
}
