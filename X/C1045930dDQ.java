package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dDQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045930dDQ {
    public final Long LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045930dDQ)) {
            return false;
        }
        C1045930dDQ c1045930dDQ = (C1045930dDQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1045930dDQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1045930dDQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1045930dDQ.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestMob(replyCommentTotal=");
        sb.append(this.LIZ);
        sb.append(", parentCommentIndex=");
        sb.append(this.LIZIZ);
        sb.append(", expandedCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1045930dDQ(Long l, Integer num, Integer num2) {
        this.LIZ = l;
        this.LIZIZ = num;
        this.LIZJ = num2;
    }
}
