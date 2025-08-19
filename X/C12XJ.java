package X;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.12XJ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12XJ extends InputStream {
    public final InputStream a;
    public final C12XK b;
    public int c;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.a.close();
    }

    @Override // java.io.InputStream
    public final int available() {
        int i;
        int count = this.b.getCount();
        int i2 = this.c;
        if (i2 < count) {
            i = count - i2;
        } else {
            i = 0;
        }
        return i + this.a.available();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.c < this.b.getCount()) {
            byte[] bArrLIZ = this.b.LIZ();
            int i = this.c;
            this.c = i + 1;
            return bArrLIZ[i];
        }
        int i2 = this.a.read();
        if (i2 >= 0) {
            this.b.write(i2);
            this.c++;
        }
        return i2;
    }

    public C12XJ(InputStream inputStream) {
        this.a = inputStream;
        this.b = new C12XK();
        this.c = 0;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        int i;
        int i2 = (int) j;
        int count = this.b.getCount();
        int i3 = this.c;
        if (i3 < count) {
            i = count - i3;
        } else {
            i = 0;
        }
        if (i2 <= i) {
            this.c = i3 + i2;
            return j;
        }
        this.c = i3 + i;
        byte[] bArr = new byte[i2 - i];
        int i4 = this.a.read(bArr);
        if (i4 > 0) {
            this.b.write(bArr, 0, i4);
            this.c += i4;
        }
        return i4;
    }

    public C12XJ(C12XJ c12xj, int i) {
        this.a = c12xj.a;
        this.b = c12xj.b;
        this.c = i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int count = this.b.getCount();
        int i4 = this.c;
        if (i4 < count && (i3 = count - i4) > 0) {
            if (i3 >= i2) {
                System.arraycopy(this.b.LIZ(), this.c, bArr, i, i2);
            } else {
                System.arraycopy(this.b.LIZ(), this.c, bArr, i, i3);
                int i5 = this.a.read(bArr, i, i2 - i3);
                if (i5 > 0) {
                    this.b.write(bArr, i, i5);
                    i2 = i5 + i3;
                } else {
                    i2 = i3;
                }
            }
        } else {
            i2 = this.a.read(bArr, i, i2);
            if (i2 > 0) {
                this.b.write(bArr, i, i2);
            } else {
                i2 = 0;
            }
        }
        this.c += i2;
        return i2;
    }
}
