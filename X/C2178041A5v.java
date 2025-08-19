package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.connectionclass.ConnectionQuality;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1A5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C2178041A5v {
    public AtomicReference<ConnectionQuality> LIZLLL;
    public int LJFF;
    public final C2178051A5w LIZ = new C2178051A5w();
    public volatile boolean LIZIZ = false;
    public final AtomicReference<ConnectionQuality> LIZJ = new AtomicReference<>(ConnectionQuality.UNKNOWN);
    public final ArrayList<InterfaceC2177701A4n> LJ = new ArrayList<>();

    public final synchronized double LIZJ() {
        double d;
        C2178051A5w c2178051A5w = this.LIZ;
        if (c2178051A5w != null) {
            d = c2178051A5w.LIZIZ;
        } else {
            d = -1.0d;
        }
        return d;
    }

    public final void LIZLLL() {
        try {
            int size = this.LJ.size();
            for (int i = 0; i < size; i++) {
                InterfaceC2177701A4n interfaceC2177701A4n = this.LJ.get(i);
                this.LIZJ.get();
                interfaceC2177701A4n.LIZ();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.connectionclass.ConnectionClassManager", "nolis3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public final synchronized ConnectionQuality LIZIZ() {
        ConnectionQuality connectionQuality;
        C2178051A5w c2178051A5w = this.LIZ;
        if (c2178051A5w == null) {
            return ConnectionQuality.UNKNOWN;
        }
        try {
            double d = c2178051A5w.LIZIZ;
            if (d < 0.0d) {
                connectionQuality = ConnectionQuality.UNKNOWN;
            } else if (d < 28.0d) {
                connectionQuality = ConnectionQuality.POOR;
            } else if (d < 112.0d) {
                connectionQuality = ConnectionQuality.MODERATE;
            } else if (d < 560.0d) {
                connectionQuality = ConnectionQuality.GOOD;
            } else {
                connectionQuality = ConnectionQuality.EXCELLENT;
            }
            return connectionQuality;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.connectionclass.ConnectionClassManager", "getCurrentBandwidthQuality", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return ConnectionQuality.UNKNOWN;
        }
    }

    public final boolean LJ() {
        double d;
        if (this.LIZ == null) {
            return false;
        }
        try {
            ConnectionQuality connectionQuality = this.LIZJ.get();
            double d2 = 28.0d;
            if (ConnectionQuality.POOR == connectionQuality) {
                d = 0.0d;
            } else {
                d = 112.0d;
                if (ConnectionQuality.MODERATE != connectionQuality) {
                    d2 = 560.0d;
                    if (ConnectionQuality.GOOD != connectionQuality) {
                        if (ConnectionQuality.EXCELLENT == connectionQuality) {
                            d = 3.4028234663852886E38d;
                        }
                    }
                    return true;
                }
                double d3 = d2;
                d2 = d;
                d = d3;
            }
            double d4 = this.LIZ.LIZIZ;
            if (d4 > d2) {
                if (d4 > d2 * 1.25d) {
                    return true;
                }
            } else if (d4 < d * 0.8d) {
                return true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.connectionclass.ConnectionClassManager", "significantlyOutsideCurrentBand", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return false;
    }

    public final synchronized void LIZ(long j, long j2) {
        double d = ((j * 1.0d) / j2) * 8.0d;
        if (j2 != 0 && d >= 3.0d) {
            try {
                Logger.debug();
                this.LIZ.LIZ(d);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.connectionclass.ConnectionClassManager", "addBandwidth", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (this.LIZIZ) {
                this.LJFF++;
                if (LIZIZ() != this.LIZLLL.get()) {
                    this.LIZIZ = false;
                    this.LJFF = 1;
                }
                if (this.LJFF >= 5.0d && LJ()) {
                    this.LIZIZ = false;
                    this.LJFF = 1;
                    this.LIZJ.set(this.LIZLLL.get());
                    LIZLLL();
                }
                return;
            }
            if (this.LIZJ.get() != LIZIZ()) {
                this.LIZIZ = true;
                this.LIZLLL = new AtomicReference<>(LIZIZ());
            }
        }
    }
}
