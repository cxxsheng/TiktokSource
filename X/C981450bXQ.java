package X;

/* renamed from: X.0bXQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C981450bXQ {
    public final int LIZ;
    public final long LIZIZ;
    public int LIZJ;
    public long LIZLLL = System.currentTimeMillis();

    public final void LIZIZ() {
        if (LIZ()) {
            this.LIZJ++;
        }
    }

    public final boolean LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LIZLLL > this.LIZIZ) {
            this.LIZJ = 0;
            this.LIZLLL = jCurrentTimeMillis;
        }
        if (this.LIZJ >= this.LIZ) {
            return false;
        }
        return true;
    }

    public C981450bXQ(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
