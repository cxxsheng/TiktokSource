package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Rqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712680Rqh {
    public float LIZ;
    public final Double LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C712680Rqh) && Float.compare(this.LIZ, ((C712680Rqh) obj).LIZ) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(volume=");
        sb.append(this.LIZ);
        sb.append(", dbRange=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C712680Rqh(float f) {
        this.LIZ = f;
    }

    public C712680Rqh(float f, Double d) {
        this(f);
        this.LIZIZ = d;
    }
}
