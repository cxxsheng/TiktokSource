package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1221780hn3 {
    public final String LIZ = "search_order_center_video_ecom_inflow_half_screen";
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1221780hn3)) {
            return false;
        }
        C1221780hn3 c1221780hn3 = (C1221780hn3) obj;
        return Intrinsics.areEqual(this.LIZ, c1221780hn3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1221780hn3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1221780hn3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1221780hn3.LIZLLL) && Intrinsics.areEqual(this.LJ, c1221780hn3.LJ) && Intrinsics.areEqual(this.LJFF, c1221780hn3.LJFF) && Intrinsics.areEqual(this.LJI, c1221780hn3.LJI) && Intrinsics.areEqual(this.LJII, c1221780hn3.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1221780hn3.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchContextData(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", authorId=");
        sb.append(this.LIZIZ);
        sb.append(", ecomSceneId=");
        sb.append(this.LIZJ);
        sb.append(", previousPage=");
        sb.append(this.LIZLLL);
        sb.append(", enterFromSecond=");
        sb.append(this.LJ);
        sb.append(", enterMethod=");
        sb.append(this.LJFF);
        sb.append(", productId=");
        sb.append(this.LJI);
        sb.append(", aid=");
        sb.append(this.LJII);
        sb.append(", sourceBtmToken=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1221780hn3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
    }
}
