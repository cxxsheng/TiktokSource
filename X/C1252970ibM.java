package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ibM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252970ibM {
    public long LIZ;
    public final long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"s_bg_ts\": ");
        sb.append(this.LIZIZ);
        sb.append(", \"e_bg_ts\": ");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1252970ibM(long j) {
        this.LIZIZ = j;
    }
}
