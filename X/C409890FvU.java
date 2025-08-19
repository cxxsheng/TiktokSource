package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409890FvU {
    public final float LIZ;
    public final Double LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C409890FvU) && Float.compare(this.LIZ, ((C409890FvU) obj).LIZ) == 0;
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordParams(volume=");
        sb.append(this.LIZ);
        sb.append(", dbRange=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409890FvU(float f, Double d) {
        this.LIZ = f;
        this.LIZIZ = d;
    }
}
