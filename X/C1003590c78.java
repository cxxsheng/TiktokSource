package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c78, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003590c78 {

    @SerializedName("dig_times")
    public final int LIZ;

    @SerializedName("favorite_times")
    public final int LIZIZ;

    @SerializedName("click_poi_times")
    public final int LIZJ;

    @SerializedName("favorite_poi_times")
    public final int LIZLLL;

    @SerializedName("has_life_deal_times")
    public final int LJ;

    @SerializedName("favorite_goods_times")
    public final int LJFF;

    @SerializedName("life_video_finish_times")
    public final int LJI;

    @SerializedName("has_life_deal_text")
    public final String LJII;

    @SerializedName("favorite_poi_text")
    public final String LJIIIIZZ;

    @SerializedName("favorite_goods_text")
    public final String LJIIIZ;

    @SerializedName("favorite_item_category_default")
    public final String LJIIJ;

    @SerializedName("groupon_has_life_deal_text")
    public final String LJIIJJI;

    @SerializedName("groupon_favorite_poi_text")
    public final String LJIIL;

    @SerializedName("groupon_favorite_goods_text")
    public final String LJIILIIL;

    @SerializedName("groupon_favorite_item_category_default")
    public final String LJIILJJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1003590c78)) {
            return false;
        }
        C1003590c78 c1003590c78 = (C1003590c78) obj;
        return this.LIZ == c1003590c78.LIZ && this.LIZIZ == c1003590c78.LIZIZ && this.LIZJ == c1003590c78.LIZJ && this.LIZLLL == c1003590c78.LIZLLL && this.LJ == c1003590c78.LJ && this.LJFF == c1003590c78.LJFF && this.LJI == c1003590c78.LJI && Intrinsics.areEqual(this.LJII, c1003590c78.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1003590c78.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1003590c78.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1003590c78.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1003590c78.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1003590c78.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1003590c78.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1003590c78.LJIILJJIL);
    }

    public final int hashCode() {
        int i = ((((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        String str = this.LJII;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIL;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILIIL;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIILJJIL;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return O.C("NearbySnackBarConfig(digTimes=", Integer.valueOf(this.LIZ), ", favoriteTimes=", Integer.valueOf(this.LIZIZ), ", clickPoiTimes=", Integer.valueOf(this.LIZJ), ", favoritePoiTimes=", Integer.valueOf(this.LIZLLL), ", hasLifeDealTimes=", Integer.valueOf(this.LJ), ", favoriteGoodTimes=", Integer.valueOf(this.LJFF), ", lifeVideoFinishTimes=", Integer.valueOf(this.LJI), ", hasLifeDealText=", this.LJII, ", favoritePoiText=", this.LJIIIIZZ, ", favoriteGoodsText=", this.LJIIIZ, ", FavoriteItemCategoryDefault=", this.LJIIJ, ", grouponHasLifeDealText=", this.LJIIJJI, ", grouponFavoritePoiText=", this.LJIIL, ", grouponFavoriteGoodsText=", this.LJIILIIL, ", grouponFavoriteItemCategoryDefault=", this.LJIILJJIL, ')');
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final String LJIIIZ() {
        return this.LJIILJJIL;
    }

    public final String LJIIJ() {
        return this.LJIIL;
    }

    public final String LJIIJJI() {
        return this.LJIIJJI;
    }

    public final String LJIIL() {
        return this.LJII;
    }

    public final int LJIILIIL() {
        return this.LJ;
    }

    public final int LJIILJJIL() {
        return this.LJI;
    }

    public C1003590c78() {
        this(1, 1, 1, 1, 1, 1, 3, "将%s频道前移，查单更方便", "将%s频道前移，方便看已收藏店铺", "将%s频道前移，方便看已收藏商品", "将%s频道前移，方便找更多团购", "将团购频道前移，查单更方便", "将团购频道前移，方便看已收藏店铺", "将团购频道前移，方便看已收藏商品", "将团购频道前移，方便找更多优惠");
    }

    public C1003590c78(int i, int i2, int i3, int i4, int i5, int i6, int i7, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
        this.LJIIL = str6;
        this.LJIILIIL = str7;
        this.LJIILJJIL = str8;
    }
}
