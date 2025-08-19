package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Zu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C918630Zu6 {
    public final long LIZ;
    public final long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" -> ");
        sb.append(this.LIZIZ);
        sb.append(", len=");
        sb.append(this.LIZIZ - this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C918630Zu6(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
