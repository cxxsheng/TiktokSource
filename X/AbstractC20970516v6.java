package X;

import Y.AObjectS521S0100000_43;
import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16v6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20970516v6 {
    public final long LIZ = 1000;
    public long LIZIZ;
    public boolean LIZJ;

    public abstract void LIZJ();

    public abstract void LIZLLL(long j);

    public final synchronized void LIZ() {
        this.LIZJ = true;
    }

    public final void LIZIZ() {
        long j;
        if (this.LIZJ) {
            return;
        }
        long j2 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(C20968716uo.LIZ, "<this>");
        long jElapsedRealtime = j2 - SystemClock.elapsedRealtime();
        if (jElapsedRealtime <= 0) {
            LIZJ();
            return;
        }
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        LIZLLL(jElapsedRealtime);
        long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
        long j3 = this.LIZ;
        if (jElapsedRealtime < j3) {
            j = jElapsedRealtime - jElapsedRealtime3;
            if (j < 0) {
                j = 0;
            }
        } else {
            long j4 = j3 - jElapsedRealtime3;
            while (j4 < 0) {
                j4 += this.LIZ;
            }
            j = j4;
        }
        C21120817eF.LIZ(j, false, true, new AObjectS521S0100000_43(this, 96), 2);
    }

    public AbstractC20970516v6(long j) {
    }
}
