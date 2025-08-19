package X;

import android.os.Looper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.Thread;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.0IHQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IHQ implements Thread.UncaughtExceptionHandler {
    public static final List<C0IHW> LIZJ = new LinkedList();
    public boolean LIZ;
    public Thread.UncaughtExceptionHandler LIZIZ;

    public static boolean LIZIZ(Throwable th) {
        if (th == null) {
            return false;
        }
        int i = 0;
        while (!(th instanceof OutOfMemoryError)) {
            try {
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.pla.god.com.ConsumeExceptionHandler", "isOutOfMemoryError", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (i > 20) {
                return false;
            }
            i++;
            th = th.getCause();
            if (th == null) {
                return false;
            }
        }
        return true;
    }

    public static boolean LIZ(Thread thread, Throwable th) {
        try {
            List<C0IHW> list = LIZJ;
            synchronized (list) {
                for (C0IHW c0ihw : list) {
                    try {
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.pla.god.com.ConsumeExceptionHandler", "canConsumeInner", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    if (c0ihw.LIZ(thread, th)) {
                        C0IHT.LIZIZ.LIZ(thread, th, c0ihw, true);
                        return true;
                    }
                    C0IHT.LIZIZ.LIZ(thread, th, c0ihw, false);
                }
                return false;
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.pla.god.com.ConsumeExceptionHandler", "canConsumeInner", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
        try {
            if (!LIZIZ(th) && LIZ(thread, th)) {
                if (thread != null && Looper.myLooper() != null) {
                    while (true) {
                        try {
                            Looper.loop();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.pla.god.com.ConsumeExceptionHandler", "unc3exc", "java/lang/Exception", ProfileManager.VERSION);
                            if (LIZIZ(e) || !LIZ(thread, e)) {
                                uncaughtExceptionHandler = this.LIZIZ;
                                if (uncaughtExceptionHandler == null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                    uncaughtExceptionHandler = this.LIZIZ;
                    if (uncaughtExceptionHandler == null && uncaughtExceptionHandler != this) {
                        uncaughtExceptionHandler.uncaughtException(thread, e);
                        return;
                    }
                    return;
                }
                return;
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = this.LIZIZ;
            if (uncaughtExceptionHandler2 != null && uncaughtExceptionHandler2 != this) {
                uncaughtExceptionHandler2.uncaughtException(thread, th);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.pla.god.com.ConsumeExceptionHandler", "unc3exc", "java/lang/Throwable", ProfileManager.VERSION);
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler3 = this.LIZIZ;
            if (uncaughtExceptionHandler3 != null && uncaughtExceptionHandler3 != this) {
                uncaughtExceptionHandler3.uncaughtException(thread, th2);
            }
        }
    }
}
