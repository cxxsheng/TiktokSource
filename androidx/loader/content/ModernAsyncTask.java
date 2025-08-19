package androidx.loader.content;

import X.C1EAG;
import X.C1EAH;
import X.C1EAI;
import X.C1EAJ;
import X.C1EAK;
import android.os.Binder;
import android.os.Message;
import android.os.Process;
import androidx.loader.content.ModernAsyncTask;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes46.dex */
public abstract class ModernAsyncTask<Params, Progress, Result> {
    public static final TransmitThreadPoolExecutor f;
    public static C1EAG g;
    public static volatile TransmitThreadPoolExecutor h;
    public final C1EAI a;
    public final C1EAH b;
    public volatile Status c = Status.PENDING;
    public final AtomicBoolean d = new AtomicBoolean();
    public final AtomicBoolean e = new AtomicBoolean();

    public enum Status {
        PENDING,
        RUNNING,
        FINISHED
    }

    public abstract Result LIZ(Params... paramsArr);

    public void LIZIZ(Result result) {
    }

    public void LIZJ(Result result) {
    }

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: X.0Gv9
            public final AtomicInteger a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ModernAsyncTask #");
                sb.append(this.a.getAndIncrement());
                return new TransmitThread(runnable, StringBuilderCache.release(sb));
            }
        };
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue(10), threadFactory);
        f = transmitThreadPoolExecutor;
        h = transmitThreadPoolExecutor;
    }

    public ModernAsyncTask() {
        final C1EAJ<Params, Result> c1eaj = new C1EAJ<Params, Result>() { // from class: X.1EAI
            @Override // java.util.concurrent.Callable
            public final Result call() {
                this.b.e.set(true);
                Result result = null;
                try {
                    Process.setThreadPriority(10);
                    result = (Result) this.b.LIZ(this.a);
                    Binder.flushPendingCommands();
                    return result;
                } finally {
                }
            }
        };
        this.a = c1eaj;
        this.b = new FutureTask<Result>(c1eaj) { // from class: X.1EAH
            public CallbackRunnable _d_p;

            @Override // java.util.concurrent.FutureTask
            public final void done() {
                try {
                    Result result = get();
                    ModernAsyncTask modernAsyncTask = this.a;
                    if (!modernAsyncTask.e.get()) {
                        modernAsyncTask.LIZLLL(result);
                    }
                } catch (InterruptedException unused) {
                } catch (CancellationException unused2) {
                    ModernAsyncTask modernAsyncTask2 = this.a;
                    if (!modernAsyncTask2.e.get()) {
                        modernAsyncTask2.LIZLLL(null);
                    }
                } catch (ExecutionException e) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", e.getCause());
                } catch (Throwable th) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", th);
                }
            }
        };
    }

    public final void LIZLLL(Object obj) {
        C1EAG c1eag;
        synchronized (ModernAsyncTask.class) {
            if (g == null) {
                TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.1EAG
                    {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                    }

                    @Override // android.os.Handler
                    public final void handleMessage(Message message) {
                        try {
                            StackCarrier.replay(message);
                            C1EAK c1eak = (C1EAK) message.obj;
                            int i = message.what;
                            if (i != 1) {
                                if (i == 2) {
                                    c1eak.LIZ.getClass();
                                }
                            } else {
                                ModernAsyncTask modernAsyncTask = c1eak.LIZ;
                                Object obj2 = c1eak.LIZIZ[0];
                                if (modernAsyncTask.d.get()) {
                                    modernAsyncTask.LIZIZ(obj2);
                                } else {
                                    modernAsyncTask.LIZJ(obj2);
                                }
                                modernAsyncTask.c = ModernAsyncTask.Status.FINISHED;
                            }
                        } finally {
                            StackCarrier.restore();
                        }
                    }
                };
                QmiHandler.setName2(transmitHandler, "ModernAsyncTask_getHandler_sHandler");
                g = (C1EAG) transmitHandler;
            }
            c1eag = g;
        }
        c1eag.obtainMessage(1, new C1EAK(this, obj)).sendToTarget();
    }
}
