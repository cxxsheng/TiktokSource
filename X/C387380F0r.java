package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387380F0r {
    public static final long LIZIZ = C371070EZy.LIZ(0, 0);
    public static final /* synthetic */ int LIZJ = 0;
    public final long LIZ;

    public static final boolean LIZIZ(long j, long j2) {
        return j == j2;
    }

    public static final int LIZJ(long j) {
        return (int) (j & 4294967295L);
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return LIZLLL(this.LIZ);
    }

    public /* synthetic */ C387380F0r(long j) {
        this.LIZ = j;
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C387380F0r) || j != ((C387380F0r) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static String LIZLLL(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append((int) (j >> 32));
        sb.append(", ");
        sb.append(LIZJ(j));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static long LIZ(long j, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = (int) (j >> 32);
        }
        if ((i3 & 2) != 0) {
            i2 = LIZJ(j);
        }
        return C371070EZy.LIZ(i, i2);
    }
}
