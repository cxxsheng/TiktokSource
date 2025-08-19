package X;

/* renamed from: X.1HAR, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HAR {
    public final long LIZ;
    public final C1H48 LIZIZ;
    public final long LIZJ;

    public final String toString() {
        return String.format("TimedAction(time = %d, action = %s)", Long.valueOf(this.LIZ), this.LIZIZ.toString());
    }

    public C1HAR(long j, C1H48 c1h48) {
        long j2 = C1HAQ.b;
        C1HAQ.b = 1 + j2;
        this.LIZJ = j2;
        this.LIZ = j;
        this.LIZIZ = c1h48;
    }
}
