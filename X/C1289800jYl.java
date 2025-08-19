package X;

import com.bytedance.apm.agent.instrumentation.io.StreamCompleteEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.0jYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289800jYl extends OutputStream {
    public long a;
    public final OutputStream b;
    public final C1289810jYm c = new C1289810jYm();

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        try {
            OutputStream outputStream = this.b;
            if (outputStream != null) {
                outputStream.flush();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingOutputStream", "flu", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            OutputStream outputStream = this.b;
            if (outputStream != null) {
                outputStream.close();
            }
            if (!this.c.LIZIZ()) {
                this.c.LIZJ(new StreamCompleteEvent(this, this.a));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingOutputStream", "clo", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    public C1289800jYl(OutputStream outputStream) {
        this.b = outputStream;
    }

    public final void LIZ(Exception exc) {
        if (!this.c.LIZIZ()) {
            this.c.LIZLLL(new StreamCompleteEvent(this, this.a, exc));
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        try {
            OutputStream outputStream = this.b;
            if (outputStream != null) {
                outputStream.write(bArr);
                this.a += bArr.length;
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingOutputStream", "wr", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        try {
            OutputStream outputStream = this.b;
            if (outputStream != null) {
                this.a++;
                outputStream.write(i);
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingOutputStream", "wr", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        try {
            OutputStream outputStream = this.b;
            if (outputStream != null) {
                outputStream.write(bArr, i, i2);
                this.a += i2;
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.apm.agent.instrumentation.io.CountingOutputStream", "wr", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }
}
