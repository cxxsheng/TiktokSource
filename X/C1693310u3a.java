package X;

/* renamed from: X.0u3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693310u3a {
    public final boolean LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1693310u3a() {
        long j = 0;
        this(j, j, 15);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1693310u3a(long j, long j2, int i) {
        boolean z;
        boolean z2;
        long j3 = j2;
        long j4 = j;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        j4 = (i & 2) != 0 ? 30000L : j4;
        j3 = (i & 4) != 0 ? 30000L : j3;
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this(z, j4, j3, z2);
    }

    public C1693310u3a(boolean z, long j, long j2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = z2;
    }
}
