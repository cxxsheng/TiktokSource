package X;

import android.os.SystemClock;
import java.util.HashMap;

/* renamed from: X.136d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C199976136d implements InterfaceC1282770jNQ {
    public final InterfaceC199983136k LIZ;
    public long LIZIZ = -1;
    public final /* synthetic */ C199978136f LIZJ;

    @Override // X.InterfaceC1282770jNQ
    public final long LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1282770jNQ
    public final C199979136g getResult() {
        if (LJIIJ()) {
            LIZJ();
            return this.LIZJ.LJI;
        }
        return null;
    }

    public final boolean LJIIJ() {
        boolean zContainsKey;
        if (this.LIZ != null) {
            synchronized (this.LIZJ) {
                zContainsKey = ((HashMap) this.LIZJ.LIZIZ).containsKey(this.LIZ);
            }
            return zContainsKey;
        }
        return false;
    }

    public final void LIZJ() {
        C199975136c config;
        long j;
        InterfaceC199983136k interfaceC199983136k = this.LIZ;
        if (interfaceC199983136k != null && (config = interfaceC199983136k.getConfig()) != null && config.LIZ >= 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C199978136f c199978136f = this.LIZJ;
            long j2 = c199978136f.LJ;
            if (j2 == -1) {
                j = jElapsedRealtime - c199978136f.LJFF;
            } else {
                j = jElapsedRealtime - j2;
            }
            if (j2 == -1 || j > config.LIZ) {
                this.LIZJ.LJ();
            }
        }
    }

    public final int LIZLLL() {
        InterfaceC199983136k interfaceC199983136k;
        C1281950jM6 c1281950jM6;
        if (!LJIIJ() || (interfaceC199983136k = this.LIZ) == null || interfaceC199983136k.getConfig() == null || !this.LIZ.getConfig().LJ || (c1281950jM6 = this.LIZJ.LJII) == null) {
            return -1;
        }
        return c1281950jM6.getBatteryLevel();
    }

    public final float LJ() {
        InterfaceC199983136k interfaceC199983136k;
        C1281950jM6 c1281950jM6;
        if (!LJIIJ() || (interfaceC199983136k = this.LIZ) == null || interfaceC199983136k.getConfig() == null || !this.LIZ.getConfig().LJFF || (c1281950jM6 = this.LIZJ.LJII) == null) {
            return -1.0f;
        }
        return c1281950jM6.LIZIZ.LJFF;
    }

    public final int LJFF() {
        InterfaceC199983136k interfaceC199983136k;
        C1281950jM6 c1281950jM6;
        if (!LJIIJ() || (interfaceC199983136k = this.LIZ) == null || interfaceC199983136k.getConfig() == null || !this.LIZ.getConfig().LJI || (c1281950jM6 = this.LIZJ.LJII) == null) {
            return -1;
        }
        return c1281950jM6.LIZJ();
    }

    public final float LJI() {
        InterfaceC199983136k interfaceC199983136k;
        if (!LJIIJ() || (interfaceC199983136k = this.LIZ) == null || interfaceC199983136k.getConfig() == null || !this.LIZ.getConfig().LIZLLL) {
            return 0.0f;
        }
        LIZJ();
        C199979136g c199979136g = this.LIZJ.LJI;
        if (c199979136g == null) {
            return 0.0f;
        }
        return c199979136g.LIZLLL;
    }

    public final float LJII() {
        InterfaceC199983136k interfaceC199983136k;
        if (!LJIIJ() || (interfaceC199983136k = this.LIZ) == null || interfaceC199983136k.getConfig() == null || !this.LIZ.getConfig().LIZJ) {
            return 0.0f;
        }
        LIZJ();
        C199979136g c199979136g = this.LIZJ.LJI;
        if (c199979136g == null) {
            return 0.0f;
        }
        return c199979136g.LIZJ;
    }

    public final int LJIIIIZZ() {
        InterfaceC199983136k interfaceC199983136k;
        C1281950jM6 c1281950jM6;
        if (!LJIIJ() || (interfaceC199983136k = this.LIZ) == null || interfaceC199983136k.getConfig() == null || !this.LIZ.getConfig().LJII || (c1281950jM6 = this.LIZJ.LJII) == null) {
            return -1;
        }
        return c1281950jM6.LJIILLIIL();
    }

    public final boolean LJIIIZ() {
        InterfaceC199983136k interfaceC199983136k;
        C1281950jM6 c1281950jM6;
        if (!LJIIJ() || (interfaceC199983136k = this.LIZ) == null || interfaceC199983136k.getConfig() == null || !this.LIZ.getConfig().LJ || (c1281950jM6 = this.LIZJ.LJII) == null) {
            return false;
        }
        return c1281950jM6.LIZIZ.LIZLLL;
    }

    @Override // X.InterfaceC1282770jNQ
    public final void LIZ(long j) {
        this.LIZIZ = j;
    }

    public C199976136d(C199978136f c199978136f, InterfaceC199983136k interfaceC199983136k) {
        this.LIZJ = c199978136f;
        this.LIZ = interfaceC199983136k;
    }
}
