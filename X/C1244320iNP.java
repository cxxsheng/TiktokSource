package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0iNP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244320iNP {
    public long LIZ;
    public long LIZIZ;

    public final long LIZ() {
        long j = this.LIZIZ - this.LIZ;
        if (j < 0) {
            return 0L;
        }
        return j;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeAnchorBean(startTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(",costTime=");
        sb.append(LIZ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
