package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ezf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387000Ezf {
    public static final long LIZIZ = C386410Eyi.LIZ(0.0f, 0.0f);
    public static final long LIZJ = C386410Eyi.LIZ(Float.NaN, Float.NaN);
    public static final /* synthetic */ int LIZLLL = 0;
    public final long LIZ;

    public static final boolean LIZ(long j, long j2) {
        return j == j2;
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return LJFF(this.LIZ);
    }

    public /* synthetic */ C387000Ezf(long j) {
        this.LIZ = j;
    }

    public static final float LIZIZ(long j) {
        if (j != LIZJ) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        "Size is unspecified".toString();
        throw new IllegalStateException("Size is unspecified");
    }

    public static final float LIZJ(long j) {
        return Math.min(Math.abs(LIZLLL(j)), Math.abs(LIZIZ(j)));
    }

    public static final float LIZLLL(long j) {
        if (j != LIZJ) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        "Size is unspecified".toString();
        throw new IllegalStateException("Size is unspecified");
    }

    public static final boolean LJ(long j) {
        if (LIZLLL(j) > 0.0f && LIZIZ(j) > 0.0f) {
            return false;
        }
        return true;
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C387000Ezf) || j != ((C387000Ezf) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static String LJFF(long j) {
        if (j != LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Size(");
            sb.append(C372580EcP.LIZ(LIZLLL(j)));
            sb.append(", ");
            sb.append(C372580EcP.LIZ(LIZIZ(j)));
            sb.append(')');
            return StringBuilderCache.release(sb);
        }
        return "Size.Unspecified";
    }
}
