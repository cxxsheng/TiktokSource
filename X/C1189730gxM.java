package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189730gxM {
    public final String LIZ;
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
        if (!(obj instanceof C1189730gxM)) {
            return false;
        }
        C1189730gxM c1189730gxM = (C1189730gxM) obj;
        return Intrinsics.areEqual(this.LIZ, c1189730gxM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1189730gxM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1189730gxM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1189730gxM.LIZLLL) && Intrinsics.areEqual(this.LJ, c1189730gxM.LJ) && Intrinsics.areEqual(this.LJFF, c1189730gxM.LJFF) && Intrinsics.areEqual(this.LJI, c1189730gxM.LJI) && Intrinsics.areEqual(this.LJII, c1189730gxM.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1189730gxM.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchRouteParams(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", spuId=");
        sb.append(this.LIZIZ);
        sb.append(", poiId=");
        sb.append(this.LIZJ);
        sb.append(", enterFromSecond=");
        sb.append(this.LIZLLL);
        sb.append(", hintWord=");
        sb.append(this.LJ);
        sb.append(", suggestWord=");
        sb.append(this.LJFF);
        sb.append(", lifeHomepageFreshType=");
        sb.append(this.LJI);
        sb.append(", saleChannel=");
        sb.append(this.LJII);
        sb.append(", extraMobParamsStr=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1189730gxM(String str, String str2, String enterFromSecond, String hintWord, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(enterFromSecond, "enterFromSecond");
        Intrinsics.checkNotNullParameter(hintWord, "hintWord");
        this.LIZ = "product_page";
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = enterFromSecond;
        this.LJ = hintWord;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
    }
}
