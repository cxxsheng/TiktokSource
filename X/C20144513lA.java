package X;

import android.net.TrafficStats;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.13lA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20144513lA {
    public static long LJFF = -1;
    public static final C20145913lO LJI = new InterfaceC20146113lQ() { // from class: X.13lO
        @Override // X.InterfaceC20146113lQ
        public final long LIZ() {
            return TrafficStats.getTotalRxBytes();
        }
    };
    public static long LJII = 1000;
    public final C2380451I0i LIZ;
    public final HandlerC637320OsR LIZJ;
    public long LIZLLL;
    public InterfaceC20146113lQ LJ = LJI;
    public final AtomicInteger LIZIZ = new AtomicInteger();

    public static C20144513lA LIZIZ() {
        return C20145213lH.LIZ;
    }

    public final void LIZJ() {
        this.LJ = LJI;
    }

    public final void LJ() {
        if (this.LIZIZ.decrementAndGet() == 0) {
            HandlerC637320OsR handlerC637320OsR = this.LIZJ;
            handlerC637320OsR.getClass();
            QmiHandler.removeMessages2(handlerC637320OsR, 1);
            LIZ();
            LJFF = -1L;
        }
    }

    public final void LIZ() {
        InterfaceC20146113lQ interfaceC20146113lQ = this.LJ;
        if (interfaceC20146113lQ == null) {
            return;
        }
        long jLIZ = interfaceC20146113lQ.LIZ();
        long j = LJFF;
        long j2 = jLIZ - j;
        if (j >= 0) {
            synchronized (this) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.LIZ.LIZ(j2, jElapsedRealtime - this.LIZLLL);
                this.LIZLLL = jElapsedRealtime;
            }
        }
        LJFF = jLIZ;
    }

    public final void LIZLLL(C20145113lG c20145113lG) {
        this.LJ = c20145113lG;
    }

    public C20144513lA(C2380451I0i c2380451I0i) {
        this.LIZ = c2380451I0i;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("ParseThread");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        final Looper looper = pthreadHandlerThreadV2.getLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0OsR
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    if (message.what == 1) {
                        this.r.LIZ();
                        sendEmptyMessageDelayed(1, C20144513lA.LJII);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unknown what=");
                        sb.append(message.what);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "DeviceBandwidthSampler_<init>_mHandler");
        this.LIZJ = (HandlerC637320OsR) transmitHandler;
    }
}
