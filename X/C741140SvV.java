package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741140SvV {
    public final float LIZ;
    public final float LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C741140SvV)) {
            return false;
        }
        C741140SvV c741140SvV = (C741140SvV) obj;
        return Float.compare(this.LIZ, c741140SvV.LIZ) == 0 && Float.compare(this.LIZIZ, c741140SvV.LIZIZ) == 0;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(',');
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final float LIZ(C741140SvV pos) {
        Intrinsics.checkNotNullParameter(pos, "pos");
        double d = 2;
        return (float) Math.sqrt(((float) Math.pow(this.LIZ - pos.LIZ, d)) + ((float) Math.pow(Math.abs(this.LIZIZ - pos.LIZIZ), d)));
    }

    public C741140SvV(float f, float f2) {
        this.LIZ = f;
        this.LIZIZ = f2;
    }
}
