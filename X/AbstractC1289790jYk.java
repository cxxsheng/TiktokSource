package X;

import com.bytedance.apm.agent.instrumentation.io.StreamCompleteEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: X.0jYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1289790jYk extends InputStream {
    public static final C1289770jYi f = C1289830jYo.LIZ;
    public long a;
    public final C1289810jYm b = new C1289810jYm();
    public final ByteBuffer c;
    public final boolean d;
    public final InputStream e;

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        if (!markSupported()) {
            return;
        }
        try {
            this.e.reset();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingInputStreamParent", "res6", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        int iRemaining;
        try {
            if (this.d) {
                iRemaining = this.c.remaining();
            } else {
                iRemaining = 0;
            }
            return iRemaining + this.e.available();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingInputStreamParent", "ava", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            InputStream inputStream = this.e;
            if (inputStream != null) {
                inputStream.close();
            }
            if (!this.b.LIZIZ()) {
                this.b.LIZJ(new StreamCompleteEvent(this, this.a));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingInputStreamParent", "clo", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        if (!markSupported()) {
            return;
        }
        this.e.mark(i);
    }

    public final void LIZ(Exception exc) {
        if (!this.b.LIZIZ()) {
            this.b.LIZLLL(new StreamCompleteEvent(this, this.a, exc));
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        if (this.d) {
            synchronized (this.c) {
                if (this.c.remaining() >= j) {
                    this.c.position((int) j);
                    this.a += j;
                    return j;
                }
                j -= this.c.remaining();
                if (j > 0) {
                    ByteBuffer byteBuffer = this.c;
                    byteBuffer.position(byteBuffer.remaining());
                } else {
                    throw new IOException("Failed to partial read from buffer (skip)");
                }
            }
        }
        try {
            long jSkip = this.e.skip(j);
            this.a += jSkip;
            return jSkip;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingInputStreamParent", "sk", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    public AbstractC1289790jYk(InputStream inputStream, boolean z) {
        ByteBuffer byteBufferAllocate;
        int i;
        this.e = inputStream;
        this.d = z;
        if (!z) {
            byteBufferAllocate = null;
        } else {
            byteBufferAllocate = ByteBuffer.allocate(2048);
        }
        this.c = byteBufferAllocate;
        if (byteBufferAllocate != null && byteBufferAllocate.hasArray()) {
            synchronized (byteBufferAllocate) {
                try {
                    i = inputStream.read(byteBufferAllocate.array(), 0, byteBufferAllocate.capacity());
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingInputStreamParent", "fillBuffer", "java/io/IOException", ProfileManager.VERSION);
                    C1289770jYi c1289770jYi = f;
                    e.toString();
                    c1289770jYi.LIZ();
                }
                if (i <= 0) {
                    this.c.limit(0);
                } else if (i < this.c.capacity()) {
                    this.c.limit(i);
                }
            }
        }
    }

    public final int LIZIZ(int i, int i2, byte[] bArr) {
        if (!this.c.hasRemaining()) {
            return -1;
        }
        int iRemaining = this.c.remaining();
        this.c.get(bArr, i, i2);
        return iRemaining - this.c.remaining();
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int iLIZIZ;
        int i3 = 0;
        if (this.d) {
            synchronized (this.c) {
                if (this.c.remaining() >= i2) {
                    int iLIZIZ2 = LIZIZ(i, i2, bArr);
                    if (iLIZIZ2 >= 0) {
                        this.a += iLIZIZ2;
                        return iLIZIZ2;
                    }
                    throw new IOException("Failed to readBuffer()");
                }
                int iRemaining = this.c.remaining();
                if (iRemaining > 0) {
                    iLIZIZ = LIZIZ(i, iRemaining, bArr);
                    if (iLIZIZ >= 0) {
                        i2 -= iLIZIZ;
                        this.a += iLIZIZ;
                    } else {
                        throw new IOException("Failed to partial read from buffer");
                    }
                } else {
                    iLIZIZ = 0;
                }
            }
        } else {
            iLIZIZ = 0;
        }
        try {
            InputStream inputStream = this.e;
            if (inputStream != null && (i3 = inputStream.read(bArr, i + iLIZIZ, i2)) < 0) {
                if (iLIZIZ <= 0) {
                    if (!this.b.LIZIZ()) {
                        this.b.LIZJ(new StreamCompleteEvent(this, this.a));
                    }
                    return i3;
                }
                return iLIZIZ;
            }
            this.a += i3;
            return i3 + iLIZIZ;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingInputStreamParent", "rea", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }
}
