package X;

/* renamed from: X.0L9i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542510L9i {
    public final int LIZ;
    public long LIZIZ;

    public final boolean LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LIZIZ > this.LIZ) {
            this.LIZIZ = jCurrentTimeMillis;
            return true;
        }
        return false;
    }

    public C542510L9i(int i) {
        this.LIZ = i;
    }
}
