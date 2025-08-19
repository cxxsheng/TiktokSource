package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0QzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C692560QzL {
    public final long LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MaxDurationChangeEvent{value=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C692560QzL(long j) {
        this.LIZ = j;
    }
}
