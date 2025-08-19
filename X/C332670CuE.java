package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CuE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332670CuE {

    @SerializedName("sku_from")
    public final String LIZ;

    @SerializedName("is_groupbuying")
    public final Boolean LIZIZ;

    @SerializedName("is_custombuying")
    public final Boolean LIZJ;

    @SerializedName("scroll_to_installment")
    public final Boolean LIZLLL;

    @SerializedName("term_count")
    public final Integer LJ;

    @SerializedName("default_spec_ids")
    public final List<String> LJFF;

    @SerializedName("ultimate_buy_ab")
    public final Integer LJI;

    @SerializedName("force_yata_sku")
    public final Integer LJII;

    @SerializedName("biz_identifier")
    public final String LJIIIIZZ;

    @SerializedName("track_extra")
    public final Map<String, Object> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C332670CuE)) {
            return false;
        }
        C332670CuE c332670CuE = (C332670CuE) obj;
        return Intrinsics.areEqual(this.LIZ, c332670CuE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c332670CuE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c332670CuE.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c332670CuE.LIZLLL) && Intrinsics.areEqual(this.LJ, c332670CuE.LJ) && Intrinsics.areEqual(this.LJFF, c332670CuE.LJFF) && Intrinsics.areEqual(this.LJI, c332670CuE.LJI) && Intrinsics.areEqual(this.LJII, c332670CuE.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c332670CuE.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c332670CuE.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.LJFF;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, Object> map = this.LJIIIZ;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenSkuExtra(skuFrom=");
        sb.append(this.LIZ);
        sb.append(", isGroupBuying=");
        sb.append(this.LIZIZ);
        sb.append(", isCustomBuying=");
        sb.append(this.LIZJ);
        sb.append(", scrollToInstallment=");
        sb.append(this.LIZLLL);
        sb.append(", termCount=");
        sb.append(this.LJ);
        sb.append(", defaultSpecIDs=");
        sb.append(this.LJFF);
        sb.append(", ultimateBuyAB=");
        sb.append(this.LJI);
        sb.append(", forceYataSku=");
        sb.append(this.LJII);
        sb.append(", bizIdentifier=");
        sb.append(this.LJIIIIZZ);
        sb.append(", trackExtra=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LIZIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LJII;
    }

    public final Boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final Integer LJFF() {
        return this.LJ;
    }

    public final Map<String, Object> LJI() {
        return this.LJIIIZ;
    }

    public final Integer LJII() {
        return this.LJI;
    }

    public final Boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public final Boolean LJIIIZ() {
        return this.LIZIZ;
    }

    public C332670CuE() {
        this(null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null, null, null, 0, null, null);
    }

    public C332670CuE(String str, Boolean bool, Boolean bool2, Boolean bool3, Integer num, List<String> list, Integer num2, Integer num3, String str2, Map<String, ? extends Object> map) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = bool3;
        this.LJ = num;
        this.LJFF = list;
        this.LJI = num2;
        this.LJII = num3;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = map;
    }
}
