package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.videoarch.liveplayer.log.MyLog;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1C78, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C78 {
    public static volatile TransmitThreadPoolExecutor LIZ;
    public static final Deque<C1C79> LIZIZ = new ArrayDeque();
    public static final Deque<C1C79> LIZJ = new ArrayDeque();

    public static void LIZIZ() {
        if (LIZ == null) {
            synchronized (C1C78.class) {
                if (LIZ == null) {
                    LIZ = new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue());
                }
            }
        }
    }

    public static synchronized void LIZ(final Runnable runnable) {
        if (LIZ == null) {
            LIZIZ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addExecuteTask,cur thread num:");
        if (LIZ == null) {
            LIZIZ();
        }
        sb.append(LIZ.getPoolSize());
        MyLog.d("LiveThreadPool", StringBuilderCache.release(sb));
        Runnable runnable2 = new Runnable(runnable) { // from class: X.1C79
            public CallbackRunnable _d_p;
            public final Runnable a;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.run();
                TransmitThreadPoolExecutor transmitThreadPoolExecutor = C1C78.LIZ;
                synchronized (C1C78.class) {
                    Deque<C1C79> deque = C1C78.LIZJ;
                    ((ArrayDeque) deque).remove(this);
                    Deque<C1C79> deque2 = C1C78.LIZIZ;
                    if (((ArrayDeque) deque2).size() > 0) {
                        Iterator it = ((ArrayDeque) deque2).iterator();
                        if (it.hasNext()) {
                            C1C79 c1c79 = (C1C79) it.next();
                            it.remove();
                            ((ArrayDeque) deque).add(c1c79);
                            C1C78.LIZ.execute(c1c79);
                        }
                    }
                }
            }

            {
                this.a = runnable;
            }
        };
        Deque<C1C79> deque = LIZJ;
        if (((ArrayDeque) deque).size() >= 5) {
            ((ArrayDeque) LIZIZ).add(runnable2);
        } else {
            ((ArrayDeque) deque).add(runnable2);
            LIZ.submit(runnable2);
        }
    }
}
