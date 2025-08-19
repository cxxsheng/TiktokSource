package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.04Pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1134904Pg {
    public final long LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1134904Pg)) {
            return false;
        }
        C1134904Pg c1134904Pg = (C1134904Pg) obj;
        return this.LIZ == c1134904Pg.LIZ && this.LIZIZ == c1134904Pg.LIZIZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        return (((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomId: ");
        sb.append(this.LIZ);
        sb.append(", orientation: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1134904Pg(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
