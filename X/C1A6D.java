package X;

import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadFactory;

/* renamed from: X.1A6D, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A6D {
    public static C1A6D LIZLLL;
    public final TransmitScheduledThreadPoolExecutor LIZ;
    public final ConcurrentHashMap<AbstractRunnableC21689019nh, ScheduledFuture> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<AbstractRunnableC21689019nh, Runnable> LIZJ = new ConcurrentHashMap<>();

    public C1A6D() {
        TransmitScheduledThreadPoolExecutor transmitScheduledThreadPoolExecutor = new TransmitScheduledThreadPoolExecutor(1, new ThreadFactory() { // from class: X.0GxA
            public final String a = "ttnet-io";

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(final Runnable runnable) {
                Logger.debug();
                return new TransmitThread(new Runnable() { // from class: X.0Gx5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws SecurityException, IllegalArgumentException {
                        Process.setThreadPriority(10);
                        try {
                            runnable.run();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.uti.ThreadFactory$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }, this.a);
            }
        });
        this.LIZ = transmitScheduledThreadPoolExecutor;
        transmitScheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
    }
}
