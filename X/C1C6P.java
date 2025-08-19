package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.websocket.mgr.SocketManager;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1C6P, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1C6P {
    public static final ThreadFactoryC435130Gv6 LJ = new ThreadFactory() { // from class: X.0Gv6
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("WebSocket-Sender-");
            sb.append(this.a.getAndIncrement());
            TransmitThread transmitThread = new TransmitThread(runnable, StringBuilderCache.release(sb));
            transmitThread.setDaemon(true);
            return transmitThread;
        }
    };
    public final int LIZ;
    public final SocketManager LIZIZ;
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final TransmitThreadPoolExecutor LIZJ = new TransmitThreadPoolExecutor(1, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), LJ);

    public final void LIZ() {
        if (this.LIZLLL.compareAndSet(false, true)) {
            this.LIZJ.shutdown();
            try {
                if (!this.LIZJ.awaitTermination(500L, TimeUnit.MILLISECONDS)) {
                    this.LIZJ.shutdownNow();
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.ne.im.NetRequestServiceImpl$SocketSender", "shu", "java/lang/InterruptedException", ProfileManager.VERSION);
                this.LIZJ.shutdownNow();
                ThreadMethodProxy.currentThread().interrupt();
            }
        }
    }

    public C1C6P(int i, SocketManager socketManager) {
        this.LIZ = i;
        this.LIZIZ = socketManager;
    }
}
