package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Guz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2351781Guz {
    public final int LIZ;
    public final int LIZIZ;

    public final int hashCode() {
        return (this.LIZ * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2351781Guz.class != obj.getClass()) {
            return false;
        }
        C2351781Guz c2351781Guz = (C2351781Guz) obj;
        if (this.LIZIZ == c2351781Guz.LIZIZ && this.LIZ == c2351781Guz.LIZ) {
            return true;
        }
        return false;
    }

    public C2351781Guz(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
