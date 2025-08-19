package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d7k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042410d7k {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final String LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1042410d7k)) {
            return false;
        }
        C1042410d7k c1042410d7k = (C1042410d7k) obj;
        return Intrinsics.areEqual(this.LIZ, c1042410d7k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1042410d7k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1042410d7k.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1042410d7k.LIZLLL) && Intrinsics.areEqual(this.LJ, c1042410d7k.LJ) && Intrinsics.areEqual(this.LJFF, c1042410d7k.LJFF) && Intrinsics.areEqual(this.LJI, c1042410d7k.LJI) && Intrinsics.areEqual(this.LJII, c1042410d7k.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1042410d7k.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        Long l = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num3 = this.LJIIIIZZ;
        return iHashCode7 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyButtonDisplayMobParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", cid=");
        sb.append(this.LIZIZ);
        sb.append(", aid=");
        sb.append(this.LIZJ);
        sb.append(", replyCommentTotal=");
        sb.append(this.LIZLLL);
        sb.append(", parentCommentIndex=");
        sb.append(this.LJ);
        sb.append(", expandedCount=");
        sb.append(this.LJFF);
        sb.append(", sortTags=");
        sb.append(this.LJI);
        sb.append(", labelText=");
        sb.append(this.LJII);
        sb.append(", labelType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1042410d7k(String str, String str2, String aid, Long l, Integer num, Integer num2, String str3, String str4, Integer num3) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = aid;
        this.LIZLLL = l;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = str3;
        this.LJII = str4;
        this.LJIIIIZZ = num3;
    }
}
