package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596030rWg implements C039O {
    public final long LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveGiftResource[");
        sb.append(this.LIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1596030rWg(long j) {
        this.LIZ = j;
    }
}
