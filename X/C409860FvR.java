package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409860FvR {
    public final float LIZ = 12.0f;
    public final float LIZIZ = 12.0f;
    public final String LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409860FvR)) {
            return false;
        }
        C409860FvR c409860FvR = (C409860FvR) obj;
        return Float.compare(this.LIZ, c409860FvR.LIZ) == 0 && Float.compare(this.LIZIZ, c409860FvR.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c409860FvR.LIZJ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        String str = this.LIZJ;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TailIcon(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
