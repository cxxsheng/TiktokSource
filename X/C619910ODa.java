package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ODa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619910ODa {
    public final long LIZ;
    public final long LIZIZ;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C619910ODa) {
                C619910ODa c619910ODa = (C619910ODa) obj;
                if (this.LIZ != c619910ODa.LIZ || this.LIZIZ != c619910ODa.LIZIZ) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        return i + ((int) ((j2 >>> 32) ^ j2));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0ODZ.LIZ(this.LIZ));
        sb.append("ms (");
        sb.append(C0ODZ.LIZ(this.LIZIZ));
        sb.append("ns)");
        return StringBuilderCache.release(sb);
    }

    public C619910ODa(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
