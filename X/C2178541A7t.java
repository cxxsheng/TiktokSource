package X;

import java.io.EOFException;
import java.io.IOException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* renamed from: X.1A7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2178541A7t extends ForwardingSink {
    public boolean a;

    public void onException(IOException iOException) {
        throw null;
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.a) {
            return;
        }
        try {
            super.close();
        } catch (IOException e) {
            this.a = true;
            onException(e);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public final void flush() {
        if (this.a) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e) {
            this.a = true;
            onException(e);
        }
    }

    public C2178541A7t(Sink sink) {
        super(sink);
    }

    @Override // okio.ForwardingSink, okio.Sink
    public final void write(Buffer buffer, long j) throws EOFException {
        if (this.a) {
            buffer.skip(j);
            return;
        }
        try {
            super.write(buffer, j);
        } catch (IOException e) {
            this.a = true;
            onException(e);
        }
    }
}
