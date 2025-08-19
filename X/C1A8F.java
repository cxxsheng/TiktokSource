package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.InterruptedIOException;
import okio.Buffer;
import okio.Source;
import okio.Timeout;

/* renamed from: X.1A8F, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A8F implements Source {
    public final Buffer a = new Buffer();
    public final Buffer b = new Buffer();
    public final long c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ C1A8E f;

    @Override // okio.Source
    public final Timeout timeout() {
        return this.f.LJIIIIZZ;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f) {
            this.d = true;
            this.b.clear();
            this.f.notifyAll();
        }
        this.f.LIZ();
    }

    public final void LIZ() throws IOException {
        if (!this.d) {
            if (this.f.LJIIJ == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stream was reset: ");
            sb.append(this.f.LJIIJ);
            throw new IOException(StringBuilderCache.release(sb));
        }
        throw new IOException("stream closed");
    }

    public final void LIZIZ() throws IOException {
        this.f.LJIIIIZZ.enter();
        while (this.b.size() == 0 && !this.e && !this.d) {
            try {
                C1A8E c1a8e = this.f;
                if (c1a8e.LJIIJ != null) {
                    break;
                }
                try {
                    c1a8e.wait();
                } catch (InterruptedException unused) {
                    throw new InterruptedIOException();
                }
            } finally {
                this.f.LJIIIIZZ.exitAndThrowIfTimedOut();
            }
        }
    }

    public C1A8F(C1A8E c1a8e, long j) {
        this.f = c1a8e;
        this.c = j;
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) {
        if (j >= 0) {
            synchronized (this.f) {
                LIZIZ();
                LIZ();
                if (this.b.size() == 0) {
                    return -1L;
                }
                Buffer buffer2 = this.b;
                long j2 = buffer2.read(buffer, Math.min(j, buffer2.size()));
                C1A8E c1a8e = this.f;
                long j3 = c1a8e.LIZ + j2;
                c1a8e.LIZ = j3;
                if (j3 >= c1a8e.LIZLLL.f4558m.LIZIZ() / 2) {
                    C1A8E c1a8e2 = this.f;
                    c1a8e2.LIZLLL.LJIIJ(c1a8e2.LIZJ, c1a8e2.LIZ);
                    this.f.LIZ = 0L;
                }
                synchronized (this.f.LIZLLL) {
                    C1A8G c1a8g = this.f.LIZLLL;
                    long j4 = c1a8g.k + j2;
                    c1a8g.k = j4;
                    if (j4 >= c1a8g.f4558m.LIZIZ() / 2) {
                        C1A8G c1a8g2 = this.f.LIZLLL;
                        c1a8g2.LJIIJ(0, c1a8g2.k);
                        this.f.LIZLLL.k = 0L;
                    }
                }
                return j2;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byteCount < 0: ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
