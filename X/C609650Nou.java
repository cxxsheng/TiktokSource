package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.AuthorReputationDTO;
import com.bytedance.android.ec.window.base.common.floatelement.WindowCartEntryConfig;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609650Nou {

    @SerializedName("avatar_medium_background_rgb")
    public final String LIZ;

    @SerializedName("user_id")
    public final String LIZIZ;

    @SerializedName("sec_author_id")
    public final String LIZJ;

    @SerializedName("nick_name")
    public final String LIZLLL;

    @SerializedName("avatar_medium")
    public final ECUrlModel LJ;

    @SerializedName("reputation")
    public final AuthorReputationDTO LJFF;

    @SerializedName("cover_url")
    public final ECUrlModel LJI;

    @SerializedName("cover_background_rgb")
    public final String LJII;

    @SerializedName("order_url")
    public final String LJIIIIZZ;

    @SerializedName("window_guide_text")
    public final String LJIIIZ;

    @SerializedName("window_guide_icon")
    public final ECUrlModel LJIIJ;

    @SerializedName("store_url")
    public final String LJIIJJI;

    @SerializedName("cart_entry_info")
    public WindowCartEntryConfig LJIIL;

    @SerializedName("follower_urls")
    public final List<ECUrlModel> LJIILIIL;

    @SerializedName("follower_order_count")
    public final String LJIILJJIL;

    @SerializedName("live_info")
    public final C601050Nb2 LJIILL;

    @SerializedName("fans_info")
    public final C609860NpF LJIILLIIL;

    @SerializedName("impression_words")
    public final List<C609830NpC> LJIIZILJ;

    @SerializedName("detail_url")
    public final String LJIJ;

    @SerializedName("bubble")
    public final List<C615890Nyy> LJIJI;

    @SerializedName("fans_num_for_buy")
    public final C609810NpA LJIJJ;

    @SerializedName("sales_num")
    public final C609810NpA LJIJJLI;

    @SerializedName("good_author_for_ecom")
    public final C609800Np9 LJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609650Nou)) {
            return false;
        }
        C609650Nou c609650Nou = (C609650Nou) obj;
        return Intrinsics.areEqual(this.LIZ, c609650Nou.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609650Nou.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c609650Nou.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c609650Nou.LIZLLL) && Intrinsics.areEqual(this.LJ, c609650Nou.LJ) && Intrinsics.areEqual(this.LJFF, c609650Nou.LJFF) && Intrinsics.areEqual(this.LJI, c609650Nou.LJI) && Intrinsics.areEqual(this.LJII, c609650Nou.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c609650Nou.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c609650Nou.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c609650Nou.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c609650Nou.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c609650Nou.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c609650Nou.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c609650Nou.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c609650Nou.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c609650Nou.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c609650Nou.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c609650Nou.LJIJ) && Intrinsics.areEqual(this.LJIJI, c609650Nou.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c609650Nou.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c609650Nou.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c609650Nou.LJIL);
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
        ECUrlModel eCUrlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        AuthorReputationDTO authorReputationDTO = this.LJFF;
        int iHashCode6 = (iHashCode5 + (authorReputationDTO == null ? 0 : authorReputationDTO.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        ECUrlModel eCUrlModel3 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (eCUrlModel3 == null ? 0 : eCUrlModel3.hashCode())) * 31;
        String str8 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        WindowCartEntryConfig windowCartEntryConfig = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (windowCartEntryConfig == null ? 0 : windowCartEntryConfig.hashCode())) * 31;
        List<ECUrlModel> list = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        String str9 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31;
        C601050Nb2 c601050Nb2 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (c601050Nb2 == null ? 0 : c601050Nb2.hashCode())) * 31;
        C609860NpF c609860NpF = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (c609860NpF == null ? 0 : c609860NpF.hashCode())) * 31;
        List<C609830NpC> list2 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str10 = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (str10 == null ? 0 : str10.hashCode())) * 31;
        List<C615890Nyy> list3 = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C609810NpA c609810NpA = this.LJIJJ;
        int iHashCode21 = (iHashCode20 + (c609810NpA == null ? 0 : c609810NpA.hashCode())) * 31;
        C609810NpA c609810NpA2 = this.LJIJJLI;
        int iHashCode22 = (iHashCode21 + (c609810NpA2 == null ? 0 : c609810NpA2.hashCode())) * 31;
        C609800Np9 c609800Np9 = this.LJIL;
        return iHashCode22 + (c609800Np9 != null ? c609800Np9.hashCode() : 0);
    }

    public final String toString() {
        return "WindowHeaderBaseInfoDTO(userAvatarMediumBackgroundRgbId=" + this.LIZ + ", userId=" + this.LIZIZ + ", secAuthorId=" + this.LIZJ + ", nickName=" + this.LIZLLL + ", avatarMedium=" + this.LJ + ", reputation=" + this.LJFF + ", backgroundImg=" + this.LJI + ", coverBackgroundRgb=" + this.LJII + ", orderUrl=" + this.LJIIIIZZ + ", shopGuideText=" + this.LJIIIZ + ", shopGuideIcon=" + this.LJIIJ + ", storeUrl=" + this.LJIIJJI + ", cartEntryConfig=" + this.LJIIL + ", followerUrls=" + this.LJIILIIL + ", followerOrderCount=" + this.LJIILJJIL + ", liveInfo=" + this.LJIILL + ", fansInfo=" + this.LJIILLIIL + ", impressionWords=" + this.LJIIZILJ + ", windowDetailUrl=" + this.LJIJ + ", bubble=" + this.LJIJI + ", fansNumForBuy=" + this.LJIJJ + ", salesNum=" + this.LJIJJLI + ", goodAuthorIcon=" + this.LJIL + ')';
    }

    public final ECUrlModel LIZ() {
        return this.LJ;
    }

    public final ECUrlModel LIZIZ() {
        return this.LJI;
    }

    public final List<C615890Nyy> LIZJ() {
        return this.LJIJI;
    }

    public final WindowCartEntryConfig LIZLLL() {
        return this.LJIIL;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final C609860NpF LJFF() {
        return this.LJIILLIIL;
    }

    public final List<C609830NpC> LJI() {
        return this.LJIIZILJ;
    }

    public final C601050Nb2 LJII() {
        return this.LJIILL;
    }

    public final String LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final String LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final AuthorReputationDTO LJIIJ() {
        return this.LJFF;
    }

    public final String LJIIJJI() {
        return this.LJIIIZ;
    }

    public final String LJIIL() {
        return this.LIZ;
    }

    public final String LJIILIIL() {
        return this.LJIJ;
    }

    public C609650Nou() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C609650Nou(String str, String str2, String str3, String str4, ECUrlModel eCUrlModel, AuthorReputationDTO authorReputationDTO, ECUrlModel eCUrlModel2, String str5, String str6, String str7, ECUrlModel eCUrlModel3, String str8, WindowCartEntryConfig windowCartEntryConfig, List<? extends ECUrlModel> list, String str9, C601050Nb2 c601050Nb2, C609860NpF c609860NpF, List<C609830NpC> list2, String str10, List<C615890Nyy> list3, C609810NpA c609810NpA, C609810NpA c609810NpA2, C609800Np9 c609800Np9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = eCUrlModel;
        this.LJFF = authorReputationDTO;
        this.LJI = eCUrlModel2;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = eCUrlModel3;
        this.LJIIJJI = str8;
        this.LJIIL = windowCartEntryConfig;
        this.LJIILIIL = list;
        this.LJIILJJIL = str9;
        this.LJIILL = c601050Nb2;
        this.LJIILLIIL = c609860NpF;
        this.LJIIZILJ = list2;
        this.LJIJ = str10;
        this.LJIJI = list3;
        this.LJIJJ = c609810NpA;
        this.LJIJJLI = c609810NpA2;
        this.LJIL = c609800Np9;
    }
}
