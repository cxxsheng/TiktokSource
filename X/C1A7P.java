package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import okio.Buffer;

/* renamed from: X.1A7P, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A7P extends C1A7V {
    public long d;
    public final /* synthetic */ C1A7F e;

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.b) {
            return;
        }
        if (this.d != 0) {
            if (!C1292090jcS.LJIIJ(this, 100, TimeUnit.MILLISECONDS)) {
                LIZIZ();
            }
        }
        this.b = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1A7P(C1A7F c1a7f, long j) throws IOException {
        super(c1a7f);
        this.e = c1a7f;
        this.d = j;
        if (j == 0) {
            LIZ();
        }
    }

    @Override // okio.Source
    public final long read(Buffer buffer, long j) throws IOException {
        if (j >= 0) {
            if (!this.b) {
                long j2 = this.d;
                if (j2 == 0) {
                    return -1L;
                }
                long j3 = this.e.LIZIZ.read(buffer, Math.min(j2, j));
                if (j3 != -1) {
                    long j4 = this.d - j3;
                    this.d = j4;
                    if (j4 == 0) {
                        LIZ();
                    }
                    return j3;
                }
                LIZIZ();
                throw new ProtocolException("unexpected end of stream");
            }
            throw new IllegalStateException("closed");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("byteCount < 0: ");
        sb.append(j);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
