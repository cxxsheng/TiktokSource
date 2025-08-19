package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08dU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2203708dU<T> {
    public final T LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2203708dU)) {
            return false;
        }
        C2203708dU c2203708dU = (C2203708dU) obj;
        return Intrinsics.areEqual(this.LIZ, c2203708dU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2203708dU.LIZIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenShareActionModel(res=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2203708dU() {
        this(null, null);
    }

    public C2203708dU(T t2, Integer num) {
        this.LIZ = t2;
        this.LIZIZ = num;
    }
}
