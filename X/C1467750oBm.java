package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oBm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467750oBm {

    @SerializedName("game_id")
    public String LIZ;

    @SerializedName("game_name")
    public String LIZIZ;

    @SerializedName("game_icon")
    public String LIZJ;

    @SerializedName("game_type")
    public String LIZLLL;

    @SerializedName("task_id")
    public String LJ;

    @SerializedName("task_name")
    public String LJFF;

    @SerializedName("task_status")
    public Integer LJI;

    @SerializedName("schema")
    public String LJII;

    @SerializedName("is_has_task")
    public Boolean LJIIIIZZ;

    @SerializedName("is_change_task")
    public Boolean LJIIIZ;

    @SerializedName("origin_task_id")
    public String LJIIJ;

    @SerializedName("task_price")
    public Integer LJIIJJI;

    @SerializedName("bid_meta_tag")
    public String LJIIL;

    @SerializedName("cps_ratio")
    public Integer LJIILIIL;

    @SerializedName("bid_type")
    public Integer LJIILJJIL;
    public String LJIILL;
    public boolean LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1467750oBm)) {
            return false;
        }
        C1467750oBm c1467750oBm = (C1467750oBm) obj;
        return Intrinsics.areEqual(this.LIZ, c1467750oBm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1467750oBm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1467750oBm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1467750oBm.LIZLLL) && Intrinsics.areEqual(this.LJ, c1467750oBm.LJ) && Intrinsics.areEqual(this.LJFF, c1467750oBm.LJFF) && Intrinsics.areEqual(this.LJI, c1467750oBm.LJI) && Intrinsics.areEqual(this.LJII, c1467750oBm.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1467750oBm.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1467750oBm.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1467750oBm.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1467750oBm.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1467750oBm.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1467750oBm.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1467750oBm.LJIILJJIL);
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
        Integer num = this.LJI;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str8 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Integer num2 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str9 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num3 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIILJJIL;
        return iHashCode14 + (num4 != null ? num4.hashCode() : 0);
    }

    public final String toString() {
        return "MicroGameInfo(gameId=" + this.LIZ + ", gameName=" + this.LIZIZ + ", gameIcon=" + this.LIZJ + ", gameType=" + this.LIZLLL + ", taskId=" + this.LJ + ", taskName=" + this.LJFF + ", taskStatus=" + this.LJI + ", schema=" + this.LJII + ", hasTask=" + this.LJIIIIZZ + ", taskChange=" + this.LJIIIZ + ", originTaskId=" + this.LJIIJ + ", taskPrice=" + this.LJIIJJI + ", bidMetaTag=" + this.LJIIL + ", cpsRatio=" + this.LJIILIIL + ", bidType=" + this.LJIILJJIL + ')';
    }

    public C1467750oBm() {
        this("", "", "", "", "", "", -1, null, Boolean.TRUE, Boolean.FALSE, "", 1, "", 0, null);
    }

    public C1467750oBm(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, Boolean bool, Boolean bool2, String str8, Integer num2, String str9, Integer num3, Integer num4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = num;
        this.LJII = str7;
        this.LJIIIIZZ = bool;
        this.LJIIIZ = bool2;
        this.LJIIJ = str8;
        this.LJIIJJI = num2;
        this.LJIIL = str9;
        this.LJIILIIL = num3;
        this.LJIILJJIL = num4;
        this.LJIILL = "";
    }
}
