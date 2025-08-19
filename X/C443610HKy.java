package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* renamed from: X.0HKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443610HKy {
    public static volatile C443610HKy LIZLLL;
    public boolean LIZ;
    public boolean LIZIZ;
    public FileLock LIZJ;

    public final boolean LIZ(File file) {
        if (!file.exists()) {
            return false;
        }
        try {
            FileLock fileLockTryLock = new RandomAccessFile(file, "rwd").getChannel().tryLock();
            if (fileLockTryLock != null) {
                this.LIZJ = fileLockTryLock;
            }
            FileLock fileLock = this.LIZJ;
            if (fileLock == null) {
                return false;
            }
            if (!fileLock.isValid()) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.pul.h.FileLockHelper", "isFirstProcess", "java/lang/Throwable", ProfileManager.VERSION);
            if ((th instanceof IOException) && th.getMessage().contains("fcntl failed: EAGAIN")) {
                return false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }
}
