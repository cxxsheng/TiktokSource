package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wS9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1785420wS9 {
    public final long LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public Integer LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1785420wS9)) {
            return false;
        }
        C1785420wS9 c1785420wS9 = (C1785420wS9) obj;
        return this.LIZ == c1785420wS9.LIZ && Intrinsics.areEqual(this.LIZIZ, c1785420wS9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1785420wS9.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1785420wS9.LIZLLL) && Intrinsics.areEqual(this.LJ, c1785420wS9.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopMarqueeCloseEntity(id=");
        sb.append(this.LIZ);
        sb.append(", userId=");
        sb.append(this.LIZIZ);
        sb.append(", secShopId=");
        sb.append(this.LIZJ);
        sb.append(", date=");
        sb.append(this.LIZLLL);
        sb.append(", closeTimes=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1785420wS9(String str, Integer num, long j, String str2, String str3) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num;
    }
}
