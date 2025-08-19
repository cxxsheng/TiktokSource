package X;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.19sX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21719019sX extends FilterInputStream {
    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int available() throws IOException {
        try {
            return super.available();
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            ((FilterInputStream) this).in.close();
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void reset() {
        try {
            ((FilterInputStream) this).in.reset();
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i;
        try {
            int i2 = ((FilterInputStream) this).in.read();
            if (i2 != -1) {
                i = 1;
            } else {
                i = -1;
            }
            C21718919sW c21718919sW = (C21718919sW) this;
            synchronized (c21718919sW) {
                if (i != -1) {
                    c21718919sW.a += i;
                }
            }
            return i2;
        } catch (IOException e) {
            throw e;
        }
    }

    public AbstractC21719019sX(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final synchronized void mark(int i) {
        ((FilterInputStream) this).in.mark(i);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return ((FilterInputStream) this).in.skip(j);
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            int i = ((FilterInputStream) this).in.read(bArr);
            C21718919sW c21718919sW = (C21718919sW) this;
            synchronized (c21718919sW) {
                if (i != -1) {
                    c21718919sW.a += i;
                }
            }
            return i;
        } catch (IOException e) {
            throw e;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
            C21718919sW c21718919sW = (C21718919sW) this;
            synchronized (c21718919sW) {
                if (i3 != -1) {
                    c21718919sW.a += i3;
                }
            }
            return i3;
        } catch (IOException e) {
            throw e;
        }
    }
}
