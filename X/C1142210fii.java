package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1142210fii {

    @SerializedName("style")
    public final Integer LIZ;

    @SerializedName("amount")
    public final Integer LIZIZ;

    @SerializedName("background_url")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C964290b5k LIZLLL;

    @SerializedName("top_text")
    public final String LJ;

    @SerializedName("below_num_text")
    public final String LJFF;

    @SerializedName("center_text")
    public final String LJI;

    @SerializedName("ecommerce_goods")
    public final List<C1142230fik> LJII;

    @SerializedName("button_text")
    public final String LJIIIIZZ;

    @SerializedName("ecommerce_confirm_url")
    public final String LJIIIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LJIIJ;

    @SerializedName("ad_platform")
    public final String LJIIJJI;

    @SerializedName("max_num")
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1142210fii)) {
            return false;
        }
        C1142210fii c1142210fii = (C1142210fii) obj;
        return Intrinsics.areEqual(this.LIZ, c1142210fii.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1142210fii.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1142210fii.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1142210fii.LIZLLL) && Intrinsics.areEqual(this.LJ, c1142210fii.LJ) && Intrinsics.areEqual(this.LJFF, c1142210fii.LJFF) && Intrinsics.areEqual(this.LJI, c1142210fii.LJI) && Intrinsics.areEqual(this.LJII, c1142210fii.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1142210fii.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1142210fii.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1142210fii.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1142210fii.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1142210fii.LJIIL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        C964290b5k c964290b5k = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c964290b5k == null ? 0 : c964290b5k.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<C1142230fik> list = this.LJII;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map<String, String> map = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        String str7 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIL;
        return iHashCode12 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "EcommerceInfo(style=" + this.LIZ + ", amount=" + this.LIZIZ + ", backgroundUrl=" + this.LIZJ + ", title=" + this.LIZLLL + ", topText=" + this.LJ + ", belowNumText=" + this.LJFF + ", centerText=" + this.LJI + ", ecommerceGoods=" + this.LJII + ", buttonText=" + this.LJIIIIZZ + ", ecommerceConfirmUrl=" + this.LJIIIZ + ", log_extra=" + this.LJIIJ + ", adPlatform=" + this.LJIIJJI + ", maxNum=" + this.LJIIL + ')';
    }

    public final String LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJIIIZ;
    }

    public final List<C1142230fik> LJI() {
        return this.LJII;
    }

    public final Map<String, String> LJII() {
        return this.LJIIJ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIL;
    }

    public final Integer LJIIIZ() {
        return this.LIZ;
    }

    public final C964290b5k LJIIJ() {
        return this.LIZLLL;
    }

    public final String LJIIJJI() {
        return this.LJ;
    }

    public C1142210fii() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, "20");
    }

    public C1142210fii(Integer num, Integer num2, String str, C964290b5k c964290b5k, String str2, String str3, String str4, List<C1142230fik> list, String str5, String str6, Map<String, String> map, String str7, String str8) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = c964290b5k;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = list;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = map;
        this.LJIIJJI = str7;
        this.LJIIL = str8;
    }
}
