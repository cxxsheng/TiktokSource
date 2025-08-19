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
import java.util.concurrent.FutureTask;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0HV5, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HV5<T> {
    public static final C436700Gxd LJI;
    public C0HV6 LIZ;
    public final Set<C0HV8<T>> LIZIZ;
    public final Set<C0HV8<Throwable>> LIZJ;
    public final TransmitHandler LIZLLL;
    public final FutureTask<C1900180zRF<T>> LJ;
    public volatile C1900180zRF<T> LJFF;

    public C0HV5() {
        throw null;
    }

    static {
        if (C437080GyF.LIZJ == null) {
            synchronized (C437080GyF.class) {
                if (C437080GyF.LIZJ == null) {
                    C437080GyF.LIZJ = new C436700Gxd(TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC437040GyB(C437080GyF.LIZIZ), C437080GyF.LIZ);
                }
            }
        }
        LJI = C437080GyF.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0HV6, java.lang.Thread] */
    public final synchronized void LIZLLL() {
        C0HV6 c0hv6 = this.LIZ;
        if ((c0hv6 == null || !ThreadMethodProxy.isAlive(c0hv6)) && this.LJFF == null) {
            ?? r0 = new TransmitThread() { // from class: X.0HV6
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
                    final C0HV5 c0hv5;
                    C1900180zRF<T> c1900180zRF;
                    while (!isInterrupted() && !this.u) {
                        if (this.v.LJ.isDone()) {
                            try {
                                c0hv5 = this.v;
                                c1900180zRF = (C1900180zRF) c0hv5.LJ.get();
                            } catch (InterruptedException | ExecutionException e) {
                                CatcherTrace.reportThrowable(e, "c.b.lot.LottieTask$2", "com_bytedance_lottie_LottieTask$2_fork_by_async_run", "java/lang/InterruptedException", ProfileManager.VERSION);
                                final C0HV5 c0hv52 = this.v;
                                C1900180zRF<T> c1900180zRF2 = new C1900180zRF<>(e);
                                if (c0hv52.LJFF == null) {
                                    c0hv52.LJFF = c1900180zRF2;
                                    c0hv52.LIZLLL.post(new Runnable() { // from class: X.0HV7
                                        public CallbackRunnable _d_p;

                                        /* JADX WARN: Multi-variable type inference failed */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (c0hv52.LJFF != null && !c0hv52.LJ.isCancelled()) {
                                                C1900180zRF<T> c1900180zRF3 = c0hv52.LJFF;
                                                V v = c1900180zRF3.LIZ;
                                                if (v != 0) {
                                                    C0HV5 c0hv53 = c0hv52;
                                                    synchronized (c0hv53) {
                                                        Iterator it = new ArrayList(c0hv53.LIZIZ).iterator();
                                                        while (it.hasNext()) {
                                                            ((C0HV8) it.next()).onResult(v);
                                                        }
                                                    }
                                                    return;
                                                }
                                                C0HV5 c0hv54 = c0hv52;
                                                Throwable th = c1900180zRF3.LIZIZ;
                                                c0hv54.getClass();
                                                ArrayList arrayList = new ArrayList(c0hv54.LIZJ);
                                                if (!arrayList.isEmpty()) {
                                                    Iterator it2 = arrayList.iterator();
                                                    while (it2.hasNext()) {
                                                        ((C0HV8) it2.next()).onResult(th);
                                                    }
                                                }
                                            }
                                        }
                                    });
                                } else {
                                    throw new IllegalStateException("A task may only be set once.");
                                }
                            }
                            if (c0hv5.LJFF == null) {
                                c0hv5.LJFF = c1900180zRF;
                                c0hv5.LIZLLL.post(new Runnable() { // from class: X.0HV7
                                    public CallbackRunnable _d_p;

                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        if (c0hv5.LJFF != null && !c0hv5.LJ.isCancelled()) {
                                            C1900180zRF<T> c1900180zRF3 = c0hv5.LJFF;
                                            V v = c1900180zRF3.LIZ;
                                            if (v != 0) {
                                                C0HV5 c0hv53 = c0hv5;
                                                synchronized (c0hv53) {
                                                    Iterator it = new ArrayList(c0hv53.LIZIZ).iterator();
                                                    while (it.hasNext()) {
                                                        ((C0HV8) it.next()).onResult(v);
                                                    }
                                                }
                                                return;
                                            }
                                            C0HV5 c0hv54 = c0hv5;
                                            Throwable th = c1900180zRF3.LIZIZ;
                                            c0hv54.getClass();
                                            ArrayList arrayList = new ArrayList(c0hv54.LIZJ);
                                            if (!arrayList.isEmpty()) {
                                                Iterator it2 = arrayList.iterator();
                                                while (it2.hasNext()) {
                                                    ((C0HV8) it2.next()).onResult(th);
                                                }
                                            }
                                        }
                                    }
                                });
                                this.u = true;
                                this.v.LJ();
                            } else {
                                throw new IllegalStateException("A task may only be set once.");
                            }
                        }
                    }
                }

                {
                    super("LottieTaskObserver");
                }
            };
            this.LIZ = r0;
            ThreadMethodProxy.start(r0);
        }
    }

    public final synchronized void LJ() {
        C0HV6 c0hv6 = this.LIZ;
        if (c0hv6 != null && ThreadMethodProxy.isAlive(c0hv6)) {
            if (this.LIZIZ.isEmpty() || this.LJFF != null) {
                interrupt();
                this.LIZ = null;
            }
        }
    }

    public final synchronized void LIZJ(C0HV8 c0hv8) {
        this.LIZJ.remove(c0hv8);
        LJ();
    }

    public final synchronized void LIZ(C0HV8 c0hv8) {
        if (this.LJFF != null && this.LJFF.LIZIZ != null) {
            c0hv8.onResult(this.LJFF.LIZIZ);
        }
        this.LIZJ.add(c0hv8);
        LIZLLL();
    }

    public final synchronized void LIZIZ(C0HV8 c0hv8) {
        if (this.LJFF != null && this.LJFF.LIZ != null) {
            c0hv8.onResult(this.LJFF.LIZ);
        }
        this.LIZIZ.add(c0hv8);
        LIZLLL();
    }

    public C0HV5(Callable<C1900180zRF<T>> callable) {
        this.LIZIZ = new LinkedHashSet(1);
        this.LIZJ = new LinkedHashSet(1);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LottieTask_<init>_handler");
        this.LIZLLL = transmitHandler;
        this.LJFF = null;
        FutureTask<C1900180zRF<T>> futureTask = new FutureTask<>(callable);
        this.LJ = futureTask;
        LJI.execute(futureTask);
        LIZLLL();
    }
}
