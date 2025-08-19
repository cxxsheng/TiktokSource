package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609680Nox {

    @SerializedName("nick_name")
    public final String LIZ;

    @SerializedName("avatar_medium")
    public final ECUrlModel LIZIZ;

    @SerializedName("follower_order_count")
    public final String LIZJ;

    @SerializedName("rank_info")
    public final C609790Np8 LIZLLL;

    @SerializedName("reputation")
    public final AuthorReputationDTO LJ;

    @SerializedName("level_info")
    public final C609780Np7 LJFF;

    @SerializedName("fans_info")
    public final C609860NpF LJI;

    @SerializedName("new_reputation_style")
    public Boolean LJII;

    @SerializedName("follow_button_bubble")
    public ECUrlModel LJIIIIZZ;

    @SerializedName("follow_status")
    public final Integer LJIIIZ;

    @SerializedName("guide_info")
    public List<C609810NpA> LJIIJ;

    @SerializedName("author_guide_info_top")
    public List<AnonymousClass0303> LJIIJJI;

    @SerializedName("author_guide_info_bottom")
    public List<AnonymousClass0303> LJIIL;

    @SerializedName("author_name_icon")
    public final C609800Np9 LJIILIIL;

    @SerializedName("good_author_for_ecom")
    public final C609800Np9 LJIILJJIL;

    @SerializedName("fans_redpack_apply_bubble")
    public ECUrlModel LJIILL;

    @SerializedName("fans_amount_des")
    public final String LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609680Nox)) {
            return false;
        }
        C609680Nox c609680Nox = (C609680Nox) obj;
        return Intrinsics.areEqual(this.LIZ, c609680Nox.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609680Nox.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c609680Nox.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c609680Nox.LIZLLL) && Intrinsics.areEqual(this.LJ, c609680Nox.LJ) && Intrinsics.areEqual(this.LJFF, c609680Nox.LJFF) && Intrinsics.areEqual(this.LJI, c609680Nox.LJI) && Intrinsics.areEqual(this.LJII, c609680Nox.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c609680Nox.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c609680Nox.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c609680Nox.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c609680Nox.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c609680Nox.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c609680Nox.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c609680Nox.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c609680Nox.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c609680Nox.LJIILLIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C609790Np8 c609790Np8 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c609790Np8 == null ? 0 : c609790Np8.hashCode())) * 31;
        AuthorReputationDTO authorReputationDTO = this.LJ;
        int iHashCode5 = (iHashCode4 + (authorReputationDTO == null ? 0 : authorReputationDTO.hashCode())) * 31;
        C609780Np7 c609780Np7 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c609780Np7 == null ? 0 : c609780Np7.hashCode())) * 31;
        C609860NpF c609860NpF = this.LJI;
        int iHashCode7 = (iHashCode6 + (c609860NpF == null ? 0 : c609860NpF.hashCode())) * 31;
        Boolean bool = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        List<C609810NpA> list = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (list == null ? 0 : list.hashCode())) * 31;
        List<AnonymousClass0303> list2 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<AnonymousClass0303> list3 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C609800Np9 c609800Np9 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (c609800Np9 == null ? 0 : c609800Np9.hashCode())) * 31;
        C609800Np9 c609800Np92 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (c609800Np92 == null ? 0 : c609800Np92.hashCode())) * 31;
        ECUrlModel eCUrlModel3 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (eCUrlModel3 == null ? 0 : eCUrlModel3.hashCode())) * 31;
        String str3 = this.LJIILLIIL;
        return iHashCode16 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        return "WindowHeaderAuthorInfoDTO(nickName=" + this.LIZ + ", avatarMedium=" + this.LIZIZ + ", followerOrderCount=" + this.LIZJ + ", rankInfo=" + this.LIZLLL + ", reputation=" + this.LJ + ", levelInfo=" + this.LJFF + ", fansInfo=" + this.LJI + ", newReputationStyle=" + this.LJII + ", followButtonBubble=" + this.LJIIIIZZ + ", followStatus=" + this.LJIIIZ + ", guideInfo=" + this.LJIIJ + ", guideInfoTop=" + this.LJIIJJI + ", guideInfoBottom=" + this.LJIIL + ", authorNameIcon=" + this.LJIILIIL + ", goodAuthorIcon=" + this.LJIILJJIL + ", fansRedPackBubble=" + this.LJIILL + ", fansAmountDes=" + this.LJIILLIIL + ')';
    }

    public final C609800Np9 LIZ() {
        return this.LJIILIIL;
    }

    public final ECUrlModel LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJIILLIIL;
    }

    public final C609860NpF LIZLLL() {
        return this.LJI;
    }

    public final ECUrlModel LJ() {
        return this.LJIILL;
    }

    public final ECUrlModel LJFF() {
        return this.LJIIIIZZ;
    }

    public final Integer LJI() {
        return this.LJIIIZ;
    }

    public final C609800Np9 LJII() {
        return this.LJIILJJIL;
    }

    public final List<C609810NpA> LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final List<AnonymousClass0303> LJIIIZ() {
        return this.LJIIL;
    }

    public final List<AnonymousClass0303> LJIIJ() {
        return this.LJIIJJI;
    }

    public final C609780Np7 LJIIJJI() {
        return this.LJFF;
    }

    public final C609790Np8 LJIIL() {
        return this.LIZLLL;
    }

    public final AuthorReputationDTO LJIILIIL() {
        return this.LJ;
    }

    public C609680Nox() {
        this(null, null, null, null, null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, null, null);
    }

    public C609680Nox(String str, ECUrlModel eCUrlModel, String str2, C609790Np8 c609790Np8, AuthorReputationDTO authorReputationDTO, C609780Np7 c609780Np7, C609860NpF c609860NpF, Boolean bool, ECUrlModel eCUrlModel2, Integer num, List<C609810NpA> list, List<AnonymousClass0303> list2, List<AnonymousClass0303> list3, C609800Np9 c609800Np9, C609800Np9 c609800Np92, ECUrlModel eCUrlModel3, String str3) {
        this.LIZ = str;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = str2;
        this.LIZLLL = c609790Np8;
        this.LJ = authorReputationDTO;
        this.LJFF = c609780Np7;
        this.LJI = c609860NpF;
        this.LJII = bool;
        this.LJIIIIZZ = eCUrlModel2;
        this.LJIIIZ = num;
        this.LJIIJ = list;
        this.LJIIJJI = list2;
        this.LJIIL = list3;
        this.LJIILIIL = c609800Np9;
        this.LJIILJJIL = c609800Np92;
        this.LJIILL = eCUrlModel3;
        this.LJIILLIIL = str3;
    }
}
