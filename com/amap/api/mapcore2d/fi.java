package com.amap.api.mapcore2d;

import com.GlobalProxyLancet;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* loaded from: classes41.dex */
public class fi extends fo {
    public ByteArrayOutputStream a;

    public fi() {
        this.a = new ByteArrayOutputStream();
    }

    public fi(fo foVar) {
        super(foVar);
        this.a = new ByteArrayOutputStream();
    }

    @Override // com.amap.api.mapcore2d.fo
    public void b(byte[] bArr) {
        try {
            this.a.write(bArr);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.amap.api.mapcore2d.fo
    public byte[] a(byte[] bArr) throws IOException {
        byte[] byteArray = this.a.toByteArray();
        try {
            this.a.close();
        } catch (IOException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.a = new ByteArrayOutputStream();
        return byteArray;
    }
}
