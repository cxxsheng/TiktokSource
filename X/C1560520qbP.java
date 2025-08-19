package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.InputStream;

/* renamed from: X.0qbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560520qbP extends InputStream {
    public long a;
    public final InterfaceC1560510qbO b;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.b.position(this.a);
    }

    @Override // java.io.InputStream
    public final int available() {
        long length = this.b.length() - this.b.position();
        if (length > UserPublishActiveness.INVALID_VALUE) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return (int) length;
    }

    @Override // java.io.InputStream
    public final int read() {
        return this.b.read();
    }

    public C1560520qbP(InterfaceC1560510qbO interfaceC1560510qbO) {
        this.b = interfaceC1560510qbO;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.b.skip(j);
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.a = i;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        return this.b.read(bArr);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        return this.b.read(bArr, i, i2);
    }
}
