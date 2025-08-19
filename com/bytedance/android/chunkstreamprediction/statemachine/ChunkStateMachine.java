package com.bytedance.android.chunkstreamprediction.statemachine;

import X.C1IR8;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver;
import com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes49.dex */
public abstract class ChunkStateMachine<T extends C1IR8> implements ChunkDataObserver<T> {
    public static final PthreadHandlerThreadV2 LIZLLL;
    public int LIZ;
    public final TransmitHandler LIZIZ;
    public final TransmitHandler LIZJ;
    public boolean isDeprecated;

    public void LIZLLL(T t2) {
    }

    public abstract void LJ(T t2);

    public abstract void LJFF(T t2);

    public void LJI(T t2) {
    }

    public void LJII(boolean z) {
    }

    public void LJIIIIZZ(Throwable th) {
    }

    public abstract void LJIIIZ(T t2);

    public abstract void LJIIJ(T t2);

    public abstract void LJIIL(T t2);

    public abstract void LJIILIIL(T t2);

    public abstract void LJIILJJIL(T t2);

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ChunkStateMachineHT", -2);
        LIZLLL = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
    }

    public final synchronized void LIZJ() {
        this.isDeprecated = true;
        QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final synchronized void onComplete() {
        if (this.isDeprecated) {
            return;
        }
        this.LIZJ.post(new Runnable() { // from class: X.1IR6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ChunkStateMachine chunkStateMachine = this.a;
                int i = chunkStateMachine.LIZ;
                boolean z = true;
                if (i != 2 && i != 1) {
                    z = false;
                }
                chunkStateMachine.LJII(z);
            }
        });
    }

    public ChunkStateMachine() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ChunkStateMachine_<init>_mainHandler");
        this.LIZIZ = transmitHandler;
        TransmitHandler transmitHandler2 = new TransmitHandler(LIZLLL.getLooper());
        QmiHandler.setName2(transmitHandler2, "ChunkStateMachine_<init>_dataHandler");
        this.LIZJ = transmitHandler2;
    }

    public final synchronized void LIZ(Runnable runnable) {
        if (this.isDeprecated) {
            return;
        }
        runnable.run();
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public synchronized void onNext(final T t2) {
        if (this.isDeprecated) {
            return;
        }
        t2.setReceivedTimeStamp(System.currentTimeMillis());
        this.LIZJ.post(new Runnable() { // from class: X.1IQv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (t2.resultStatus() == 10) {
                    this.b.LIZLLL(t2);
                } else if (t2.resultStatus() == 12) {
                    this.b.LJI(t2);
                } else {
                    this.b.LIZIZ(t2);
                }
            }
        });
    }

    public final void LJIILL(final int i) {
        if (LIZLLL.getLooper() == Looper.myLooper()) {
            this.LIZ = i;
        } else {
            this.LIZJ.post(new Runnable() { // from class: X.1IR7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZ = i;
                }
            });
        }
    }

    @Override // com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
    public final synchronized void onFailed(final Throwable th) {
        if (this.isDeprecated) {
            return;
        }
        this.LIZJ.post(new Runnable() { // from class: X.1IQx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.b.LJIIIIZZ(th);
            }
        });
    }

    public final void LIZIZ(final T t2) {
        int i = this.LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            LIZ(new Runnable() { // from class: X.1IQw
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.b.LJIILJJIL(t2);
                                }
                            });
                            return;
                        }
                        return;
                    } else {
                        if (t2.resultStatus() != 4) {
                            return;
                        }
                        LIZ(new Runnable() { // from class: X.1IR5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                this.b.LJIIL(t2);
                            }
                        });
                        LJIILL(5);
                        return;
                    }
                }
                if (t2.resultStatus() != 5) {
                    return;
                }
                LIZ(new Runnable() { // from class: X.1IR4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LJIILIIL(t2);
                    }
                });
                LJIILL(5);
                return;
            }
            if (t2.resultStatus() == 11) {
                LIZ(new Runnable() { // from class: X.1IQz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LJ(t2);
                    }
                });
                return;
            }
            if (t2.ack() == 0) {
                LIZ(new Runnable() { // from class: X.1IR0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LJIIIZ(t2);
                    }
                });
                LJIILL(4);
                return;
            }
            if (t2.ack() == -1) {
                LIZ(new Runnable() { // from class: X.1IR1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LJIIJ(t2);
                    }
                });
                LJIILL(1);
                return;
            } else if (t2.resultStatus() == 5) {
                LIZ(new Runnable() { // from class: X.1IR2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LJIIJ(t2);
                    }
                });
                LJIILL(3);
                LIZIZ(t2);
                return;
            } else {
                if (t2.resultStatus() != 4) {
                    return;
                }
                LIZ(new Runnable() { // from class: X.1IR3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LJIIIZ(t2);
                    }
                });
                LJIILL(4);
                LIZIZ(t2);
                return;
            }
        }
        if (t2.ack() != -2) {
            new IllegalStateException("Received ack signal while loading.");
            return;
        }
        if (t2.resultStatus() == 2) {
            LJIILL(2);
            LIZ(new Runnable() { // from class: X.1IQy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LJFF(t2);
                }
            });
        } else if (t2.resultStatus() == 5) {
            LJIILL(3);
            LIZIZ(t2);
        } else {
            if (t2.resultStatus() == 0 || t2.size() == 0) {
                return;
            }
            LJIILL(3);
            LIZIZ(t2);
        }
    }
}
