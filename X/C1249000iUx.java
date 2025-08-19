package X;

/* renamed from: X.0iUx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1249000iUx {
    public long LIZ;
    public long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final boolean LIZ() {
        boolean z;
        boolean z2;
        if (this.LIZ == 0) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LIZ < this.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (jCurrentTimeMillis - this.LIZIZ > this.LIZLLL) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            return true;
        }
        return false;
    }

    public C1249000iUx(long j, long j2) {
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
