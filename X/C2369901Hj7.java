package X;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.1Hj7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2369901Hj7 extends InputStream {
    public final int a;
    public final InputStream b;
    public int c;
    public long d;

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.c >= this.a) {
            return -1;
        }
        long jNanoTime = System.nanoTime();
        int i = this.b.read();
        this.d += System.nanoTime() - jNanoTime;
        if (i >= 0) {
            this.c++;
        }
        return i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    public C2369901Hj7(int i, InputStream inputStream) {
        this.a = i;
        this.b = inputStream;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.a - this.c;
        if (i3 <= 0) {
            return -1;
        }
        if (i3 < i2) {
            i2 = i3;
        }
        long jNanoTime = System.nanoTime();
        int i4 = this.b.read(bArr, i, i2);
        this.d += System.nanoTime() - jNanoTime;
        if (i4 >= 0) {
            this.c += i4;
        }
        return i4;
    }
}
