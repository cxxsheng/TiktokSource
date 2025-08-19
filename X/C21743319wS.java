package X;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.19wS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21743319wS extends FilterInputStream {
    public final byte[] a;
    public long b;

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() {
        if (read(this.a, 0, 1) == 1) {
            return this.a[0];
        }
        return -1;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public C21743319wS(InputStream inputStream) {
        super(inputStream);
        this.a = new byte[1];
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = super.read(bArr, i, i2);
        if (i3 != -1) {
            this.b += i2;
        }
        return i3;
    }
}
