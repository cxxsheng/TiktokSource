package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026590ciE {

    @SerializedName("use_predict_product")
    public final Integer LIZ;

    @SerializedName("max_store_pro_num")
    public final Integer LIZIZ;

    @SerializedName("validity_time")
    public final Integer LIZJ;

    @SerializedName("threshold")
    public final Double LIZLLL;

    @SerializedName("force_insert")
    public final Integer LJ;

    @SerializedName("similar_recommend")
    public final Integer LJFF;

    @SerializedName("traffic_from")
    public final String LJI;

    @SerializedName("same_block_name")
    public final String LJII;

    @SerializedName("same_scene_id")
    public final String LJIIIIZZ;

    @SerializedName("tab_id")
    public final String LJIIIZ;

    @SerializedName("is_strongly_recommend")
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026590ciE)) {
            return false;
        }
        C1026590ciE c1026590ciE = (C1026590ciE) obj;
        return Intrinsics.areEqual(this.LIZ, c1026590ciE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026590ciE.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026590ciE.LIZJ) && Intrinsics.areEqual((Object) this.LIZLLL, (Object) c1026590ciE.LIZLLL) && Intrinsics.areEqual(this.LJ, c1026590ciE.LJ) && Intrinsics.areEqual(this.LJFF, c1026590ciE.LJFF) && Intrinsics.areEqual(this.LJI, c1026590ciE.LJI) && Intrinsics.areEqual(this.LJII, c1026590ciE.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1026590ciE.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1026590ciE.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1026590ciE.LJIIJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Double d = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str = this.LJI;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        return iHashCode10 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "PredictProductConfig(usePredictProduct=" + this.LIZ + ", maxStoreProNum=" + this.LIZIZ + ", validityTime=" + this.LIZJ + ", threshold=" + this.LIZLLL + ", forceInsert=" + this.LJ + ", similarRecommend=" + this.LJFF + ", trafficFrom=" + this.LJI + ", sameBlockName=" + this.LJII + ", sameSceneId=" + this.LJIIIIZZ + ", tabId=" + this.LJIIIZ + ", isStronglyRecommend=" + this.LJIIJ + ')';
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final Integer LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJIIIZ;
    }

    public final Double LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZ;
    }

    public final Integer LJIIIZ() {
        return this.LIZJ;
    }

    public final String LJIIJ() {
        return this.LJIIJ;
    }

    public C1026590ciE() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1026590ciE(Integer num, Integer num2, Integer num3, Double d, Integer num4, Integer num5, String str, String str2, String str3, String str4, String str5) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = d;
        this.LJ = num4;
        this.LJFF = num5;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
    }
}
