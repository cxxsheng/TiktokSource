package X;

import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.ResourceReleaser;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0z7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888000z7b extends InputStream {
    public final InputStream a;
    public final byte[] b;
    public final ResourceReleaser<byte[]> c;
    public int d;
    public int e;
    public boolean f;

    public final void LIZ() throws IOException {
        if (!this.f) {
        } else {
            throw new IOException("stream already closed");
        }
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        boolean z;
        if (this.e <= this.d) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        LIZ();
        return (this.d - this.e) + this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.f) {
            this.f = true;
            this.c.release(this.b);
            super.close();
        }
    }

    public final void finalize() throws Throwable {
        if (!this.f) {
            FLog.e("PooledByteInputStream", "Finalized without closing");
            close();
        }
        super.finalize();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        boolean z;
        if (this.e <= this.d) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        LIZ();
        if (this.e >= this.d) {
            int i = this.a.read(this.b);
            if (i <= 0) {
                return -1;
            }
            this.d = i;
            this.e = 0;
        }
        byte[] bArr = this.b;
        int i2 = this.e;
        this.e = i2 + 1;
        return bArr[i2] & 255;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        boolean z;
        if (this.e <= this.d) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        LIZ();
        int i = this.d;
        int i2 = this.e;
        long j2 = i - i2;
        if (j2 >= j) {
            this.e = (int) (i2 + j);
            return j;
        }
        this.e = i;
        return j2 + this.a.skip(j - j2);
    }

    public C1888000z7b(InputStream inputStream, byte[] bArr, InterfaceC1889000z9D interfaceC1889000z9D) {
        Preconditions.checkNotNull(inputStream);
        this.a = inputStream;
        Preconditions.checkNotNull(bArr);
        this.b = bArr;
        Preconditions.checkNotNull(interfaceC1889000z9D);
        this.c = interfaceC1889000z9D;
        this.d = 0;
        this.e = 0;
        this.f = false;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        boolean z;
        if (this.e <= this.d) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        LIZ();
        if (this.e >= this.d) {
            int i3 = this.a.read(this.b);
            if (i3 <= 0) {
                return -1;
            }
            this.d = i3;
            this.e = 0;
        }
        int iMin = Math.min(this.d - this.e, i2);
        System.arraycopy(this.b, this.e, bArr, i, iMin);
        this.e += iMin;
        return iMin;
    }
}
