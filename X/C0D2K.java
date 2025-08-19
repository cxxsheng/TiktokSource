package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D2K, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D2K {

    @SerializedName("author_id")
    public final String LIZ;

    @SerializedName("room_id")
    public final String LIZIZ;

    @SerializedName("item_id")
    public final String LIZJ;

    @SerializedName("creative_id")
    public final String LIZLLL;

    @SerializedName("cps_track")
    public final String LJ;

    @SerializedName("c_biz_combo")
    public final String LJFF;

    @SerializedName("buyin_track")
    public final String LJI;

    @SerializedName("product_detail_enter_from")
    public final String LJII;

    @SerializedName("entrance_info")
    public final String LJIIIIZZ;

    @SerializedName("ecom_scene_id")
    public final String LJIIIZ;

    @SerializedName("pd_track")
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D2K)) {
            return false;
        }
        C0D2K c0d2k = (C0D2K) obj;
        return Intrinsics.areEqual(this.LIZ, c0d2k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d2k.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0d2k.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0d2k.LIZLLL) && Intrinsics.areEqual(this.LJ, c0d2k.LJ) && Intrinsics.areEqual(this.LJFF, c0d2k.LJFF) && Intrinsics.areEqual(this.LJI, c0d2k.LJI) && Intrinsics.areEqual(this.LJII, c0d2k.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0d2k.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0d2k.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0d2k.LJIIJ);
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
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIJ;
        return iHashCode10 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        return O.C("ViewExtraInfo(authorId=", this.LIZ, ", roomId=", this.LIZIZ, ", itemId=", this.LIZJ, ", creativeId=", this.LIZLLL, ", cpsTrack=", this.LJ, ", cBizCombo=", this.LJFF, ", buyinTrack=", this.LJI, ", productDetailEnterFrom=", this.LJII, ", entranceInfo=", this.LJIIIIZZ, ", ecomSceneId=", this.LJIIIZ, ", footPrint=", this.LJIIJ, ')');
    }

    public C0D2K() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C0D2K(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = str10;
        this.LJIIJ = str11;
    }
}
