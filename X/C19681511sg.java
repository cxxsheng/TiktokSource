package X;

import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19681511sg {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("online_time")
    public final String LIZJ;

    @SerializedName("icon")
    public final String LIZLLL;

    @SerializedName("tags")
    public final List<String> LJ;

    @SerializedName("age_limit")
    public final String LJFF;

    @SerializedName("introduction")
    public final String LJI;

    @SerializedName("game_union_type")
    public final Long LJII;

    @SerializedName("game_stage")
    public final Long LJIIIIZZ;

    @SerializedName("game_access_type")
    public final Long LJIIIZ;

    @SerializedName("game_platform")
    public final Long LJIIJ;

    @SerializedName("company")
    public final String LJIIJJI;

    @SerializedName("publisher")
    public final String LJIIL;

    @SerializedName("android_version")
    public final String LJIILIIL;

    @SerializedName("android_package_size")
    public String LJIILJJIL;

    @SerializedName("increment_package_size")
    public String LJIILL;

    @SerializedName("android_package_name")
    public final String LJIILLIIL;

    @SerializedName("android_authorization_url")
    public final String LJIIZILJ;

    @SerializedName("android_privacy_url")
    public final String LJIJ;

    @SerializedName("game_icon")
    public final GameImageBundler LJIJI;

    @SerializedName("game_status_int")
    public final Integer LJIJJ;

    @SerializedName("game_status_img")
    public final ImageModel LJIJJLI;

    @SerializedName("game_status_img_white")
    public final ImageModel LJIL;

    @SerializedName("short_additional_desc")
    public final String LJJ;

    @SerializedName("additional_desc_list")
    public final List<String> LJJI;

    @SerializedName("game_platform_v2")
    public final Long LJJIFFI;

    @SerializedName("omni_cooperation_type")
    public final Integer LJJII;

    @SerializedName("official_account_info")
    public final C19682411sp LJJIII;

    @SerializedName("publish_stage")
    public final Integer LJJIIJ;

    @SerializedName("additional_description_list")
    public final List<C962330b2a> LJJIIJZLJL;

    @SerializedName("game_rank_list_entrance")
    public final C19682711ss LJJIIZ;

    @SerializedName("video_rank_list_entrance")
    public final C19682811st LJJIIZI;

    @SerializedName("icp_registration")
    public final String LJJIJ;

    @SerializedName("icp_filing_entity_name")
    public final String LJJIJIIJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19681511sg)) {
            return false;
        }
        C19681511sg c19681511sg = (C19681511sg) obj;
        return Intrinsics.areEqual(this.LIZ, c19681511sg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19681511sg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19681511sg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19681511sg.LIZLLL) && Intrinsics.areEqual(this.LJ, c19681511sg.LJ) && Intrinsics.areEqual(this.LJFF, c19681511sg.LJFF) && Intrinsics.areEqual(this.LJI, c19681511sg.LJI) && Intrinsics.areEqual(this.LJII, c19681511sg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19681511sg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19681511sg.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19681511sg.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19681511sg.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19681511sg.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19681511sg.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c19681511sg.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c19681511sg.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c19681511sg.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c19681511sg.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c19681511sg.LJIJ) && Intrinsics.areEqual(this.LJIJI, c19681511sg.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c19681511sg.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c19681511sg.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c19681511sg.LJIL) && Intrinsics.areEqual(this.LJJ, c19681511sg.LJJ) && Intrinsics.areEqual(this.LJJI, c19681511sg.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c19681511sg.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c19681511sg.LJJII) && Intrinsics.areEqual(this.LJJIII, c19681511sg.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, c19681511sg.LJJIIJ) && Intrinsics.areEqual(this.LJJIIJZLJL, c19681511sg.LJJIIJZLJL) && Intrinsics.areEqual(this.LJJIIZ, c19681511sg.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, c19681511sg.LJJIIZI) && Intrinsics.areEqual(this.LJJIJ, c19681511sg.LJJIJ) && Intrinsics.areEqual(this.LJJIJIIJI, c19681511sg.LJJIJIIJI);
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
        List<String> list = this.LJ;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l = this.LJII;
        int iHashCode8 = (iHashCode7 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str7 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (str14 == null ? 0 : str14.hashCode())) * 31;
        GameImageBundler gameImageBundler = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (gameImageBundler == null ? 0 : gameImageBundler.hashCode())) * 31;
        Integer num = this.LJIJJ;
        int iHashCode21 = (iHashCode20 + (num == null ? 0 : num.hashCode())) * 31;
        ImageModel imageModel = this.LJIJJLI;
        int iHashCode22 = (iHashCode21 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        ImageModel imageModel2 = this.LJIL;
        int iHashCode23 = (iHashCode22 + (imageModel2 == null ? 0 : imageModel2.hashCode())) * 31;
        String str15 = this.LJJ;
        int iHashCode24 = (iHashCode23 + (str15 == null ? 0 : str15.hashCode())) * 31;
        List<String> list2 = this.LJJI;
        int iHashCode25 = (iHashCode24 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l5 = this.LJJIFFI;
        int iHashCode26 = (iHashCode25 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Integer num2 = this.LJJII;
        int iHashCode27 = (iHashCode26 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C19682411sp c19682411sp = this.LJJIII;
        int iHashCode28 = (iHashCode27 + (c19682411sp == null ? 0 : c19682411sp.hashCode())) * 31;
        Integer num3 = this.LJJIIJ;
        int iHashCode29 = (iHashCode28 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<C962330b2a> list3 = this.LJJIIJZLJL;
        int iHashCode30 = (iHashCode29 + (list3 == null ? 0 : list3.hashCode())) * 31;
        C19682711ss c19682711ss = this.LJJIIZ;
        int iHashCode31 = (iHashCode30 + (c19682711ss == null ? 0 : c19682711ss.hashCode())) * 31;
        C19682811st c19682811st = this.LJJIIZI;
        int iHashCode32 = (iHashCode31 + (c19682811st == null ? 0 : c19682811st.hashCode())) * 31;
        String str16 = this.LJJIJ;
        int iHashCode33 = (iHashCode32 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.LJJIJIIJI;
        return iHashCode33 + (str17 != null ? str17.hashCode() : 0);
    }

    public final String toString() {
        return "CommonGameInfo(id=" + this.LIZ + ", name=" + this.LIZIZ + ", onlineTime=" + this.LIZJ + ", icon=" + this.LIZLLL + ", tags=" + this.LJ + ", ageLimit=" + this.LJFF + ", introduction=" + this.LJI + ", gameUnionType=" + this.LJII + ", gameStage=" + this.LJIIIIZZ + ", gameAccessType=" + this.LJIIIZ + ", gamePlatform=" + this.LJIIJ + ", company=" + this.LJIIJJI + ", publisher=" + this.LJIIL + ", version=" + this.LJIILIIL + ", packageSize=" + this.LJIILJJIL + ", incrementPackageSize=" + this.LJIILL + ", packageName=" + this.LJIILLIIL + ", authorizationUrl=" + this.LJIIZILJ + ", privacyUrl=" + this.LJIJ + ", gameIcon=" + this.LJIJI + ", gameStatusEnum=" + this.LJIJJ + ", gameStatusImage=" + this.LJIJJLI + ", gameStatusImageWhite=" + this.LJIL + ", shortAdditionalDesc=" + this.LJJ + ", additionalDescList=" + this.LJJI + ", gamePlatform_v2=" + this.LJJIFFI + ", omniCooperationType=" + this.LJJII + ", officialAccountInfo=" + this.LJJIII + ", publishStage=" + this.LJJIIJ + ", additionalDescriptionList=" + this.LJJIIJZLJL + ", gameRankEntranceInfo=" + this.LJJIIZ + ", videoRankListEntrance=" + this.LJJIIZI + ", icpRegistration=" + this.LJJIJ + ", icpFillingEntityName=" + this.LJJIJIIJI + ')';
    }

    public final List<String> LIZ() {
        return this.LJJI;
    }

    public final List<C962330b2a> LIZIZ() {
        return this.LJJIIJZLJL;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJIIZILJ;
    }

    public final String LJ() {
        return this.LJIIJJI;
    }

    public final GameImageBundler LJFF() {
        return this.LJIJI;
    }

    public final Long LJI() {
        return this.LJIIJ;
    }

    public final Long LJII() {
        return this.LJJIFFI;
    }

    public final C19682711ss LJIIIIZZ() {
        return this.LJJIIZ;
    }

    public final Long LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final Integer LJIIJ() {
        return this.LJIJJ;
    }

    public final ImageModel LJIIJJI() {
        return this.LJIJJLI;
    }

    public final ImageModel LJIIL() {
        return this.LJIL;
    }

    public final String LJIILIIL() {
        return this.LIZLLL;
    }

    public final String LJIILJJIL() {
        return this.LJJIJIIJI;
    }

    public final String LJIILL() {
        return this.LJJIJ;
    }

    public final String LJIILLIIL() {
        return this.LIZ;
    }

    public final String LJIIZILJ() {
        return this.LJIILL;
    }

    public final String LJIJ() {
        return this.LJI;
    }

    public final String LJIJI() {
        return this.LIZIZ;
    }

    public final Integer LJIJJ() {
        return this.LJJII;
    }

    public final String LJIJJLI() {
        return this.LJIILLIIL;
    }

    public final String LJIL() {
        return this.LJIILJJIL;
    }

    public final String LJJ() {
        return this.LJIJ;
    }

    public final String LJJI() {
        return this.LJIIL;
    }

    public final String LJJIFFI() {
        return this.LJJ;
    }

    public final List<String> LJJII() {
        return this.LJ;
    }

    public final String LJJIII() {
        return this.LJIILIIL;
    }

    public final C19682811st LJJIIJ() {
        return this.LJJIIZI;
    }

    public C19681511sg() {
        this("", "", "", "", null, "", "", null, null, null, null, "", "", "", "", "", "", "", "", null, 0, null, null, null, null, 0L, 0, null, null, null, null, null, null, null);
    }

    public final void LJJIIJZLJL(String str) {
        this.LJIILJJIL = str;
    }

    public C19681511sg(String str, String str2, String str3, String str4, List<String> list, String str5, String str6, Long l, Long l2, Long l3, Long l4, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, GameImageBundler gameImageBundler, Integer num, ImageModel imageModel, ImageModel imageModel2, String str15, List<String> list2, Long l5, Integer num2, C19682411sp c19682411sp, Integer num3, List<C962330b2a> list3, C19682711ss c19682711ss, C19682811st c19682811st, String str16, String str17) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = list;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = l;
        this.LJIIIIZZ = l2;
        this.LJIIIZ = l3;
        this.LJIIJ = l4;
        this.LJIIJJI = str7;
        this.LJIIL = str8;
        this.LJIILIIL = str9;
        this.LJIILJJIL = str10;
        this.LJIILL = str11;
        this.LJIILLIIL = str12;
        this.LJIIZILJ = str13;
        this.LJIJ = str14;
        this.LJIJI = gameImageBundler;
        this.LJIJJ = num;
        this.LJIJJLI = imageModel;
        this.LJIL = imageModel2;
        this.LJJ = str15;
        this.LJJI = list2;
        this.LJJIFFI = l5;
        this.LJJII = num2;
        this.LJJIII = c19682411sp;
        this.LJJIIJ = num3;
        this.LJJIIJZLJL = list3;
        this.LJJIIZ = c19682711ss;
        this.LJJIIZI = c19682811st;
        this.LJJIJ = str16;
        this.LJJIJIIJI = str17;
    }
}
