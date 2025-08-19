package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918430zug {
    public static final /* synthetic */ int LJIJJLI = 0;

    @SerializedName("uid")
    public final String LIZ;

    @SerializedName("sec_uid")
    public final String LIZIZ;

    @SerializedName("nickname")
    public final String LIZJ;

    @SerializedName("signature")
    public final String LIZLLL;

    @SerializedName("avatar_thumb")
    public final UrlModel LJ;

    @SerializedName("follow_status")
    public final Integer LJFF;

    @SerializedName("follower_status")
    public final Integer LJI;

    @SerializedName("unique_id")
    public final String LJII;

    @SerializedName("short_id")
    public final String LJIIIIZZ;

    @SerializedName("weibo_verify")
    public final String LJIIIZ;

    @SerializedName("custom_verify")
    public final String LJIIJ;

    @SerializedName("enterprise_verify_reason")
    public final String LJIIJJI;

    @SerializedName("verification_type")
    public final Integer LJIIL;

    @SerializedName("remark_name")
    public final String LJIILIIL;

    @SerializedName("is_block")
    public final Boolean LJIILJJIL;

    @SerializedName("contact_name")
    public final String LJIILL;

    @SerializedName("commerce_user_level")
    public final Integer LJIILLIIL;

    @SerializedName("with_commerce_entry")
    public final Boolean LJIIZILJ;

    @SerializedName("has_unread_story")
    public final Boolean LJIJ;

    @SerializedName("recommend_reason")
    public final String LJIJI;

    @SerializedName("account_cert_info")
    public final UserCertInfo LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918430zug)) {
            return false;
        }
        C1918430zug c1918430zug = (C1918430zug) obj;
        return Intrinsics.areEqual(this.LIZ, c1918430zug.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918430zug.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918430zug.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1918430zug.LIZLLL) && Intrinsics.areEqual(this.LJ, c1918430zug.LJ) && Intrinsics.areEqual(this.LJFF, c1918430zug.LJFF) && Intrinsics.areEqual(this.LJI, c1918430zug.LJI) && Intrinsics.areEqual(this.LJII, c1918430zug.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1918430zug.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1918430zug.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1918430zug.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1918430zug.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1918430zug.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1918430zug.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1918430zug.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1918430zug.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1918430zug.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1918430zug.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1918430zug.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1918430zug.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c1918430zug.LJIJJ);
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
        UrlModel urlModel = this.LJ;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num3 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str10 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Boolean bool = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str11 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num4 = this.LJIILLIIL;
        int iHashCode17 = (iHashCode16 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool2 = this.LJIIZILJ;
        int iHashCode18 = (iHashCode17 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIJ;
        int iHashCode19 = (iHashCode18 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str12 = this.LJIJI;
        int iHashCode20 = (iHashCode19 + (str12 == null ? 0 : str12.hashCode())) * 31;
        UserCertInfo userCertInfo = this.LJIJJ;
        return iHashCode20 + (userCertInfo != null ? userCertInfo.hashCode() : 0);
    }

    public final String toString() {
        return "CommentAtUser(uid=" + this.LIZ + ", secUid=" + this.LIZIZ + ", nickname=" + this.LIZJ + ", signature=" + this.LIZLLL + ", avatarThumb=" + this.LJ + ", followStatus=" + this.LJFF + ", followerStatus=" + this.LJI + ", uniqueId=" + this.LJII + ", shortId=" + this.LJIIIIZZ + ", weiboVerify=" + this.LJIIIZ + ", customVerify=" + this.LJIIJ + ", enterpriseVerifyReason=" + this.LJIIJJI + ", verificationType=" + this.LJIIL + ", remarkName=" + this.LJIILIIL + ", isBlock=" + this.LJIILJJIL + ", contactName=" + this.LJIILL + ", commerceUserLevel=" + this.LJIILLIIL + ", withCommerceEntry=" + this.LJIIZILJ + ", hasUnreadStory=" + this.LJIJ + ", recommendReason=" + this.LJIJI + ", accountCertInfo=" + this.LJIJJ + ')';
    }

    public final UserCertInfo LIZ() {
        return this.LJIJJ;
    }

    public final UrlModel LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LJIILLIIL;
    }

    public final String LIZLLL() {
        return this.LJIILL;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LJIIJJI;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final Integer LJII() {
        return this.LJI;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJIJ;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public final String LJIIJ() {
        return this.LJIJI;
    }

    public final String LJIIJJI() {
        return this.LJIILIIL;
    }

    public final String LJIIL() {
        return this.LIZIZ;
    }

    public final String LJIILIIL() {
        return this.LJIIIIZZ;
    }

    public final String LJIILJJIL() {
        return this.LIZLLL;
    }

    public final String LJIILL() {
        return this.LIZ;
    }

    public final String LJIILLIIL() {
        return this.LJII;
    }

    public final Integer LJIIZILJ() {
        return this.LJIIL;
    }

    public final String LJIJ() {
        return this.LJIIIZ;
    }

    public final Boolean LJIJI() {
        return this.LJIIZILJ;
    }

    public final Boolean LJIJJ() {
        return this.LJIILJJIL;
    }

    public C1918430zug(String str, String str2, String str3, String str4, UrlModel urlModel, Integer num, Integer num2, String str5, String str6, String str7, String str8, String str9, Integer num3, String str10, Boolean bool, String str11, Integer num4, Boolean bool2, Boolean bool3, String str12, UserCertInfo userCertInfo) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = urlModel;
        this.LJFF = num;
        this.LJI = num2;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
        this.LJIIJJI = str9;
        this.LJIIL = num3;
        this.LJIILIIL = str10;
        this.LJIILJJIL = bool;
        this.LJIILL = str11;
        this.LJIILLIIL = num4;
        this.LJIIZILJ = bool2;
        this.LJIJ = bool3;
        this.LJIJI = str12;
        this.LJIJJ = userCertInfo;
    }
}
