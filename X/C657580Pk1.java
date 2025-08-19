package X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Pk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C657580Pk1 {
    public static final ConcurrentHashMap<Long, C657580Pk1> LJIIJJI = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<Long, C657580Pk1> LJIIL = new ConcurrentHashMap<>();
    public static final C657630Pk6 LJIILIIL = new Object() { // from class: X.0Pk6
        public final String toString() {
            return "FRAME_CALLBACK_TOKEN";
        }
    };
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final Object LIZLLL;
    public final HandlerC657590Pk2 LJ;
    public final PthreadHandlerThreadV2 LJFF;
    public C657610Pk4 LJI;
    public final C657600Pk3[] LJII;
    public boolean LJIIIIZZ;
    public long LJIIIZ;
    public final long LJIIJ;

    public static C657580Pk1 LIZJ() {
        long id = ThreadMethodProxy.currentThread().getId();
        C657580Pk1 c657580Pk1 = LJIIJJI.get(Long.valueOf(id));
        if (c657580Pk1 == null) {
            return LJIIL.get(Long.valueOf(id));
        }
        return c657580Pk1;
    }

    public final void LIZIZ(int i) {
        synchronized (this.LIZLLL) {
            if (!this.LJIIIIZZ) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                C657610Pk4 c657610Pk4 = this.LJII[i].LIZ;
                if (c657610Pk4 != null && c657610Pk4.LIZIZ <= jUptimeMillis) {
                    LIZLLL(jUptimeMillis);
                }
            }
        }
    }

    public final void LIZLLL(long j) {
        if (!this.LJIIIIZZ) {
            this.LJIIIIZZ = true;
            sendMessageAtTime(obtainMessage(0), Math.max((this.LJIIIZ / 1000000) + 10, j));
        }
    }

    public C657580Pk1(long j) {
        int iIntValue = ((Number) KtvSettingHelper.LJJJLL.getValue()).intValue();
        this.LIZ = 33L;
        this.LIZLLL = new Object();
        this.LJIIJ = 16000000;
        this.LIZ = 1000 / iIntValue;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("GLAnimatorThread");
        this.LJFF = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0Pk2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                int i = message.what;
                if (i != 0) {
                    if (i == 2) {
                        this.r.LIZIZ(message.arg1);
                        return;
                    }
                    return;
                }
                C657580Pk1 c657580Pk1 = this.r;
                long jNanoTime = System.nanoTime();
                synchronized (c657580Pk1.LIZLLL) {
                    if (!c657580Pk1.LJIIIIZZ) {
                        return;
                    }
                    long jNanoTime2 = System.nanoTime();
                    long j2 = jNanoTime2 - jNanoTime;
                    long j3 = c657580Pk1.LJIIJ;
                    if (j2 >= j3) {
                        jNanoTime = jNanoTime2 - (j2 % j3);
                    }
                    if (jNanoTime < c657580Pk1.LJIIIZ) {
                        return;
                    }
                    c657580Pk1.LJIIIIZZ = false;
                    c657580Pk1.LJIIIZ = jNanoTime;
                    c657580Pk1.LIZ(jNanoTime);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "GLChoreographer_<init>_mHandler");
        this.LJ = (HandlerC657590Pk2) transmitHandler;
        this.LIZIZ = j;
        long id = pthreadHandlerThreadV2.getId();
        LJIIL.put(Long.valueOf(id), this);
        this.LIZJ = id;
        this.LJIIIZ = Long.MIN_VALUE;
        this.LJII = new C657600Pk3[3];
        int i = 0;
        do {
            this.LJII[i] = new C657600Pk3(this);
            i++;
        } while (i <= 2);
    }

    public final void LIZ(long j) {
        synchronized (this.LIZLLL) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            C657600Pk3 c657600Pk3 = this.LJII[2];
            C657610Pk4 c657610Pk4 = c657600Pk3.LIZ;
            if (c657610Pk4 != null && c657610Pk4.LIZIZ <= jUptimeMillis) {
                C657610Pk4 c657610Pk42 = c657610Pk4.LIZ;
                C657610Pk4 c657610Pk43 = c657610Pk4;
                while (true) {
                    if (c657610Pk42 == null) {
                        break;
                    }
                    if (c657610Pk42.LIZIZ > jUptimeMillis) {
                        c657610Pk43.LIZ = null;
                        break;
                    } else {
                        c657610Pk43 = c657610Pk42;
                        c657610Pk42 = c657610Pk42.LIZ;
                    }
                }
                c657600Pk3.LIZ = c657610Pk42;
                C657610Pk4 c657610Pk44 = c657610Pk4;
                do {
                    try {
                        if (c657610Pk44.LIZLLL == LJIILIIL) {
                            ((InterfaceC657620Pk5) c657610Pk44.LIZJ).doFrame();
                        } else {
                            ((Runnable) c657610Pk44.LIZJ).run();
                        }
                        c657610Pk44 = c657610Pk44.LIZ;
                    } catch (Throwable th) {
                        synchronized (this.LIZLLL) {
                            while (true) {
                                C657610Pk4 c657610Pk45 = c657610Pk4.LIZ;
                                c657610Pk4.LIZJ = null;
                                c657610Pk4.LIZLLL = null;
                                c657610Pk4.LIZ = this.LJI;
                                this.LJI = c657610Pk4;
                                if (c657610Pk45 != null) {
                                    c657610Pk4 = c657610Pk45;
                                } else {
                                    throw th;
                                }
                            }
                        }
                    }
                } while (c657610Pk44 != null);
                synchronized (this.LIZLLL) {
                    while (true) {
                        C657610Pk4 c657610Pk46 = c657610Pk4.LIZ;
                        c657610Pk4.LIZJ = null;
                        c657610Pk4.LIZLLL = null;
                        c657610Pk4.LIZ = this.LJI;
                        this.LJI = c657610Pk4;
                        if (c657610Pk46 != null) {
                            c657610Pk4 = c657610Pk46;
                        }
                    }
                }
            }
        }
    }
}
