package com.amap.api.col.s;

import com.GlobalProxyLancet;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* renamed from: com.amap.api.col.s.do, reason: invalid class name */
/* loaded from: classes41.dex */
public final class Cdo extends du {
    public ByteArrayOutputStream a;

    public Cdo() {
        this.a = new ByteArrayOutputStream();
    }

    @Override // com.amap.api.col.s.du
    public final void b(byte[] bArr) {
        try {
            this.a.write(bArr);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public Cdo(du duVar) {
        super(duVar);
        this.a = new ByteArrayOutputStream();
    }

    @Override // com.amap.api.col.s.du
    public final byte[] a(byte[] bArr) throws IOException {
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
