package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C387630F1q {
    public final long LIZ;

    public final int hashCode() {
        long j = this.LIZ;
        return (int) (j ^ (j >>> 32));
    }

    public final String toString() {
        long j = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GridItemSpan(packedValue=");
        sb.append(j);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C387630F1q(long j) {
        this.LIZ = j;
    }

    public final boolean equals(Object obj) {
        long j = this.LIZ;
        if (!(obj instanceof C387630F1q) || j != ((C387630F1q) obj).LIZ) {
            return false;
        }
        return true;
    }
}
