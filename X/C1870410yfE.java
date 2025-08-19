package X;

import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0yfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870410yfE {
    public final long LIZ;
    public volatile boolean LIZIZ;
    public volatile boolean LIZJ;
    public final CopyOnWriteArrayList<InterfaceC1870430yfG> LIZLLL;
    public final TransmitHandler LJ;
    public final RunnableC1870420yfF LJFF;

    public C1870410yfE() {
        this(1000L);
    }

    public final void LIZ(long j) {
        if (!this.LIZJ || this.LIZLLL.isEmpty()) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJ, this.LJFF);
        this.LJ.postDelayed(this.LJFF, j);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0yfF] */
    public C1870410yfE(long j) {
        this.LIZ = j;
        this.LIZLLL = new CopyOnWriteArrayList<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExposureCheckTimer_<init>_handler");
        this.LJ = transmitHandler;
        this.LJFF = new Runnable() { // from class: X.0yfF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                Iterator<InterfaceC1870430yfG> it = this.a.LIZLLL.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                C1870410yfE c1870410yfE = this.a;
                long j2 = c1870410yfE.LIZ;
                if (jElapsedRealtime2 <= j2) {
                    j2 -= jElapsedRealtime2;
                }
                c1870410yfE.LIZ(j2);
            }
        };
    }
}
