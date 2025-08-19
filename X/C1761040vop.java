package X;

import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1761040vop {
    public final float LIZ;
    public final CircleOptions LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1761040vop)) {
            return false;
        }
        C1761040vop c1761040vop = (C1761040vop) obj;
        return Float.compare(this.LIZ, c1761040vop.LIZ) == 0 && Intrinsics.areEqual(this.LIZIZ, c1761040vop.LIZIZ);
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.LIZ) * 31;
        CircleOptions circleOptions = this.LIZIZ;
        return iFloatToIntBits + (circleOptions == null ? 0 : circleOptions.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AvatarConfig(alpha=");
        sb.append(this.LIZ);
        sb.append(", circleOptions=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1761040vop() {
        this(-1.0f, null);
    }

    public C1761040vop(float f, CircleOptions circleOptions) {
        this.LIZ = f;
        this.LIZIZ = circleOptions;
    }
}
