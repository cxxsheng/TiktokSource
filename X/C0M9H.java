package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0M9H, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M9H {
    public final int LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0M9H)) {
            return false;
        }
        C0M9H c0m9h = (C0M9H) obj;
        return this.LIZ == c0m9h.LIZ && this.LIZIZ == c0m9h.LIZIZ;
    }

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0M9H(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
