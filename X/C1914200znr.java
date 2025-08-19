package X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;

/* renamed from: X.0znr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914200znr implements InterfaceC285150Azm {
    public final long LIZ;
    public final long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public final HandlerC285140Azl LJIIIIZZ;
    public final InterfaceC1914220znt LJIIIZ;

    public final synchronized boolean LIZIZ() {
        return this.LJ;
    }

    public final synchronized boolean LIZJ() {
        return this.LJFF;
    }

    public final synchronized void LIZLLL() {
        if (this.LJII) {
            this.LJII = false;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j = this.LIZLLL;
            this.LIZJ = jElapsedRealtime + j;
            long j2 = this.LIZ - j;
            long j3 = this.LIZIZ;
            HandlerC285140Azl handlerC285140Azl = this.LJIIIIZZ;
            handlerC285140Azl.sendMessageDelayed(handlerC285140Azl.obtainMessage(1), j3 - (j2 % j3));
        }
    }

    public final synchronized void LJ() {
        this.LJII = false;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = true;
        if (this.LIZ <= 0) {
            this.LJFF = true;
            this.LJI = false;
            InterfaceC1914220znt interfaceC1914220znt = this.LJIIIZ;
            if (interfaceC1914220znt != null) {
                interfaceC1914220znt.onFinish();
            }
            return;
        }
        InterfaceC1914220znt interfaceC1914220znt2 = this.LJIIIZ;
        if (interfaceC1914220znt2 != null) {
            interfaceC1914220znt2.onStart();
        }
        this.LIZJ = SystemClock.elapsedRealtime() + this.LIZ;
        HandlerC285140Azl handlerC285140Azl = this.LJIIIIZZ;
        handlerC285140Azl.sendMessage(handlerC285140Azl.obtainMessage(1));
    }

    @Override // X.InterfaceC285150Azm
    public final void LIZ() {
        synchronized (this) {
            if (!this.LJ && !this.LJII) {
                long jElapsedRealtime = this.LIZJ - SystemClock.elapsedRealtime();
                long j = 0;
                if (jElapsedRealtime <= 0) {
                    this.LJFF = true;
                    this.LJI = false;
                    InterfaceC1914220znt interfaceC1914220znt = this.LJIIIZ;
                    if (interfaceC1914220znt != null) {
                        interfaceC1914220znt.onFinish();
                    }
                } else {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    InterfaceC1914220znt interfaceC1914220znt2 = this.LJIIIZ;
                    if (interfaceC1914220znt2 != null) {
                        interfaceC1914220znt2.LIZ();
                    }
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    long j2 = this.LIZIZ;
                    if (jElapsedRealtime < j2) {
                        long j3 = jElapsedRealtime - jElapsedRealtime3;
                        if (j3 >= 0) {
                            j = j3;
                        }
                    } else {
                        long j4 = j2 - jElapsedRealtime3;
                        while (j4 < 0) {
                            j4 += this.LIZIZ;
                        }
                        j = j4;
                    }
                    HandlerC285140Azl handlerC285140Azl = this.LJIIIIZZ;
                    handlerC285140Azl.sendMessageDelayed(handlerC285140Azl.obtainMessage(1), j);
                }
            }
        }
    }

    public C1914200znr(long j, long j2, InterfaceC1914220znt interfaceC1914220znt) {
        this.LIZ = j;
        this.LIZIZ = j2;
        TransmitHandler transmitHandler = new TransmitHandler(this) { // from class: X.0Azl
            public final WeakReference<InterfaceC285150Azm> r;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                Looper looperMyLooper;
                if (Looper.myLooper() == null) {
                    looperMyLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
                } else {
                    looperMyLooper = Looper.myLooper();
                }
                super(looperMyLooper);
                this.r = new WeakReference<>(this);
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    InterfaceC285150Azm interfaceC285150Azm = this.r.get();
                    if (interfaceC285150Azm != null && message != null) {
                        interfaceC285150Azm.LIZ();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "CountDownTimer_<init>_mHandler");
        this.LJIIIIZZ = (HandlerC285140Azl) transmitHandler;
        this.LJIIIZ = interfaceC1914220znt;
    }
}
