package X;

import Y.ACallableS424S0100000_37;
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
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;

/* renamed from: X.0zYD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904500zYD<T> {
    public final Executor LIZ;
    public C1904520zYF LIZIZ;
    public final Set<LottieListener<T>> LIZJ;
    public final Set<LottieListener<Throwable>> LIZLLL;
    public final TransmitHandler LJ;
    public final FutureTask<LottieResult<T>> LJFF;
    public volatile LottieResult<T> LJI;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0zYF, java.lang.Thread] */
    public final synchronized void LIZJ() {
        C1904520zYF c1904520zYF = this.LIZIZ;
        if ((c1904520zYF == null || !ThreadMethodProxy.isAlive(c1904520zYF)) && this.LJI == null) {
            ?? r0 = new TransmitThread() { // from class: X.0zYF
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
                    final C1904500zYD c1904500zYD;
                    LottieResult<T> lottieResult;
                    while (!isInterrupted() && !this.u) {
                        if (this.v.LJFF.isDone()) {
                            try {
                                c1904500zYD = this.v;
                                lottieResult = (LottieResult) c1904500zYD.LJFF.get();
                            } catch (InterruptedException | ExecutionException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.xe.lot.xutil.TaskManager$2", "com_bytedance_ies_xelement_lottie_xutil_TaskManager$2_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                                final C1904500zYD c1904500zYD2 = this.v;
                                LottieResult<T> lottieResult2 = new LottieResult<>(e);
                                if (c1904500zYD2.LJI == null) {
                                    c1904500zYD2.LJI = lottieResult2;
                                    c1904500zYD2.LJ.post(new Runnable() { // from class: X.0zYE
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (c1904500zYD2.LJI != null && !c1904500zYD2.LJFF.isCancelled()) {
                                                LottieResult<T> lottieResult3 = c1904500zYD2.LJI;
                                                if (lottieResult3.getValue() != null) {
                                                    C1904500zYD c1904500zYD3 = c1904500zYD2;
                                                    Object value = lottieResult3.getValue();
                                                    c1904500zYD3.getClass();
                                                    Iterator it = new ArrayList(c1904500zYD3.LIZJ).iterator();
                                                    while (it.hasNext()) {
                                                        ((LottieListener) it.next()).onResult(value);
                                                    }
                                                    return;
                                                }
                                                C1904500zYD c1904500zYD4 = c1904500zYD2;
                                                Throwable exception = lottieResult3.getException();
                                                c1904500zYD4.getClass();
                                                ArrayList arrayList = new ArrayList(c1904500zYD4.LIZLLL);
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
                            if (c1904500zYD.LJI == null) {
                                c1904500zYD.LJI = lottieResult;
                                c1904500zYD.LJ.post(new Runnable() { // from class: X.0zYE
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (c1904500zYD.LJI != null && !c1904500zYD.LJFF.isCancelled()) {
                                            LottieResult<T> lottieResult3 = c1904500zYD.LJI;
                                            if (lottieResult3.getValue() != null) {
                                                C1904500zYD c1904500zYD3 = c1904500zYD;
                                                Object value = lottieResult3.getValue();
                                                c1904500zYD3.getClass();
                                                Iterator it = new ArrayList(c1904500zYD3.LIZJ).iterator();
                                                while (it.hasNext()) {
                                                    ((LottieListener) it.next()).onResult(value);
                                                }
                                                return;
                                            }
                                            C1904500zYD c1904500zYD4 = c1904500zYD;
                                            Throwable exception = lottieResult3.getException();
                                            c1904500zYD4.getClass();
                                            ArrayList arrayList = new ArrayList(c1904500zYD4.LIZLLL);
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
                                C1904500zYD c1904500zYD3 = this.v;
                                synchronized (c1904500zYD3) {
                                    C1904520zYF c1904520zYF2 = c1904500zYD3.LIZIZ;
                                    if (c1904520zYF2 != null && ThreadMethodProxy.isAlive(c1904520zYF2)) {
                                        if (c1904500zYD3.LIZJ.isEmpty() || c1904500zYD3.LJI != null) {
                                            c1904500zYD3.LIZIZ.interrupt();
                                            c1904500zYD3.LIZIZ = null;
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

    public C1904500zYD(ACallableS424S0100000_37 aCallableS424S0100000_37) {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        this.LIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
        this.LIZJ = new LinkedHashSet(1);
        this.LIZLLL = new LinkedHashSet(1);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TaskManager_<init>_handler");
        this.LJ = transmitHandler;
        this.LJI = null;
        FutureTask<LottieResult<T>> futureTask = new FutureTask<>(aCallableS424S0100000_37);
        this.LJFF = futureTask;
        executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool.execute(futureTask);
        LIZJ();
    }

    public final synchronized void LIZ(LottieListener lottieListener) {
        if (this.LJI != null && this.LJI.getException() != null) {
            lottieListener.onResult(this.LJI.getException());
        }
        this.LIZLLL.add(lottieListener);
        LIZJ();
    }

    public final synchronized void LIZIZ(LottieListener lottieListener) {
        if (this.LJI != null && this.LJI.getValue() != null) {
            lottieListener.onResult(this.LJI.getValue());
        }
        this.LIZJ.add(lottieListener);
        LIZJ();
    }
}
