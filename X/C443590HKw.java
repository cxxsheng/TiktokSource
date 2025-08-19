package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* renamed from: X.0HKw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443590HKw {
    public final String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public FileLock LIZLLL;

    public final void LIZJ() {
        try {
            this.LIZLLL.release();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.pus.set1.h.SettingsExclusiveFileLock", "releaseLockFile", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public C443590HKw(String str) {
        this.LIZ = str;
    }

    public final boolean LIZ(Context context) {
        try {
            if (this.LIZIZ) {
                return this.LIZJ;
            }
            this.LIZIZ = true;
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), this.LIZ);
            if (file.isDirectory()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            this.LIZJ = LIZIZ(file);
            C0H7Y.LIZ(context);
            file.getPath();
            return this.LIZJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.h.SettingsExclusiveFileLock", "isFirstLockFile", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.LIZJ = false;
            return false;
        }
    }

    public final boolean LIZIZ(File file) {
        if (!file.exists()) {
            return false;
        }
        try {
            FileLock fileLockTryLock = new RandomAccessFile(file, "rwd").getChannel().tryLock();
            if (fileLockTryLock != null) {
                this.LIZLLL = fileLockTryLock;
            }
            FileLock fileLock = this.LIZLLL;
            if (fileLock == null) {
                return false;
            }
            if (!fileLock.isValid()) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.set1.h.SettingsExclusiveFileLock", "isFirstProcess", "java/lang/Throwable", ProfileManager.VERSION);
            if ((th instanceof IOException) && th.getMessage().contains("fcntl failed: EAGAIN")) {
                return false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }
}
