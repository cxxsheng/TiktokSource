package X;

/* renamed from: X.0sWD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634180sWD implements Comparable<C1634180sWD> {
    public final Runnable a;
    public final long b;
    public final int c;
    public volatile boolean d;

    @Override // java.lang.Comparable
    public final int compareTo(C1634180sWD c1634180sWD) {
        C1634180sWD c1634180sWD2 = c1634180sWD;
        long j = this.b;
        long j2 = c1634180sWD2.b;
        if (j < j2) {
            return -1;
        }
        if (j > j2) {
            return 1;
        }
        int i = this.c;
        int i2 = c1634180sWD2.c;
        if (i < i2) {
            return -1;
        }
        if (i > i2) {
            return 1;
        }
        return 0;
    }

    public C1634180sWD(Runnable runnable, Long l, int i) {
        this.a = runnable;
        this.b = l.longValue();
        this.c = i;
    }
}
