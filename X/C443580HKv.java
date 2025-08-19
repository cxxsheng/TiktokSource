package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;

/* renamed from: X.0HKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C443580HKv {
    public boolean LIZ;
    public boolean LIZIZ;
    public FileLock LIZJ;
    public RandomAccessFile LIZLLL;

    public final boolean LIZ(File file) {
        boolean z = false;
        if (!file.exists()) {
            return false;
        }
        FileLock fileLockTryLock = null;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rwd");
            this.LIZLLL = randomAccessFile;
            fileLockTryLock = randomAccessFile.getChannel().tryLock();
            if (fileLockTryLock != null) {
                this.LIZJ = fileLockTryLock;
            }
            FileLock fileLock = this.LIZJ;
            if (fileLock != null) {
                if (fileLock.isValid()) {
                    z = true;
                }
            }
            return z;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.ali19.mon.ExclusiveFileLock", "isFirstProcess", "java/lang/Throwable", ProfileManager.VERSION);
                if (!(th instanceof IOException) || !th.getMessage().contains("fcntl failed: EAGAIN")) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                if (fileLockTryLock == null) {
                    final RandomAccessFile randomAccessFile2 = this.LIZLLL;
                    ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0HKx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z2;
                            if (randomAccessFile2 == null) {
                                return;
                            }
                            try {
                                C0HZA.LIZIZ("ExclusiveFileLock", "pending lock file ...");
                                FileLock fileLockLock = randomAccessFile2.getChannel().lock();
                                if (fileLockLock != null) {
                                    this.b.LIZJ = fileLockLock;
                                }
                                StringBuilder sb = new StringBuilder("lock file success!");
                                FileLock fileLock2 = this.b.LIZJ;
                                if (fileLock2 != null && fileLock2.isValid() && !this.b.LIZJ.isShared()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                sb.append(z2);
                                C0HZA.LIZIZ("ExclusiveFileLock", sb.toString());
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.ali19.mon.ExclusiveFileLock$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                            }
                        }
                    }));
                }
                return false;
            } finally {
                if (fileLockTryLock == null) {
                    final RandomAccessFile randomAccessFile3 = this.LIZLLL;
                    ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0HKx
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z2;
                            if (randomAccessFile3 == null) {
                                return;
                            }
                            try {
                                C0HZA.LIZIZ("ExclusiveFileLock", "pending lock file ...");
                                FileLock fileLockLock = randomAccessFile3.getChannel().lock();
                                if (fileLockLock != null) {
                                    this.b.LIZJ = fileLockLock;
                                }
                                StringBuilder sb = new StringBuilder("lock file success!");
                                FileLock fileLock2 = this.b.LIZJ;
                                if (fileLock2 != null && fileLock2.isValid() && !this.b.LIZJ.isShared()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                sb.append(z2);
                                C0HZA.LIZIZ("ExclusiveFileLock", sb.toString());
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.s.ali19.mon.ExclusiveFileLock$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                            }
                        }
                    }));
                }
            }
        }
    }
}
