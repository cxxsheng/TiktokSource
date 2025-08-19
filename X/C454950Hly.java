package X;

import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0Hly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454950Hly<T extends InputStream> extends InputStream {
    public final T a;
    public Runnable b;
    public boolean c = true;

    public final void finalize() {
        close();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.a.markSupported();
    }

    public final void LIZ() throws IOException {
        if (this.c) {
        } else {
            throw new IOException("InputStream is closed.");
        }
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        LIZ();
        return this.a.available();
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        LIZ();
        this.a.reset();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.c) {
            this.c = false;
            Runnable runnable = this.b;
            if (runnable != null) {
                runnable.run();
                this.b = null;
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        LIZ();
        return this.a.read();
    }

    public C454950Hly(C453860HkD c453860HkD) {
        this.a = c453860HkD;
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.a.mark(i);
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        LIZ();
        return this.a.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        LIZ();
        return this.a.read(bArr);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        LIZ();
        return this.a.read(bArr, i, i2);
    }
}
