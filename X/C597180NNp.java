package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597180NNp implements C090S {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C597180NNp)) {
            return false;
        }
        C597180NNp c597180NNp = (C597180NNp) obj;
        return Intrinsics.areEqual(this.LIZ, c597180NNp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c597180NNp.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopRefreshLayoutEvent(layoutType=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C597180NNp(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
