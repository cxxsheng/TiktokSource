package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Eag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371510Eag {
    public static final long LIZIZ = C371460Eab.LIZ(0.0f, 0.0f);
    public static final /* synthetic */ int LIZJ = 0;
    public final long LIZ;

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return LJFF(this.LIZ);
    }

    public static final float LIZIZ(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float LIZJ(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C371510Eag) || j != ((C371510Eag) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static String LJFF(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(LIZIZ(j));
        sb.append(", ");
        sb.append(LIZJ(j));
        sb.append(") px/sec");
        return StringBuilderCache.release(sb);
    }

    public static final long LIZLLL(long j, long j2) {
        return C371460Eab.LIZ(LIZIZ(j) - LIZIZ(j2), LIZJ(j) - LIZJ(j2));
    }

    public static final long LJ(long j, long j2) {
        return C371460Eab.LIZ(LIZIZ(j) + LIZIZ(j2), LIZJ(j) + LIZJ(j2));
    }

    public static long LIZ(long j, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = LIZIZ(j);
        }
        if ((i & 2) != 0) {
            f2 = LIZJ(j);
        }
        return C371460Eab.LIZ(f, f2);
    }
}
