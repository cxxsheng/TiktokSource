package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fhO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141390fhO {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_err_info")
    public final C992903ng LIZIZ;

    @SerializedName("total_reward")
    public final Integer LIZJ;

    @SerializedName("task_status")
    public final Integer LIZLLL;

    @SerializedName("left_amount")
    public final Integer LJ;

    @SerializedName("is_guide")
    public final Boolean LJFF;

    @SerializedName("round_id")
    public final Integer LJI;

    @SerializedName("game_type")
    public final String LJII;

    @SerializedName("share_info")
    public final C1141410fhQ LJIIIIZZ;

    @SerializedName("invite_push")
    public final C993203nj LJIIIZ;

    @SerializedName("guide_info")
    public final C992903ng LJIIJ;

    @SerializedName("retain_popup")
    public final C992903ng LJIIJJI;

    @SerializedName("page_info")
    public final C992903ng LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1141390fhO)) {
            return false;
        }
        C1141390fhO c1141390fhO = (C1141390fhO) obj;
        return Intrinsics.areEqual(this.LIZ, c1141390fhO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1141390fhO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1141390fhO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1141390fhO.LIZLLL) && Intrinsics.areEqual(this.LJ, c1141390fhO.LJ) && Intrinsics.areEqual(this.LJFF, c1141390fhO.LJFF) && Intrinsics.areEqual(this.LJI, c1141390fhO.LJI) && Intrinsics.areEqual(this.LJII, c1141390fhO.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1141390fhO.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1141390fhO.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1141390fhO.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1141390fhO.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1141390fhO.LJIIL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C992903ng c992903ng = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c992903ng == null ? 0 : c992903ng.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num5 == null ? 0 : num5.hashCode())) * 31;
        String str = this.LJII;
        int iHashCode8 = (iHashCode7 + (str == null ? 0 : str.hashCode())) * 31;
        C1141410fhQ c1141410fhQ = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c1141410fhQ == null ? 0 : c1141410fhQ.hashCode())) * 31;
        C993203nj c993203nj = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c993203nj == null ? 0 : c993203nj.hashCode())) * 31;
        C992903ng c992903ng2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c992903ng2 == null ? 0 : c992903ng2.hashCode())) * 31;
        C992903ng c992903ng3 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (c992903ng3 == null ? 0 : c992903ng3.hashCode())) * 31;
        C992903ng c992903ng4 = this.LJIIL;
        return iHashCode12 + (c992903ng4 != null ? c992903ng4.hashCode() : 0);
    }

    public final String toString() {
        return "ShareFissionFeedPendantResponse(statusCode=" + this.LIZ + ", statusErrInfo=" + this.LIZIZ + ", totalReward=" + this.LIZJ + ", taskStatus=" + this.LIZLLL + ", leftAmount=" + this.LJ + ", isGuide=" + this.LJFF + ", roundId=" + this.LJI + ", gameType=" + this.LJII + ", shareInfo=" + this.LJIIIIZZ + ", invitePush=" + this.LJIIIZ + ", guideInfo=" + this.LJIIJ + ", retainPopup=" + this.LJIIJJI + ", pageInfo=" + this.LJIIL + ')';
    }

    public final String LIZ() {
        return this.LJII;
    }

    public final C992903ng LIZIZ() {
        return this.LJIIJ;
    }

    public final C993203nj LIZJ() {
        return this.LJIIIZ;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final C992903ng LJ() {
        return this.LJIIL;
    }

    public final C992903ng LJFF() {
        return this.LJIIJJI;
    }

    public final Integer LJI() {
        return this.LJI;
    }

    public final C1141410fhQ LJII() {
        return this.LJIIIIZZ;
    }

    public final C992903ng LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final Integer LJIIIZ() {
        return this.LIZJ;
    }

    public final Boolean LJIIJ() {
        return this.LJFF;
    }

    public final boolean LJIIJJI() {
        Integer num = this.LIZLLL;
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIILJJIL() {
        Integer num = this.LIZ;
        if (num != null && num.intValue() == 0) {
            return false;
        }
        return true;
    }

    public final boolean LJIILIIL() {
        Integer num = this.LIZLLL;
        if (num != null && num.intValue() == 0) {
            C1141410fhQ c1141410fhQ = this.LJIIIIZZ;
            if (c1141410fhQ == null || !Intrinsics.areEqual(c1141410fhQ.LIZLLL(), Boolean.TRUE)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C1141390fhO() {
        this(0, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1141390fhO(Integer num, C992903ng c992903ng, Integer num2, Integer num3, Integer num4, Boolean bool, Integer num5, String str, C1141410fhQ c1141410fhQ, C993203nj c993203nj, C992903ng c992903ng2, C992903ng c992903ng3, C992903ng c992903ng4) {
        this.LIZ = num;
        this.LIZIZ = c992903ng;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = bool;
        this.LJI = num5;
        this.LJII = str;
        this.LJIIIIZZ = c1141410fhQ;
        this.LJIIIZ = c993203nj;
        this.LJIIJ = c992903ng2;
        this.LJIIJJI = c992903ng3;
        this.LJIIL = c992903ng4;
    }
}
