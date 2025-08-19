package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Q56, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q56 {
    public final int LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Q56)) {
            return false;
        }
        C0Q56 c0q56 = (C0Q56) obj;
        return this.LIZ == c0q56.LIZ && this.LIZIZ == c0q56.LIZIZ;
    }

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Size[");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C0Q56(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
