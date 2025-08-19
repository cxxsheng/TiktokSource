package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Q55, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q55 {
    public final int LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Q55)) {
            return false;
        }
        C0Q55 c0q55 = (C0Q55) obj;
        return this.LIZ == c0q55.LIZ && this.LIZIZ == c0q55.LIZIZ;
    }

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Position[");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C0Q55(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
