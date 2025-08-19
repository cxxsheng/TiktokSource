package X;

import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.1Bqc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221671Bqc extends OutputStream {
    public final OutputStream a;
    public int b;

    public C2221671Bqc(OutputStream outputStream) {
        this.a = outputStream;
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        this.a.write(i);
        this.b++;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        this.a.write(bArr);
        this.b += bArr.length;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        this.a.write(bArr, i, i2);
        this.b += i2;
    }
}
