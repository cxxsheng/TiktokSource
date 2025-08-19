package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0jYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1289850jYq extends InputStream {
    public final InputStream a;

    public void LIZ(IOException iOException) {
        throw null;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.a.markSupported();
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        try {
            return this.a.available();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.falconx.sta4.InputStreamProxy", "ava", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            this.a.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.falconx.sta4.InputStreamProxy", "clo", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        try {
            this.a.reset();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.falconx.sta4.InputStreamProxy", "res6", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        try {
            return this.a.read();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.falconx.sta4.InputStreamProxy", "rea", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    public C1289850jYq(InputStream inputStream) {
        this.a = inputStream;
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.a.mark(i);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        try {
            return this.a.read(bArr);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.falconx.sta4.InputStreamProxy", "rea", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        try {
            return this.a.skip(j);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.falconx.sta4.InputStreamProxy", "sk", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            return this.a.read(bArr, i, i2);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.falconx.sta4.InputStreamProxy", "rea", "java/io/IOException", ProfileManager.VERSION);
            LIZ(e);
            throw e;
        }
    }
}
