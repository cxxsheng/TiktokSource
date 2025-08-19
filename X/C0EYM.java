package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0EYM, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EYM {
    public static final long LIZIZ = C0EX3.LIZ(0.0f, 0.0f);
    public static final long LIZJ = C0EX3.LIZ(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final long LIZLLL = C0EX3.LIZ(Float.NaN, Float.NaN);
    public static final /* synthetic */ int LJ = 0;
    public final long LIZ;

    public static final boolean LIZIZ(long j, long j2) {
        return j == j2;
    }

    public static int LJFF(long j) {
        return (int) (j ^ (j >>> 32));
    }

    public final int hashCode() {
        return LJFF(this.LIZ);
    }

    public final String toString() {
        return LJIIIZ(this.LIZ);
    }

    public /* synthetic */ C0EYM(long j) {
        this.LIZ = j;
    }

    public static final float LIZJ(long j) {
        return (float) Math.sqrt((LIZLLL(j) * LIZLLL(j)) + (LJ(j) * LJ(j)));
    }

    public static final float LIZLLL(long j) {
        if (j != LIZLLL) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        "Offset is unspecified".toString();
        throw new IllegalStateException("Offset is unspecified");
    }

    public static final float LJ(long j) {
        if (j != LIZLLL) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        "Offset is unspecified".toString();
        throw new IllegalStateException("Offset is unspecified");
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C0EYM) || j != ((C0EYM) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static String LJIIIZ(long j) {
        if (j != LIZLLL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Offset(");
            sb.append(C372580EcP.LIZ(LIZLLL(j)));
            sb.append(", ");
            sb.append(C372580EcP.LIZ(LJ(j)));
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        return "Offset.Unspecified";
    }

    public static final long LJIIIIZZ(float f, long j) {
        return C0EX3.LIZ(LIZLLL(j) * f, LJ(j) * f);
    }

    public static long LIZ(long j, int i) {
        float fLIZLLL;
        float fLJ = 0.0f;
        if ((i & 1) != 0) {
            fLIZLLL = LIZLLL(j);
        } else {
            fLIZLLL = 0.0f;
        }
        if ((i & 2) != 0) {
            fLJ = LJ(j);
        }
        return C0EX3.LIZ(fLIZLLL, fLJ);
    }

    public static final long LJI(long j, long j2) {
        return C0EX3.LIZ(LIZLLL(j) - LIZLLL(j2), LJ(j) - LJ(j2));
    }

    public static final long LJII(long j, long j2) {
        return C0EX3.LIZ(LIZLLL(j) + LIZLLL(j2), LJ(j) + LJ(j2));
    }
}
