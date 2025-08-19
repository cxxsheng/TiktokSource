package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E2n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279101E2n {
    public final C2278741E1d LIZ;
    public long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public int LJ;
    public final List<Long> LJFF;
    public int LJI;
    public long LJII;
    public final String LJIIIIZZ;

    public final void LIZ(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.LIZIZ;
        if (j2 > 0) {
            long j3 = jCurrentTimeMillis - j2;
            if (j3 > this.LIZLLL + this.LIZJ + j) {
                this.LJ++;
                ((ArrayList) this.LJFF).add(Long.valueOf(j3));
            }
        }
        this.LIZIZ = jCurrentTimeMillis;
        this.LJI++;
    }

    public C2279101E2n(C2278741E1d config, AbstractC2279061E2j strategy) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = config;
        this.LIZJ = 20L;
        this.LJFF = new ArrayList();
        this.LJIIIIZZ = "";
        if (strategy instanceof C2279051E2i) {
            this.LIZLLL = ((C2279051E2i) strategy).LIZ.LIZ();
            this.LJIIIIZZ = "fixed";
            return;
        }
        if (strategy instanceof C2279091E2m) {
            this.LIZLLL = ((C2279091E2m) strategy).LIZ.LIZ();
            this.LJIIIIZZ = "smooth_fixed";
        } else if (strategy instanceof C2279071E2k) {
            this.LIZLLL = ((C2279071E2k) strategy).LIZ.LIZJ();
            this.LJIIIIZZ = "dynamic";
        } else {
            if (strategy instanceof C2279081E2l) {
                this.LIZLLL = ((C2279081E2l) strategy).LIZ.LIZJ();
                this.LJIIIIZZ = "smooth_dynamic";
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
