package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840050xsG {
    public final boolean LIZ = true;
    public final Integer LIZIZ;
    public final Boolean LIZJ;
    public final Boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840050xsG)) {
            return false;
        }
        C1840050xsG c1840050xsG = (C1840050xsG) obj;
        return this.LIZ == c1840050xsG.LIZ && Intrinsics.areEqual(this.LIZIZ, c1840050xsG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1840050xsG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1840050xsG.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Integer num = this.LIZIZ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZLLL;
        return iHashCode2 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchHeadListConfig(show=");
        sb.append(this.LIZ);
        sb.append(", headListMaxWidth=");
        sb.append(this.LIZIZ);
        sb.append(", isReverse=");
        sb.append(this.LIZJ);
        sb.append(", unSelectWhenClick=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1840050xsG(Integer num, Boolean bool, Boolean bool2) {
        this.LIZIZ = num;
        this.LIZJ = bool;
        this.LIZLLL = bool2;
    }
}
