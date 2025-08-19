package com.bytedance.android.live.core.utils.rxutils;

import X.C1636400sZn;
import X.C1637570sbg;
import X.C21080117Um;
import X.C21233417wP;
import Y.AConsumerS173S0000000_2;
import Y.AConsumerS184S0000000_22;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.rxlifecycle.LifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.concurrent.TimeUnit;

/* loaded from: classes27.dex */
public class RxUtil {
    public static final C1637570sbg LIZ;
    public static final AConsumerS173S0000000_2 LIZIZ;
    public static final AConsumerS184S0000000_22 LIZJ;
    public static final Object LIZLLL;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0sbg] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RxUtil_<clinit>");
        LIZ = new Scheduler(transmitHandler) { // from class: X.0sbg
            public final Handler a;
            public final boolean b = false;

            @Override // io.reactivex.Scheduler
            public final AbstractC1633840sVf createWorker() {
                final Handler handler = this.a;
                final boolean z = this.b;
                return new AbstractC1633840sVf(handler, z) { // from class: X.0sbh
                    public final Handler a;
                    public final boolean b;
                    public volatile boolean c;

                    @Override // io.reactivex.disposables.Disposable
                    public final boolean isDisposed() {
                        return this.c;
                    }

                    @Override // io.reactivex.disposables.Disposable
                    public final void dispose() {
                        this.c = true;
                        QmiHandler.removeCallbacksAndMessages2(this.a, this);
                    }

                    {
                        this.a = handler;
                        this.b = z;
                    }

                    @Override // X.AbstractC1633840sVf
                    public final Disposable LIZJ(Runnable runnable, long j, TimeUnit timeUnit) {
                        if (runnable != null) {
                            if (timeUnit != null) {
                                if (this.c) {
                                    return EmptyDisposable.INSTANCE;
                                }
                                ObjectHelper.requireNonNull(runnable, "run is null");
                                Handler handler2 = this.a;
                                RunnableC1281510jLO runnableC1281510jLO = new RunnableC1281510jLO(handler2, runnable);
                                Message messageObtain = Message.obtain(handler2, runnableC1281510jLO);
                                messageObtain.obj = this;
                                if (this.b) {
                                    messageObtain.setAsynchronous(true);
                                }
                                if (j <= 0) {
                                    this.a.sendMessageAtTime(messageObtain, 5L);
                                } else {
                                    this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
                                }
                                if (this.c) {
                                    QmiHandler.removeCallbacks2(this.a, runnableC1281510jLO);
                                    return EmptyDisposable.INSTANCE;
                                }
                                return runnableC1281510jLO;
                            }
                            throw new NullPointerException("unit == null");
                        }
                        throw new NullPointerException("run == null");
                    }
                };
            }

            {
                this.a = transmitHandler;
            }

            @Override // io.reactivex.Scheduler
            public final Disposable scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
                if (runnable != null) {
                    if (timeUnit != null) {
                        ObjectHelper.requireNonNull(runnable, "run is null");
                        Handler handler = this.a;
                        RunnableC1281510jLO runnableC1281510jLO = new RunnableC1281510jLO(handler, runnable);
                        handler.postDelayed(runnableC1281510jLO, timeUnit.toMillis(j));
                        return runnableC1281510jLO;
                    }
                    throw new NullPointerException("unit == null");
                }
                throw new NullPointerException("run == null");
            }
        };
        LIZIZ = new AConsumerS173S0000000_2(1);
        LIZJ = new AConsumerS184S0000000_22(6);
        LIZLLL = new Object();
    }

    public static C21080117Um LIZLLL(int i) {
        return rxRetryHelper(i, 500L);
    }

    public static C1636400sZn LIZJ(Fragment fragment) {
        LifecycleEvent lifecycleEvent = LifecycleEvent.DESTROY;
        C21233417wP<LifecycleEvent> c21233417wPLIZ = C21233417wP.LIZ(fragment.getChildFragmentManager());
        if (lifecycleEvent != null) {
            return new C1636400sZn(c21233417wPLIZ.LIZ, lifecycleEvent);
        }
        throw new NullPointerException("event == null");
    }

    public static C21080117Um rxRetryHelper(int i, long j) {
        return new C21080117Um(i, j);
    }

    public static <T, R> R LIZIZ(Function<T, R> function, T t2) {
        try {
            return function.apply(t2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.rx.RxUtil", "app1", "java/lang/Throwable", ProfileManager.VERSION);
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    public static <T, U, R> R LIZ(BiFunction<T, U, R> biFunction, T t2, U u) {
        try {
            return biFunction.apply(t2, u);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.rx.RxUtil", "app1", "java/lang/Throwable", ProfileManager.VERSION);
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }
}
