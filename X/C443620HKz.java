package X;

import O.O;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0HKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443620HKz {
    public static final Map<String, C443620HKz> LIZLLL = new HashMap();
    public final String LIZ;
    public FileLock LIZIZ;
    public RandomAccessFile LIZJ;

    public final void LIZLLL() throws IOException {
        RandomAccessFile randomAccessFile;
        FileLock fileLock = this.LIZIZ;
        if (fileLock != null) {
            try {
                try {
                    fileLock.release();
                    try {
                        this.LIZIZ.close();
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.pus.h.BDFileLockHelper", "unLock", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    randomAccessFile = this.LIZJ;
                    if (randomAccessFile == null) {
                        return;
                    }
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.pus.h.BDFileLockHelper", "unLock", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    try {
                        this.LIZIZ.close();
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.pus.h.BDFileLockHelper", "unLock", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    }
                    randomAccessFile = this.LIZJ;
                    if (randomAccessFile == null) {
                        return;
                    }
                }
                try {
                    randomAccessFile.close();
                } catch (IOException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.pus.h.BDFileLockHelper", "unLock", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                }
            } catch (Throwable th) {
                try {
                    this.LIZIZ.close();
                } catch (IOException e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.pus.h.BDFileLockHelper", "unLock", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                }
                RandomAccessFile randomAccessFile2 = this.LIZJ;
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                        throw th;
                    } catch (IOException e6) {
                        CatcherTrace.reportThrowable(e6, "c.b.pus.h.BDFileLockHelper", "unLock", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    public C443620HKz(String str) {
        this.LIZ = str;
    }

    public static C443620HKz LIZ(String str) {
        C443620HKz c443620HKz;
        Map<String, C443620HKz> map = LIZLLL;
        C443620HKz c443620HKz2 = (C443620HKz) ((HashMap) map).get(str);
        if (c443620HKz2 == null) {
            synchronized (map) {
                c443620HKz = (C443620HKz) ((HashMap) map).get(str);
                if (c443620HKz == null) {
                    c443620HKz = new C443620HKz(str);
                    ((HashMap) map).put(str, c443620HKz);
                }
            }
            return c443620HKz;
        }
        return c443620HKz2;
    }

    public final void LIZIZ(Context context) {
        try {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), this.LIZ);
            if (file.isDirectory()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            if (!file.exists()) {
                file.createNewFile();
            }
            boolean zLIZJ = LIZJ(file);
            if (C0HZA.LIZ) {
                C0HZA.LIZIZ("FileLockHelper", O.C("isFirstLockFile: sIsFirst = ", Boolean.valueOf(zLIZJ), "  process = ", ToolUtils.LJIIIIZZ(context), file.getPath()));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.h.BDFileLockHelper", "lock", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final boolean LIZJ(File file) {
        if (!file.exists()) {
            return false;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
            this.LIZJ = randomAccessFile;
            FileLock fileLockLock = randomAccessFile.getChannel().lock();
            if (fileLockLock != null) {
                this.LIZIZ = fileLockLock;
            }
            FileLock fileLock = this.LIZIZ;
            if (fileLock == null) {
                return false;
            }
            if (!fileLock.isValid()) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.h.BDFileLockHelper", "loc2fi", "java/lang/Throwable", ProfileManager.VERSION);
            if ((th instanceof IOException) && th.getMessage().contains("fcntl failed: EAGAIN")) {
                return false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }
}
