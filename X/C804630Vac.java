package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Vac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804630Vac {
    public static final /* synthetic */ int LIZIZ = 0;
    public final long LIZ;

    public static final boolean LIZ(long j) {
        return j > 0;
    }

    public static String LIZJ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimePoint(value=");
        sb.append(j);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        return LIZJ(this.LIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C804630Vac) || j != ((C804630Vac) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static final long LIZIZ(long j, long j2) {
        if (LIZ(j) && LIZ(j2)) {
            return j2 - j;
        }
        return -1L;
    }
}
