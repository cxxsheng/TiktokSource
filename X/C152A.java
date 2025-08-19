package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.152A, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C152A {
    public long LIZ;
    public long LIZIZ;

    public final boolean LIZ() {
        long j = this.LIZ;
        if (j > 0) {
            long j2 = this.LIZIZ;
            if (j2 > 0 && j2 >= j) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTime: ");
        sb.append(this.LIZ);
        sb.append(" endtime: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }
}
