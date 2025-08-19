package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409850FvQ {
    public final float LIZ = 20.0f;
    public final float LIZIZ = 20.0f;
    public final String LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409850FvQ)) {
            return false;
        }
        C409850FvQ c409850FvQ = (C409850FvQ) obj;
        return Float.compare(this.LIZ, c409850FvQ.LIZ) == 0 && Float.compare(this.LIZIZ, c409850FvQ.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c409850FvQ.LIZJ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31;
        String str = this.LIZJ;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadIcon(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
