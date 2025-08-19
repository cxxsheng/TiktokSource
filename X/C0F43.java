package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.0F43, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F43 {
    public static final int[] LIZIZ;
    public static final int[] LIZJ;
    public static final int[] LIZLLL;
    public final long LIZ;

    public static final boolean LIZIZ(long j, long j2) {
        return j == j2;
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return LJIIJ(this.LIZ);
    }

    static {
        new C0F41();
        LIZIZ = new int[]{18, 20, 17, 15};
        LIZJ = new int[]{65535, 262143, 32767, 8191};
        LIZLLL = new int[]{32767, 8191, 65535, 262143};
    }

    public /* synthetic */ C0F43(long j) {
        this.LIZ = j;
    }

    public static final boolean LJ(long j) {
        if (LJI(j) == LJIIIIZZ(j)) {
            return true;
        }
        return false;
    }

    public static final boolean LJFF(long j) {
        if (LJII(j) == LJIIIZ(j)) {
            return true;
        }
        return false;
    }

    public static final int LJIIIIZZ(long j) {
        int i = (int) (3 & j);
        return ((int) (j >> LIZIZ[i])) & LIZLLL[i];
    }

    public static final int LJIIIZ(long j) {
        return ((int) (j >> 2)) & LIZJ[(int) (3 & j)];
    }

    public static final boolean LIZJ(long j) {
        int i = (int) (3 & j);
        if ((((int) (j >> (LIZIZ[i] + 31))) & LIZLLL[i]) != 0) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(long j) {
        if ((((int) (j >> 33)) & LIZJ[(int) (3 & j)]) != 0) {
            return true;
        }
        return false;
    }

    public static final int LJI(long j) {
        int i = (int) (3 & j);
        int i2 = ((int) (j >> (LIZIZ[i] + 31))) & LIZLLL[i];
        if (i2 == 0) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return i2 - 1;
    }

    public static final int LJII(long j) {
        int i = ((int) (j >> 33)) & LIZJ[(int) (3 & j)];
        if (i == 0) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return i - 1;
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C0F43) || j != ((C0F43) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static String LJIIJ(long j) {
        String strValueOf;
        int iLJII = LJII(j);
        String strValueOf2 = "Infinity";
        if (iLJII == Integer.MAX_VALUE) {
            strValueOf = "Infinity";
        } else {
            strValueOf = String.valueOf(iLJII);
        }
        int iLJI = LJI(j);
        if (iLJI != Integer.MAX_VALUE) {
            strValueOf2 = String.valueOf(iLJI);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Constraints(minWidth = ");
        sb.append(LJIIIZ(j));
        sb.append(", maxWidth = ");
        sb.append(strValueOf);
        sb.append(", minHeight = ");
        sb.append(LJIIIIZZ(j));
        sb.append(", maxHeight = ");
        sb.append(strValueOf2);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static long LIZ(long j, int i, int i2, int i3, int i4, int i5) {
        boolean z;
        if ((i5 & 1) != 0) {
            i = LJIIIZ(j);
        }
        if ((i5 & 2) != 0) {
            i2 = LJII(j);
        }
        if ((i5 & 4) != 0) {
            i3 = LJIIIIZZ(j);
        }
        if ((i5 & 8) != 0) {
            i4 = LJI(j);
        }
        if (i3 >= 0 && i >= 0) {
            if (i2 < i && i2 != Integer.MAX_VALUE) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                if (i4 < i3 && i4 != Integer.MAX_VALUE) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("maxHeight(");
                    sb.append(i4);
                    sb.append(") must be >= minHeight(");
                    sb.append(i3);
                    sb.append(')');
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalArgumentException(strRelease);
                }
                return C0F41.LIZIZ(i, i2, i3, i4);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("maxWidth(");
            sb2.append(i2);
            sb2.append(") must be >= minWidth(");
            sb2.append(i);
            sb2.append(')');
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalArgumentException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("minHeight(");
        sb3.append(i3);
        sb3.append(") and minWidth(");
        sb3.append(i);
        sb3.append(") must be >= 0");
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalArgumentException(strRelease3);
    }
}
