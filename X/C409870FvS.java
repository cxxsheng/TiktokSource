package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409870FvS {
    public final float LIZ;
    public final float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409870FvS)) {
            return false;
        }
        C409870FvS c409870FvS = (C409870FvS) obj;
        return Float.compare(this.LIZ, c409870FvS.LIZ) == 0 && Float.compare(this.LIZIZ, c409870FvS.LIZIZ) == 0;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateSeatlistOffsetExtraObject:{x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C409870FvS(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
