package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0ZPX, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZPX {
    public final boolean LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZPX)) {
            return false;
        }
        C0ZPX c0zpx = (C0ZPX) obj;
        return this.LIZ == c0zpx.LIZ && this.LIZIZ == c0zpx.LIZIZ;
    }

    public final int hashCode() {
        return ((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needMovePlayer4StatusBar = ");
        sb.append(this.LIZ);
        sb.append(", distance = ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C0ZPX(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
