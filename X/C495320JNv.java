package X;

import com.bytedance.brotli.Brotli;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: X.0JNv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C495320JNv extends InputStream {
    public final byte[] a = new byte[4096];
    public int b;
    public int c;
    public final ByteBuffer d;
    public InputStream e;
    public volatile long f;
    public final boolean g;

    @Override // java.io.InputStream
    public final int read() {
        if (!LIZ()) {
            return -1;
        }
        return this.d.get();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f == 0) {
            return;
        }
        synchronized (this) {
            if (this.f == 0) {
                return;
            }
            InputStream inputStream = this.e;
            if (inputStream != null) {
                inputStream.close();
            }
            Brotli.destroy(this.f, this.g);
            this.f = 0L;
        }
    }

    public final boolean LIZ() throws IOException {
        int i;
        if (this.d.hasRemaining()) {
            return true;
        }
        do {
            if (this.b == this.c) {
                this.b = 0;
                InputStream inputStream = this.e;
                if (inputStream != null) {
                    i = inputStream.read(this.a, 0, 4096);
                    if (i < 0) {
                        inputStream.close();
                        this.e = null;
                        i = 0;
                    }
                    this.c = i;
                } else {
                    i = 0;
                    this.c = i;
                }
            }
            int iProcess = Brotli.process(this.f, this.g, this.a, this.b, this.c, this.d);
            if (iProcess >= 0) {
                int i2 = 65535 & iProcess;
                this.b += iProcess >>> 16;
                if (i2 != 0) {
                    this.d.position(0).limit(i2);
                    return true;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BrotliDecompress returns ");
                sb.append(-iProcess);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        } while (this.c != 0);
        return false;
    }

    public C495320JNv(InputStream inputStream, long j, boolean z) {
        this.e = inputStream;
        this.f = j;
        this.g = z;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4096);
        byteBufferAllocateDirect.limit(0);
        this.d = byteBufferAllocateDirect;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        if (!LIZ()) {
            return -1;
        }
        int iRemaining = this.d.remaining();
        if (i2 > iRemaining) {
            i2 = iRemaining;
        }
        this.d.get(bArr, i, i2);
        return i2;
    }
}
