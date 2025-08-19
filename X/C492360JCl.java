package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.0JCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C492360JCl extends InputStream {
    public volatile InputStream a;

    @Override // java.io.InputStream
    public final int available() {
        LIZ();
        return this.a.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        LIZ();
        this.a.close();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        LIZ();
        return this.a.markSupported();
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        LIZ();
        this.a.reset();
    }

    public final void LIZ() {
        if (this.a != null) {
            return;
        }
        synchronized (this) {
            while (this.a == null) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.str11.inp15", "wafostr1se", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() {
        LIZ();
        return this.a.read();
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        LIZ();
        this.a.mark(i);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) {
        LIZ();
        return this.a.read(bArr);
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        LIZ();
        return this.a.skip(j);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) {
        LIZ();
        return this.a.read(bArr, i, i2);
    }
}
