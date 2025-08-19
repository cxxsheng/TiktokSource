package X;

import com.GlobalProxyLancet;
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

/* renamed from: X.0zYN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904600zYN<T> {
    public final Executor LIZ;
    public C1904590zYM LIZIZ;
    public final Set<InterfaceC1904630zYQ<T>> LIZJ;
    public final Set<InterfaceC1904630zYQ<Throwable>> LIZLLL;
    public final TransmitHandler LJ;
    public final FutureTask<C1904620zYP<T>> LJFF;
    public volatile C1904620zYP<T> LJI;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0zYM, java.lang.Thread] */
    public final synchronized void LIZJ() {
        C1904590zYM c1904590zYM = this.LIZIZ;
        if ((c1904590zYM == null || !ThreadMethodProxy.isAlive(c1904590zYM)) && this.LJI == null) {
            ?? r0 = new TransmitThread() { // from class: X.0zYM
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
                    final C1904600zYN c1904600zYN;
                    C1904620zYP<T> c1904620zYP;
                    while (!isInterrupted() && !this.u) {
                        if (this.v.LJFF.isDone()) {
                            try {
                                c1904600zYN = this.v;
                                c1904620zYP = (C1904620zYP) c1904600zYN.LJFF.get();
                            } catch (InterruptedException | ExecutionException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.xe.alp1.xutil.TaskManager$2", "com_bytedance_ies_xelement_alphavideo_xutil_TaskManager$2_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                                final C1904600zYN c1904600zYN2 = this.v;
                                C1904620zYP<T> c1904620zYP2 = new C1904620zYP<>(e);
                                if (c1904600zYN2.LJI == null) {
                                    c1904600zYN2.LJI = c1904620zYP2;
                                    c1904600zYN2.LJ.post(new Runnable() { // from class: X.0zYO
                                        public CallbackRunnable _d_p;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (c1904600zYN2.LJI != null && !c1904600zYN2.LJFF.isCancelled()) {
                                                C1904620zYP<T> c1904620zYP3 = c1904600zYN2.LJI;
                                                V v = c1904620zYP3.LIZ;
                                                if (v != 0) {
                                                    C1904600zYN c1904600zYN3 = c1904600zYN2;
                                                    c1904600zYN3.getClass();
                                                    Iterator it = new ArrayList(c1904600zYN3.LIZJ).iterator();
                                                    while (it.hasNext()) {
                                                        ((InterfaceC1904630zYQ) it.next()).onResult(v);
                                                    }
                                                    return;
                                                }
                                                C1904600zYN c1904600zYN4 = c1904600zYN2;
                                                Throwable th = c1904620zYP3.LIZIZ;
                                                c1904600zYN4.getClass();
                                                ArrayList arrayList = new ArrayList(c1904600zYN4.LIZLLL);
                                                if (!arrayList.isEmpty()) {
                                                    Iterator it2 = arrayList.iterator();
                                                    while (it2.hasNext()) {
                                                        ((InterfaceC1904630zYQ) it2.next()).onResult(th);
                                                    }
                                                }
                                            }
                                        }
                                    });
                                } else {
                                    throw new IllegalStateException("A task may only be set once.");
                                }
                            }
                            if (c1904600zYN.LJI == null) {
                                c1904600zYN.LJI = c1904620zYP;
                                c1904600zYN.LJ.post(new Runnable() { // from class: X.0zYO
                                    public CallbackRunnable _d_p;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (c1904600zYN.LJI != null && !c1904600zYN.LJFF.isCancelled()) {
                                            C1904620zYP<T> c1904620zYP3 = c1904600zYN.LJI;
                                            V v = c1904620zYP3.LIZ;
                                            if (v != 0) {
                                                C1904600zYN c1904600zYN3 = c1904600zYN;
                                                c1904600zYN3.getClass();
                                                Iterator it = new ArrayList(c1904600zYN3.LIZJ).iterator();
                                                while (it.hasNext()) {
                                                    ((InterfaceC1904630zYQ) it.next()).onResult(v);
                                                }
                                                return;
                                            }
                                            C1904600zYN c1904600zYN4 = c1904600zYN;
                                            Throwable th = c1904620zYP3.LIZIZ;
                                            c1904600zYN4.getClass();
                                            ArrayList arrayList = new ArrayList(c1904600zYN4.LIZLLL);
                                            if (!arrayList.isEmpty()) {
                                                Iterator it2 = arrayList.iterator();
                                                while (it2.hasNext()) {
                                                    ((InterfaceC1904630zYQ) it2.next()).onResult(th);
                                                }
                                            }
                                        }
                                    }
                                });
                                this.u = true;
                                C1904600zYN c1904600zYN3 = this.v;
                                synchronized (c1904600zYN3) {
                                    C1904590zYM c1904590zYM2 = c1904600zYN3.LIZIZ;
                                    if (c1904590zYM2 != null && ThreadMethodProxy.isAlive(c1904590zYM2)) {
                                        if (c1904600zYN3.LIZJ.isEmpty() || c1904600zYN3.LJI != null) {
                                            c1904600zYN3.LIZIZ.interrupt();
                                            c1904600zYN3.LIZIZ = null;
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

    public final synchronized void LIZ(InterfaceC1904630zYQ interfaceC1904630zYQ) {
        if (this.LJI != null && this.LJI.LIZIZ != null) {
            interfaceC1904630zYQ.onResult(this.LJI.LIZIZ);
        }
        this.LIZLLL.add(interfaceC1904630zYQ);
        LIZJ();
    }

    public final synchronized void LIZIZ(InterfaceC1904630zYQ interfaceC1904630zYQ) {
        if (this.LJI != null && this.LJI.LIZ != null) {
            interfaceC1904630zYQ.onResult(this.LJI.LIZ);
        }
        this.LIZJ.add(interfaceC1904630zYQ);
        LIZJ();
    }

    public C1904600zYN(Callable<C1904620zYP<T>> callable) {
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
        this.LIZ = executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool;
        this.LIZJ = new LinkedHashSet(1);
        this.LIZLLL = new LinkedHashSet(1);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TaskManager_<init>_handler");
        this.LJ = transmitHandler;
        this.LJI = null;
        FutureTask<C1904620zYP<T>> futureTask = new FutureTask<>(callable);
        this.LJFF = futureTask;
        executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool.execute(futureTask);
        LIZJ();
    }
}
