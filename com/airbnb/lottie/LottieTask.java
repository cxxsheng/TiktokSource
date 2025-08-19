package com.airbnb.lottie;

import X.C2368311HgY;
import X.C2368421Hgj;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieResult;
import com.airbnb.lottie.LottieTask;
import com.bytedance.qmi.handler.base.QmiHandler;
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
import java.util.concurrent.FutureTask;

/* loaded from: classes32.dex */
public class LottieTask<T> {
    public static Executor EXECUTOR = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();
    public final Set<LottieListener<Throwable>> failureListeners;
    public final Handler handler;
    public volatile LottieResult<T> result;
    public final Set<LottieListener<T>> successListeners;
    public FutureTask<LottieResult<T>> task;
    public Thread taskObserver;

    public synchronized void notifyFailureListeners(Throwable th) {
        com_airbnb_lottie_LottieTask_com_ss_android_ugc_aweme_lancet_LottieTaskLancet_notifyFailureListeners(this, th);
    }

    public synchronized void notifySuccessListeners(Object obj) {
        com_airbnb_lottie_LottieTask_com_ss_android_ugc_aweme_lancet_LottieTaskLancet_notifySuccessListeners(this, obj);
    }

    private void notifyListeners() {
        this.handler.post(new Runnable() { // from class: X.0zYL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FutureTask<LottieResult<T>> futureTask;
                if (this.a.result != null) {
                    if (!C2368421Hgj.LIZJ.LIZ && (futureTask = this.a.task) != 0 && futureTask.isCancelled()) {
                        return;
                    }
                    LottieResult<T> lottieResult = this.a.result;
                    if (lottieResult.getValue() != null) {
                        this.a.notifySuccessListeners(lottieResult.getValue());
                    } else {
                        this.a.notifyFailureListeners(lottieResult.getException());
                    }
                }
            }
        });
    }

    private boolean taskObserverAlive() {
        Thread thread = this.taskObserver;
        if (thread != null && ThreadMethodProxy.isAlive(thread)) {
            return true;
        }
        return false;
    }

    private synchronized void startTaskObserverIfNeeded() {
        if (!taskObserverAlive() && this.result == null) {
            TransmitThread transmitThread = new TransmitThread() { // from class: X.0zYK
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
                    while (!isInterrupted() && !this.u) {
                        if (this.v.task.isDone()) {
                            try {
                                LottieTask lottieTask = this.v;
                                lottieTask.setResult((LottieResult) lottieTask.task.get());
                            } catch (InterruptedException | ExecutionException e) {
                                this.v.setResult(new LottieResult(e));
                            }
                            this.u = true;
                            this.v.stopTaskObserverIfNeeded();
                        }
                    }
                }

                {
                    super("LottieTaskObserver");
                }
            };
            this.taskObserver = transmitThread;
            ThreadMethodProxy.start(transmitThread);
            L.debug("Starting TaskObserver thread");
        }
    }

    public synchronized void stopTaskObserverIfNeeded() {
        if (!taskObserverAlive()) {
            return;
        }
        if (this.successListeners.isEmpty() || this.result != null) {
            this.taskObserver.interrupt();
            this.taskObserver = null;
            L.debug("Stopping TaskObserver thread");
        }
    }

    public LottieTask(Callable<LottieResult<T>> callable) {
        this(callable, false);
    }

    public synchronized LottieTask<T> removeFailureListener(LottieListener<Throwable> lottieListener) {
        this.failureListeners.remove(lottieListener);
        if (!C2368421Hgj.LIZJ.LIZ && this.task != null) {
            stopTaskObserverIfNeeded();
        }
        return this;
    }

    public synchronized LottieTask<T> removeListener(LottieListener<T> lottieListener) {
        this.successListeners.remove(lottieListener);
        if (!C2368421Hgj.LIZJ.LIZ && this.task != null) {
            stopTaskObserverIfNeeded();
        }
        return this;
    }

    public void setResult(LottieResult<T> lottieResult) {
        if (this.result == null) {
            this.result = lottieResult;
            notifyListeners();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized LottieTask<T> addFailureListener(LottieListener<Throwable> lottieListener) {
        if (this.result != null && this.result.getException() != null) {
            lottieListener.onResult(this.result.getException());
        }
        this.failureListeners.add(lottieListener);
        if (!C2368421Hgj.LIZJ.LIZ && this.task != null) {
            startTaskObserverIfNeeded();
        }
        return this;
    }

    public synchronized LottieTask<T> addListener(LottieListener<T> lottieListener) {
        if (this.result != null && this.result.getValue() != null) {
            lottieListener.onResult(this.result.getValue());
        }
        this.successListeners.add(lottieListener);
        if (!C2368421Hgj.LIZJ.LIZ && this.task != null) {
            startTaskObserverIfNeeded();
        }
        return this;
    }

    public synchronized void com_airbnb_lottie_LottieTask__notifyFailureListeners$___twin___(Throwable th) {
        ArrayList arrayList = new ArrayList(this.failureListeners);
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((LottieListener) it.next()).onResult(th);
        }
    }

    public synchronized void com_airbnb_lottie_LottieTask__notifySuccessListeners$___twin___(T t2) {
        Iterator it = new ArrayList(this.successListeners).iterator();
        while (it.hasNext()) {
            ((LottieListener) it.next()).onResult(t2);
        }
    }

    public static void com_airbnb_lottie_LottieTask_com_ss_android_ugc_aweme_lancet_LottieTaskLancet_notifyFailureListeners(LottieTask lottieTask, Throwable th) {
        try {
            lottieTask.com_airbnb_lottie_LottieTask__notifyFailureListeners$___twin___(th);
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
        }
    }

    public static void com_airbnb_lottie_LottieTask_com_ss_android_ugc_aweme_lancet_LottieTaskLancet_notifySuccessListeners(LottieTask lottieTask, Object obj) {
        synchronized (lottieTask) {
            lottieTask.com_airbnb_lottie_LottieTask__notifySuccessListeners$___twin___(obj);
        }
    }

    public LottieTask(final Callable<LottieResult<T>> callable, boolean z) {
        boolean z2;
        this.successListeners = new LinkedHashSet(1);
        this.failureListeners = new LinkedHashSet(1);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LottieTask_<init>_handler");
        this.handler = transmitHandler;
        this.result = null;
        if (z) {
            try {
                setResult(callable.call());
                return;
            } catch (Throwable th) {
                setResult(new LottieResult<>(th));
                return;
            }
        }
        C2368311HgY c2368311HgY = C2368421Hgj.LIZJ;
        if (c2368311HgY.LIZ) {
            if (c2368311HgY.LJIIIZ) {
                try {
                    EXECUTOR.execute(new FutureTask<LottieResult<T>>(callable) { // from class: X.0zYJ
                        public CallbackRunnable _d_p;

                        @Override // java.util.concurrent.FutureTask
                        public final void done() {
                            if (isCancelled()) {
                                return;
                            }
                            try {
                                this.a.setResult(get());
                            } catch (InterruptedException | ExecutionException e) {
                                this.a.setResult(new LottieResult<>(e));
                            }
                        }
                    });
                } finally {
                    if (z2) {
                    }
                }
            } else {
                EXECUTOR.execute(new FutureTask<LottieResult<T>>(callable) { // from class: X.0zYJ
                    public CallbackRunnable _d_p;

                    @Override // java.util.concurrent.FutureTask
                    public final void done() {
                        if (isCancelled()) {
                            return;
                        }
                        try {
                            this.a.setResult(get());
                        } catch (InterruptedException | ExecutionException e) {
                            this.a.setResult(new LottieResult<>(e));
                        }
                    }
                });
            }
        } else {
            FutureTask<LottieResult<T>> futureTask = new FutureTask<>(callable);
            this.task = futureTask;
            EXECUTOR.execute(futureTask);
            startTaskObserverIfNeeded();
        }
    }
}
