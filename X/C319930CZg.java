package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319930CZg {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319930CZg)) {
            return false;
        }
        C319930CZg c319930CZg = (C319930CZg) obj;
        return Intrinsics.areEqual(this.LIZ, c319930CZg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319930CZg.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComponentSize(type=");
        sb.append(this.LIZ);
        sb.append(", size=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319930CZg() {
        this(null, null);
    }

    public C319930CZg(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
