package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* renamed from: X.0IHA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IHA implements Closeable {
    public final FileOutputStream a;
    public final FileLock b;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        try {
            FileLock fileLock = this.b;
            if (fileLock != null) {
                fileLock.release();
            }
        } finally {
            FileOutputStream fileOutputStream = this.a;
            if (fileOutputStream != null) {
                fileOutputStream.close();
            }
        }
    }

    public C0IHA(File file) throws InterruptedException, IOException {
        C0HT2.LIZLLL(file);
        this.a = new FileOutputStream(file);
        FileLock fileLockLock = null;
        int i = 0;
        Exception e = null;
        while (true) {
            i++;
            try {
                fileLockLock = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(this.a).lock();
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.b.reparo.co.par3.FileLockHelper", "<i", "java/lang/Exception", ProfileManager.VERSION);
                C2331381G7p.LIZ("FileLockHelper", "getInfoLock Thread failed time:10");
            }
            if (fileLockLock != null) {
                break;
            }
            try {
                Thread.sleep(10L);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.reparo.co.par3.FileLockHelper", "<i", "java/lang/Exception", ProfileManager.VERSION);
                C2331381G7p.LIZIZ("FileLockHelper", "getInfoLock Thread sleep exception", e3);
            }
            if (i >= 3) {
                if (fileLockLock == null) {
                    throw new IOException(O.C("FileLockHelper lock file failed: ", file.getAbsolutePath()), e);
                }
            }
        }
        this.b = fileLockLock;
    }
}
