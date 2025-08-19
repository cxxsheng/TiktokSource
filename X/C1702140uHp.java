package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0uHp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1702140uHp {
    public long LIZ;
    public int LIZIZ = 1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReFreshInfo(lastRefreshTime=");
        sb.append(this.LIZ);
        sb.append(", reFreshCount=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1702140uHp(long j) {
        this.LIZ = j;
    }
}
