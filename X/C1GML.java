package X;

/* renamed from: X.1GML, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GML {
    public static final C1GMK LIZ(long j) {
        boolean z;
        boolean z2;
        long j2 = 10000;
        long j3 = j % j2;
        long j4 = j / j2;
        long j5 = j4 % j2;
        long j6 = j4 / j2;
        long j7 = j6 % j2;
        long j8 = (j6 / j2) % j2;
        long j9 = 10;
        boolean z3 = true;
        if (j8 % j9 == 1) {
            z = true;
        } else {
            z = false;
        }
        long j10 = j8 / j9;
        if (j10 % j9 == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((j10 / j9) % j9 != 1) {
            z3 = false;
        }
        return new C1GMK(j7, j5, j3, z3, z2, z);
    }
}
