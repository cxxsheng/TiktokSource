package X;

import android.os.SystemClock;

/* renamed from: X.1D4r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254181D4r {
    public final long LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final int LIZLLL;
    public int LJ;

    public C2254181D4r(int i, int i2) {
        long jElapsedRealtime;
        boolean z;
        if ((i2 & 1) != 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        } else {
            jElapsedRealtime = 0;
        }
        if ((i2 & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        i = (i2 & 8) != 0 ? 0 : i;
        this.LIZ = jElapsedRealtime;
        this.LIZIZ = false;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJ = 0;
    }
}
