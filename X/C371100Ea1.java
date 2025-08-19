package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Ea1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371100Ea1 {
    public final long LIZ;

    public static final boolean LIZ(long j, long j2) {
        return j == j2;
    }

    public static String LIZIZ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PointerId(value=");
        sb.append(j);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return LIZIZ(this.LIZ);
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C371100Ea1) || j != ((C371100Ea1) obj).LIZ) {
            return false;
        }
        return true;
    }
}
