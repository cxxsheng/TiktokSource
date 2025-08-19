package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269320AaF {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("id")
    public final String LIZJ;

    @SerializedName("title_pic_url")
    public final ECUrlModel LIZLLL;

    @SerializedName("title_promotion_pic_url")
    public final ECUrlModel LJ;

    @SerializedName("title_text_color")
    public final String LJFF;

    @SerializedName("title_promotion_text_color")
    public final String LJI;

    @SerializedName("list_page_url")
    public final String LJII;

    @SerializedName("rank")
    public final int LJIIIIZZ;

    @SerializedName("shoplist_header_settings")
    public final Map<String, Object> LJIIIZ;

    @SerializedName("log_extra")
    public final Map<String, String> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269320AaF)) {
            return false;
        }
        C269320AaF c269320AaF = (C269320AaF) obj;
        return Intrinsics.areEqual(this.LIZ, c269320AaF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c269320AaF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c269320AaF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c269320AaF.LIZLLL) && Intrinsics.areEqual(this.LJ, c269320AaF.LJ) && Intrinsics.areEqual(this.LJFF, c269320AaF.LJFF) && Intrinsics.areEqual(this.LJI, c269320AaF.LJI) && Intrinsics.areEqual(this.LJII, c269320AaF.LJII) && this.LJIIIIZZ == c269320AaF.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c269320AaF.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c269320AaF.LJIIJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        Map<String, Object> map = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJIIJ;
        return iHashCode9 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        return "ECShopListInfoModuleDTO(type=" + this.LIZ + ", name=" + this.LIZIZ + ", id=" + this.LIZJ + ", picUrl=" + this.LIZLLL + ", promotionPicUrl=" + this.LJ + ", textColor=" + this.LJFF + ", promotionTextColor=" + this.LJI + ", listPageUrl=" + this.LJII + ", rank=" + this.LJIIIIZZ + ", shopListHeaderSettings=" + this.LJIIIZ + ", logExtra=" + this.LJIIJ + ')';
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJIIJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final ECUrlModel LIZLLL() {
        return this.LIZLLL;
    }

    public final Map<String, Object> LJ() {
        return this.LJIIIZ;
    }

    public C269320AaF() {
        this(null, null, null, null, null, null, null, null, 0, null, null);
    }

    public C269320AaF(Integer num, String str, String str2, ECUrlModel eCUrlModel, ECUrlModel eCUrlModel2, String str3, String str4, String str5, int i, Map<String, Object> map, Map<String, String> map2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = eCUrlModel;
        this.LJ = eCUrlModel2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = i;
        this.LJIIIZ = map;
        this.LJIIJ = map2;
    }
}
