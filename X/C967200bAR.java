package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967200bAR {
    public final String LIZ;
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967200bAR)) {
            return false;
        }
        C967200bAR c967200bAR = (C967200bAR) obj;
        return Intrinsics.areEqual(this.LIZ, c967200bAR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967200bAR.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarrageAction(type=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C967200bAR(String type, Object obj) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = obj;
    }
}
