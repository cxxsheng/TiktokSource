package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F47, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F47 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final long LIZ;

    public static final boolean LIZ(long j, long j2) {
        return j == j2;
    }

    public static final int LIZIZ(long j) {
        return (int) (j & 4294967295L);
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        return LIZJ(this.LIZ);
    }

    public /* synthetic */ C0F47(long j) {
        this.LIZ = j;
    }

    public static String LIZJ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((int) (j >> 32));
        sb.append(" x ");
        sb.append(LIZIZ(j));
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C0F47) || j != ((C0F47) obj).LIZ) {
            return false;
        }
        return true;
    }
}
