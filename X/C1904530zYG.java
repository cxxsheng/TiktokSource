package X;

import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;

/* renamed from: X.0zYG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904530zYG<T> {
    public final Executor LIZ;
    public C1904540zYH LIZIZ;
    public final Set<LottieListener<T>> LIZJ;
    public final Set<LottieListener<Throwable>> LIZLLL;
    public final TransmitHandler LJ;
    public final FutureTask<LottieResult<T>> LJFF;
    public volatile LottieResult<T> LJI;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0zYH, java.lang.Thread] */
    public C1904530zYG(Callable<LottieResult<T>> callable) {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        this.LIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
        this.LIZJ = new LinkedHashSet(1);
        this.LIZLLL = new LinkedHashSet(1);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TaskManager_<init>_handler");
        this.LJ = transmitHandler;
        this.LJI = null;
        FutureTask<LottieResult<T>> futureTask = new FutureTask<>(callable);
        this.LJFF = futureTask;
        executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool.execute(futureTask);
        synchronized (this) {
            C1904540zYH c1904540zYH = this.LIZIZ;
            if ((c1904540zYH == null || !ThreadMethodProxy.isAlive(c1904540zYH)) && this.LJI == null) {
                ?? r0 = new TransmitThread() { // from class: X.0zYH
                    public CallbackRunnable _d_p;
                    public boolean u;

                    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay((IContextGetter) this);
                            LIZLLL();
                        } finally {
                            StackCarrier.restore((IContextGetter) this);
                        }
                    }

                    public final void LIZLLL() {
                        final C1904530zYG c1904530zYG;
                        LottieResult<T> lottieResult;
                        while (!isInterrupted() && !this.u) {
                            if (this.v.LJFF.isDone()) {
                                try {
                                    c1904530zYG = this.v;
                                    lottieResult = (LottieResult) c1904530zYG.LJFF.get();
                                } catch (InterruptedException | ExecutionException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.ie.xe.byt7.xutil.TaskManager$2", "com_bytedance_ies_xelement_bytedlottie_xutil_TaskManager$2_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                                    final C1904530zYG c1904530zYG2 = this.v;
                                    LottieResult<T> lottieResult2 = new LottieResult<>(e);
                                    if (c1904530zYG2.LJI == null) {
                                        c1904530zYG2.LJI = lottieResult2;
                                        c1904530zYG2.LJ.post(new Runnable() { // from class: X.0zYI
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                if (c1904530zYG2.LJI != null && !c1904530zYG2.LJFF.isCancelled()) {
                                                    LottieResult<T> lottieResult3 = c1904530zYG2.LJI;
                                                    if (lottieResult3.getValue() != null) {
                                                        C1904530zYG c1904530zYG3 = c1904530zYG2;
                                                        Object value = lottieResult3.getValue();
                                                        c1904530zYG3.getClass();
                                                        Iterator it = new ArrayList(c1904530zYG3.LIZJ).iterator();
                                                        while (it.hasNext()) {
                                                            ((LottieListener) it.next()).onResult(value);
                                                        }
                                                        return;
                                                    }
                                                    C1904530zYG c1904530zYG4 = c1904530zYG2;
                                                    Throwable exception = lottieResult3.getException();
                                                    c1904530zYG4.getClass();
                                                    ArrayList arrayList = new ArrayList(c1904530zYG4.LIZLLL);
                                                    if (!arrayList.isEmpty()) {
                                                        Iterator it2 = arrayList.iterator();
                                                        while (it2.hasNext()) {
                                                            ((LottieListener) it2.next()).onResult(exception);
                                                        }
                                                    }
                                                }
                                            }
                                        });
                                    } else {
                                        throw new IllegalStateException("A task may only be set once.");
                                    }
                                }
                                if (c1904530zYG.LJI == null) {
                                    c1904530zYG.LJI = lottieResult;
                                    c1904530zYG.LJ.post(new Runnable() { // from class: X.0zYI
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (c1904530zYG.LJI != null && !c1904530zYG.LJFF.isCancelled()) {
                                                LottieResult<T> lottieResult3 = c1904530zYG.LJI;
                                                if (lottieResult3.getValue() != null) {
                                                    C1904530zYG c1904530zYG3 = c1904530zYG;
                                                    Object value = lottieResult3.getValue();
                                                    c1904530zYG3.getClass();
                                                    Iterator it = new ArrayList(c1904530zYG3.LIZJ).iterator();
                                                    while (it.hasNext()) {
                                                        ((LottieListener) it.next()).onResult(value);
                                                    }
                                                    return;
                                                }
                                                C1904530zYG c1904530zYG4 = c1904530zYG;
                                                Throwable exception = lottieResult3.getException();
                                                c1904530zYG4.getClass();
                                                ArrayList arrayList = new ArrayList(c1904530zYG4.LIZLLL);
                                                if (!arrayList.isEmpty()) {
                                                    Iterator it2 = arrayList.iterator();
                                                    while (it2.hasNext()) {
                                                        ((LottieListener) it2.next()).onResult(exception);
                                                    }
                                                }
                                            }
                                        }
                                    });
                                    this.u = true;
                                    C1904530zYG c1904530zYG3 = this.v;
                                    synchronized (c1904530zYG3) {
                                        C1904540zYH c1904540zYH2 = c1904530zYG3.LIZIZ;
                                        if (c1904540zYH2 != null && ThreadMethodProxy.isAlive(c1904540zYH2)) {
                                            if (c1904530zYG3.LIZJ.isEmpty() || c1904530zYG3.LJI != null) {
                                                c1904530zYG3.LIZIZ.interrupt();
                                                c1904530zYG3.LIZIZ = null;
                                            }
                                        }
                                    }
                                } else {
                                    throw new IllegalStateException("A task may only be set once.");
                                }
                            }
                        }
                    }

                    {
                        super("LynxLottieTaskObserver");
                    }
                };
                this.LIZIZ = r0;
                ThreadMethodProxy.start(r0);
            }
        }
    }
}
