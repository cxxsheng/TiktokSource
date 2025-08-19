package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.net.ProtocolException;
import okio.Buffer;
import okio.Sink;
import okio.Timeout;

/* renamed from: X.1A7Z, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A7Z implements Sink {
    public boolean a;
    public final int b;
    public final Buffer c;

    @Override // okio.Sink, java.io.Flushable
    public final void flush() {
    }

    @Override // okio.Sink
    public final Timeout timeout() {
        return Timeout.NONE;
    }

    public C1A7Z() {
        this(-1);
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws ProtocolException {
        if (this.a) {
            return;
        }
        this.a = true;
        if (this.c.size() >= this.b) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content-length promised ");
        sb.append(this.b);
        sb.append(" bytes, but received ");
        sb.append(this.c.size());
        throw new ProtocolException(StringBuilderCache.release(sb));
    }

    public C1A7Z(int i) {
        this.c = new Buffer();
        this.b = i;
    }

    @Override // okio.Sink
    public final void write(Buffer buffer, long j) throws ProtocolException {
        if (!this.a) {
            C1292090jcS.LIZ(buffer.size(), 0L, j);
            if (this.b != -1 && this.c.size() > this.b - j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exceeded content-length limit of ");
                sb.append(this.b);
                sb.append(" bytes");
                throw new ProtocolException(StringBuilderCache.release(sb));
            }
            this.c.write(buffer, j);
            return;
        }
        throw new IllegalStateException("closed");
    }
}
