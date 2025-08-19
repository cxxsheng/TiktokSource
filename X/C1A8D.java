package X;

import java.io.IOException;
import java.io.InterruptedIOException;
import okio.Buffer;
import okio.Sink;
import okio.Timeout;

/* renamed from: X.1A8D, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A8D implements Sink {
    public final Buffer a = new Buffer();
    public boolean b;
    public boolean c;
    public final /* synthetic */ C1A8E d;

    @Override // okio.Sink
    public final Timeout timeout() {
        return this.d.LJIIIZ;
    }

    @Override // okio.Sink, java.io.Flushable
    public final void flush() throws IOException {
        synchronized (this.d) {
            this.d.LIZIZ();
        }
        while (this.a.size() > 0) {
            LIZ(false);
            this.d.LIZLLL.r.flush();
        }
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        synchronized (this.d) {
            if (this.b) {
                return;
            }
            if (!this.d.LJII.c) {
                if (this.a.size() <= 0) {
                    C1A8E c1a8e = this.d;
                    c1a8e.LIZLLL.LJFF(c1a8e.LIZJ, true, null, 0L);
                } else {
                    while (this.a.size() > 0) {
                        LIZ(true);
                    }
                }
            }
            synchronized (this.d) {
                this.b = true;
            }
            this.d.LIZLLL.r.flush();
            this.d.LIZ();
        }
    }

    public C1A8D(C1A8E c1a8e) {
        this.d = c1a8e;
    }

    public final void LIZ(boolean z) throws IOException {
        C1A8E c1a8e;
        long jMin;
        C1A8E c1a8e2;
        boolean z2;
        synchronized (this.d) {
            this.d.LJIIIZ.enter();
            while (true) {
                try {
                    c1a8e = this.d;
                    if (c1a8e.LIZIZ > 0 || this.c || this.b || c1a8e.LJIIJ != null) {
                        break;
                    }
                    try {
                        c1a8e.wait();
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                } finally {
                }
            }
            c1a8e.LJIIIZ.exitAndThrowIfTimedOut();
            this.d.LIZIZ();
            jMin = Math.min(this.d.LIZIZ, this.a.size());
            c1a8e2 = this.d;
            c1a8e2.LIZIZ -= jMin;
        }
        c1a8e2.LJIIIZ.enter();
        try {
            C1A8E c1a8e3 = this.d;
            C1A8G c1a8g = c1a8e3.LIZLLL;
            int i = c1a8e3.LIZJ;
            if (z && jMin == this.a.size()) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1a8g.LJFF(i, z2, this.a, jMin);
        } finally {
        }
    }

    @Override // okio.Sink
    public final void write(Buffer buffer, long j) throws IOException {
        this.a.write(buffer, j);
        while (this.a.size() >= 16384) {
            LIZ(false);
        }
    }
}
