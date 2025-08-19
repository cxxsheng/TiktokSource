package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.0jfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1294240jfv extends FilterOutputStream {
    public final /* synthetic */ C1294280jfz a;

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            ((FilterOutputStream) this).out.close();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis19", "clo", "java/io/IOException", ProfileManager.VERSION);
            this.a.LIZIZ = true;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        try {
            ((FilterOutputStream) this).out.flush();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis19", "flu", "java/io/IOException", ProfileManager.VERSION);
            this.a.LIZIZ = true;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        try {
            ((FilterOutputStream) this).out.write(i);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis19", "wr", "java/io/IOException", ProfileManager.VERSION);
            this.a.LIZIZ = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1294240jfv(C1294280jfz c1294280jfz, OutputStream outputStream) {
        super(outputStream);
        this.a = c1294280jfz;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        try {
            ((FilterOutputStream) this).out.write(bArr, i, i2);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.dis19", "wr", "java/io/IOException", ProfileManager.VERSION);
            this.a.LIZIZ = true;
        }
    }
}
