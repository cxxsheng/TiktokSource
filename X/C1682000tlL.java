package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tlL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682000tlL {
    public final Boolean LIZ;
    public final Boolean LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1682000tlL)) {
            return false;
        }
        C1682000tlL c1682000tlL = (C1682000tlL) obj;
        return Intrinsics.areEqual(this.LIZ, c1682000tlL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1682000tlL.LIZIZ) && this.LIZJ == c1682000tlL.LIZJ;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return ((iHashCode + (bool2 != null ? bool2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Value(support=");
        sb.append(this.LIZ);
        sb.append(", hide=");
        sb.append(this.LIZIZ);
        sb.append(", offset=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1682000tlL(Boolean bool, int i, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = i;
    }
}
