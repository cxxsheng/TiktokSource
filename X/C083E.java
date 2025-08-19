package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083E, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083E {
    public final String LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C083E)) {
            return false;
        }
        C083E c083e = (C083E) obj;
        return Intrinsics.areEqual(this.LIZ, c083e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c083e.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorInfoShowEvent(id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C083E(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
