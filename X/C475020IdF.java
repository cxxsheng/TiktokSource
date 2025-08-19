package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0IdF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C475020IdF {
    public final float LIZ;
    public final float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C475020IdF)) {
            return false;
        }
        C475020IdF c475020IdF = (C475020IdF) obj;
        return Float.compare(this.LIZ, c475020IdF.LIZ) == 0 && Float.compare(this.LIZIZ, c475020IdF.LIZIZ) == 0;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ);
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

    public C475020IdF(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
