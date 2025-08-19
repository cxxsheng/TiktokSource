package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0724, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0724 {
    public final long LIZ;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPos = ");
        sb.append(this.LIZ);
        sb.append(", startType = ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass0724(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
