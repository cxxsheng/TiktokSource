package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cNQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013690cNQ {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final Boolean LJFF;
    public final Boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1013690cNQ)) {
            return false;
        }
        C1013690cNQ c1013690cNQ = (C1013690cNQ) obj;
        return this.LIZ == c1013690cNQ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1013690cNQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1013690cNQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1013690cNQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1013690cNQ.LJ) && Intrinsics.areEqual(this.LJFF, c1013690cNQ.LJFF) && Intrinsics.areEqual(this.LJI, c1013690cNQ.LJI);
    }

    public final int hashCode() {
        int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        return iHashCode4 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgFeatureInfo(enable=");
        sb.append(this.LIZ);
        sb.append(", aid=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", duration=");
        sb.append(this.LJ);
        sb.append(", isLike=");
        sb.append(this.LJFF);
        sb.append(", isFavourite=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1013690cNQ(String str, Integer num, Boolean bool, Boolean bool2, int i) {
        this(true, str, "feed_tab_button", null, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : bool, (i & 64) != 0 ? null : bool2);
    }

    public C1013690cNQ(boolean z, String aid, String position, String str, Integer num, Boolean bool, Boolean bool2) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZ = z;
        this.LIZIZ = aid;
        this.LIZJ = position;
        this.LIZLLL = str;
        this.LJ = num;
        this.LJFF = bool;
        this.LJI = bool2;
    }
}
