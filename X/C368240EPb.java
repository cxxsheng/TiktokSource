package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C368240EPb {

    @SerializedName("score")
    public final String LIZ;

    @SerializedName("score_text")
    public final String LIZIZ;

    @SerializedName("score_content")
    public final String LIZJ;

    @SerializedName("style_info")
    public final String LIZLLL;

    @SerializedName("extra_info")
    public final String LJ;

    @SerializedName("score_icon_list")
    public final List<C414040G5f> LJFF;

    @SerializedName("score_icon_uri_map")
    public final List<C414050G5g> LJI;

    @SerializedName("rate_info")
    public final C0EPZ LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C368240EPb)) {
            return false;
        }
        C368240EPb c368240EPb = (C368240EPb) obj;
        return Intrinsics.areEqual(this.LIZ, c368240EPb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c368240EPb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c368240EPb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c368240EPb.LIZLLL) && Intrinsics.areEqual(this.LJ, c368240EPb.LJ) && Intrinsics.areEqual(this.LJFF, c368240EPb.LJFF) && Intrinsics.areEqual(this.LJI, c368240EPb.LJI) && Intrinsics.areEqual(this.LJII, c368240EPb.LJII);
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
        List<C414040G5f> list = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<C414050G5g> list2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        C0EPZ c0epz = this.LJII;
        return iHashCode7 + (c0epz != null ? c0epz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiScoreInfo(score=");
        sb.append(this.LIZ);
        sb.append(", scoreText=");
        sb.append(this.LIZIZ);
        sb.append(", scoreDesc=");
        sb.append(this.LIZJ);
        sb.append(", styleInfo=");
        sb.append(this.LIZLLL);
        sb.append(", extraInfo=");
        sb.append(this.LJ);
        sb.append(", scoreIconList=");
        sb.append(this.LJFF);
        sb.append(", scoreIconUriMap=");
        sb.append(this.LJI);
        sb.append(", rateInfo=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final List<C414040G5f> LIZJ() {
        return this.LJFF;
    }

    public final List<C414050G5g> LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C368240EPb() {
        this(null, null, null, null, null, null, null, null);
    }

    public C368240EPb(String str, String str2, String str3, String str4, String str5, List<C414040G5f> list, List<C414050G5g> list2, C0EPZ c0epz) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = list;
        this.LJI = list2;
        this.LJII = c0epz;
    }
}
