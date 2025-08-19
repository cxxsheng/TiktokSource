package X;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.136f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199978136f {
    public static volatile C199978136f LJIIIIZZ;
    public final Context LIZ;
    public final HandlerC199977136e LIZLLL;
    public final Map<InterfaceC199983136k, InterfaceC1282770jNQ> LIZIZ = new HashMap();
    public C199975136c LIZJ = null;
    public long LJ = -1;
    public long LJFF = -1;
    public C199979136g LJI = null;
    public C1281950jM6 LJII = null;

    public final synchronized void LJI() {
        C199975136c c199975136cLIZIZ = LIZIZ();
        if (c199975136cLIZIZ == null) {
            return;
        }
        C199975136c c199975136c = this.LIZJ;
        if (c199975136cLIZIZ != c199975136c && (c199975136c == null || C199975136c.class != C199975136c.class || c199975136cLIZIZ.LIZJ != c199975136c.LIZJ || c199975136cLIZIZ.LIZLLL != c199975136c.LIZLLL)) {
            LIZLLL(c199975136cLIZIZ);
        }
        this.LIZJ = c199975136cLIZIZ;
        LJFF(c199975136cLIZIZ.LIZ);
    }

    public final synchronized C199975136c LIZIZ() {
        if (!((HashMap) this.LIZIZ).isEmpty()) {
            Iterator it = ((HashMap) this.LIZIZ).entrySet().iterator();
            boolean z = false;
            int iMin = -1;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            boolean z7 = false;
            boolean z8 = false;
            while (it.hasNext()) {
                C199975136c config = ((InterfaceC199983136k) ((Map.Entry) it.next()).getKey()).getConfig();
                if (config != null) {
                    if (config.LIZIZ) {
                        if (iMin < 0) {
                            iMin = config.LIZ;
                        } else {
                            iMin = Math.min(iMin, config.LIZ);
                        }
                        if (iMin > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (!z3 && !config.LIZJ) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (!z4 && !config.LIZLLL) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    if (!z6 && !config.LJ) {
                        z6 = false;
                    } else {
                        z6 = true;
                    }
                    if (!z7 && !config.LJFF) {
                        z7 = false;
                    } else {
                        z7 = true;
                    }
                    if (!z5 && !config.LJI) {
                        z5 = false;
                    } else {
                        z5 = true;
                    }
                    if (!z8 && !config.LJII) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                }
            }
            if (z2 && iMin >= 0 && (z3 || z4)) {
                z = true;
            }
            C136X c136x = new C136X(iMin, z);
            c136x.LIZJ = z3;
            c136x.LIZLLL = z4;
            c136x.LJI = z5;
            c136x.LJ = z6;
            c136x.LJFF = z7;
            c136x.LJII = z8;
            return c136x.LIZ();
        }
        return null;
    }

    public final synchronized C199979136g LJ() {
        C199979136g c199979136g;
        float f;
        boolean z;
        int iLJIILLIIL;
        int iLIZJ;
        c199979136g = this.LJI;
        if (this.LIZJ != null && this.LJII != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C199980136h c199980136h = new C199980136h();
            c199980136h.LIZ = this.LJ;
            c199980136h.LIZIZ = jElapsedRealtime;
            C1281950jM6 c1281950jM6 = this.LJII;
            if (c1281950jM6.LIZ) {
                c1281950jM6.LJIIJJI();
            } else {
                c1281950jM6.start();
            }
            if (this.LIZJ.LIZLLL) {
                c199980136h.LIZLLL = (float) this.LJII.LJIIIZ();
            }
            if (this.LIZJ.LIZJ) {
                c199980136h.LIZJ = (float) this.LJII.LJIIL();
            }
            int batteryLevel = -1;
            if (this.LIZJ.LJI) {
                C1281950jM6 c1281950jM62 = this.LJII;
                if (c1281950jM62 == null) {
                    iLIZJ = -1;
                } else {
                    iLIZJ = c1281950jM62.LIZJ();
                }
                c199980136h.LJ = iLIZJ;
            }
            if (this.LIZJ.LJII) {
                C1281950jM6 c1281950jM63 = this.LJII;
                if (c1281950jM63 == null) {
                    iLJIILLIIL = -1;
                } else {
                    iLJIILLIIL = c1281950jM63.LJIILLIIL();
                }
                c199980136h.LJFF = iLJIILLIIL;
            }
            if (this.LIZJ.LJ) {
                C1281950jM6 c1281950jM64 = this.LJII;
                if (c1281950jM64 != null) {
                    batteryLevel = c1281950jM64.getBatteryLevel();
                }
                c199980136h.LJI = batteryLevel;
                C1281950jM6 c1281950jM65 = this.LJII;
                if (c1281950jM65 == null) {
                    z = false;
                } else {
                    z = c1281950jM65.LIZIZ.LIZLLL;
                }
                c199980136h.LJIIIIZZ = z;
            }
            if (this.LIZJ.LJFF) {
                C1281950jM6 c1281950jM66 = this.LJII;
                if (c1281950jM66 == null) {
                    f = -1.0f;
                } else {
                    f = c1281950jM66.LIZIZ.LJFF;
                }
                c199980136h.LJII = f;
            }
            c199979136g = new C199979136g(c199980136h);
            this.LJI = c199979136g;
            this.LJ = jElapsedRealtime;
        }
        return c199979136g;
    }

    public static C199978136f LIZJ(Context context) {
        if (LJIIIIZZ == null) {
            synchronized (C199978136f.class) {
                if (LJIIIIZZ == null) {
                    LJIIIIZZ = new C199978136f(context);
                }
            }
        }
        return LJIIIIZZ;
    }

    public C199978136f(Context context) {
        this.LIZLLL = null;
        this.LIZ = context.getApplicationContext();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("watson_handler");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.136e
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
                C199975136c c199975136c;
                long j;
                C199979136g c199979136gLJ;
                if (message.what == 1 && (c199975136c = this.r.LIZJ) != null && c199975136c.LIZIZ) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C199978136f c199978136f = this.r;
                    long j2 = c199978136f.LJ;
                    if (j2 == -1) {
                        j = jElapsedRealtime - c199978136f.LJFF;
                    } else {
                        j = jElapsedRealtime - j2;
                    }
                    if (j2 != -1 && j <= c199978136f.LIZJ.LIZ) {
                        c199979136gLJ = c199978136f.LJI;
                    } else {
                        c199979136gLJ = c199978136f.LJ();
                    }
                    C199978136f c199978136f2 = this.r;
                    synchronized (c199978136f2) {
                        for (Map.Entry entry : ((HashMap) c199978136f2.LIZIZ).entrySet()) {
                            InterfaceC199983136k interfaceC199983136k = (InterfaceC199983136k) entry.getKey();
                            InterfaceC1282770jNQ interfaceC1282770jNQ = (InterfaceC1282770jNQ) entry.getValue();
                            if (interfaceC199983136k != null && interfaceC1282770jNQ != null) {
                                if (interfaceC199983136k.getConfig().LIZIZ && (interfaceC1282770jNQ.LIZIZ() == -1 || jElapsedRealtime - interfaceC1282770jNQ.LIZIZ() >= r11.LIZ)) {
                                    interfaceC199983136k.LIZ(c199979136gLJ);
                                    interfaceC1282770jNQ.LIZ(jElapsedRealtime);
                                }
                            }
                        }
                    }
                    this.r.LJFF(r2.LIZJ.LIZ);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "WatsonManager_<init>_mHandler");
        this.LIZLLL = (HandlerC199977136e) transmitHandler;
    }

    public final synchronized C199976136d LIZ(InterfaceC199983136k interfaceC199983136k) {
        if (interfaceC199983136k != null) {
            if (!((HashMap) this.LIZIZ).containsKey(interfaceC199983136k) && interfaceC199983136k.getConfig() != null && interfaceC199983136k.getConfig().LIZ >= 0) {
                C199976136d c199976136d = new C199976136d(this, interfaceC199983136k);
                ((HashMap) this.LIZIZ).put(interfaceC199983136k, c199976136d);
                LJI();
                return c199976136d;
            }
        }
        return null;
    }

    public final synchronized void LIZLLL(C199975136c c199975136c) {
        C1281970jM8 c1281970jM8 = new C1281970jM8();
        c1281970jM8.LIZJ = c199975136c.LIZJ;
        c1281970jM8.LIZIZ = c199975136c.LIZLLL;
        C1281950jM6 c1281950jM6 = this.LJII;
        if (c1281950jM6 == null) {
            this.LJII = C1282060jMH.LIZIZ(this.LIZ, c1281970jM8);
        } else {
            c1281950jM6.LJIILL();
            this.LJII.LJJI(c1281970jM8);
        }
        this.LJFF = SystemClock.elapsedRealtime();
    }

    public final void LJFF(long j) {
        if (QmiHandler.hasMessages2(this.LIZLLL, 1)) {
            QmiHandler.removeMessages2(this.LIZLLL, 1);
        }
        C199975136c c199975136c = this.LIZJ;
        if (c199975136c != null && c199975136c.LIZIZ && j >= 0) {
            sendEmptyMessageDelayed(1, j);
        }
    }
}
