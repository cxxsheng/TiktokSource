package X;

/* renamed from: X.0FJm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392270FJm {
    public static final boolean LIZIZ(long j) {
        return ((int) (j & 4294967295L)) != 0;
    }

    public static final int LIZ(long j, long j2) {
        boolean zLIZIZ = LIZIZ(j);
        if (zLIZIZ != LIZIZ(j2)) {
            if (zLIZIZ) {
                return -1;
            }
            return 1;
        }
        return (int) Math.signum(Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32)));
    }
}
