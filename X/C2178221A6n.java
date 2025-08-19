package X;

import com.facebook.network.connectionclass.ConnectionQuality;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1A6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178221A6n {
    public AtomicReference<ConnectionQuality> LIZLLL;
    public int LJFF;
    public final C2178231A6o LIZ = new C2178231A6o();
    public volatile boolean LIZIZ = false;
    public final AtomicReference<ConnectionQuality> LIZJ = new AtomicReference<>(ConnectionQuality.UNKNOWN);
    public final ArrayList<InterfaceC2178241A6p> LJ = new ArrayList<>();

    public final synchronized double LIZJ() {
        double d;
        C2178231A6o c2178231A6o = this.LIZ;
        if (c2178231A6o != null) {
            d = c2178231A6o.LIZIZ;
        } else {
            d = -1.0d;
        }
        return d;
    }

    public final synchronized ConnectionQuality LIZIZ() {
        ConnectionQuality connectionQuality;
        C2178231A6o c2178231A6o = this.LIZ;
        if (c2178231A6o == null) {
            return ConnectionQuality.UNKNOWN;
        }
        double d = c2178231A6o.LIZIZ;
        if (d < 0.0d) {
            connectionQuality = ConnectionQuality.UNKNOWN;
        } else if (d < 150.0d) {
            connectionQuality = ConnectionQuality.POOR;
        } else if (d < 550.0d) {
            connectionQuality = ConnectionQuality.MODERATE;
        } else if (d < 2000.0d) {
            connectionQuality = ConnectionQuality.GOOD;
        } else {
            connectionQuality = ConnectionQuality.EXCELLENT;
        }
        return connectionQuality;
    }

    public final synchronized void LIZ(long j, long j2) {
        if (j2 != 0) {
            double d = ((j * 1.0d) / j2) * 8.0d;
            if (d >= 10.0d) {
                this.LIZ.LIZ(d);
                if (this.LIZIZ) {
                    this.LJFF++;
                    if (LIZIZ() != this.LIZLLL.get()) {
                        this.LIZIZ = false;
                        this.LJFF = 1;
                    }
                    if (this.LJFF >= 5.0d) {
                        this.LIZIZ = false;
                        this.LJFF = 1;
                        this.LIZJ.set(this.LIZLLL.get());
                        int size = this.LJ.size();
                        for (int i = 0; i < size; i++) {
                            InterfaceC2178241A6p interfaceC2178241A6p = this.LJ.get(i);
                            this.LIZJ.get();
                            interfaceC2178241A6p.LIZ();
                        }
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
}
