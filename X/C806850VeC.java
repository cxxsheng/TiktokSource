package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VeC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C806850VeC {
    public static final /* synthetic */ int LJIJI = 0;

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("sec_uid")
    public final String LIZIZ;

    @SerializedName("nickname")
    public final String LIZJ;

    @SerializedName("avatar")
    public C408960Ftz LIZLLL;

    @SerializedName("mplatform_followers_count")
    public Long LJ;

    @SerializedName("friend_count")
    public Long LJFF;

    @SerializedName("secret")
    public Integer LJI;

    @SerializedName("custom_verify")
    public final String LJII;

    @SerializedName("enterprise_verify_reason")
    public final String LJIIIIZZ;

    @SerializedName("verification_type")
    public final Integer LJIIIZ;

    @SerializedName("is_verified")
    public final Boolean LJIIJ;

    @SerializedName("isHotsoonAcc")
    public Boolean LJIIJJI;

    @SerializedName("passport_enterprise_user_type")
    public int LJIIL;

    @SerializedName("business_identity_name")
    public String LJIILIIL;

    @SerializedName("vcd_account_uid")
    public String LJIILJJIL;

    @SerializedName("relation_uid")
    public String LJIILL;

    @SerializedName("relation_user_token")
    public String LJIILLIIL;

    @SerializedName("account_cert_info")
    public final String LJIIZILJ;
    public transient UserCertInfo LJIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C806850VeC)) {
            return false;
        }
        C806850VeC c806850VeC = (C806850VeC) obj;
        return Intrinsics.areEqual(this.LIZ, c806850VeC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c806850VeC.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c806850VeC.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c806850VeC.LIZLLL) && Intrinsics.areEqual(this.LJ, c806850VeC.LJ) && Intrinsics.areEqual(this.LJFF, c806850VeC.LJFF) && Intrinsics.areEqual(this.LJI, c806850VeC.LJI) && Intrinsics.areEqual(this.LJII, c806850VeC.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c806850VeC.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c806850VeC.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c806850VeC.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c806850VeC.LJIIJJI) && this.LJIIL == c806850VeC.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c806850VeC.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c806850VeC.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c806850VeC.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c806850VeC.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c806850VeC.LJIIZILJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C408960Ftz c408960Ftz = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c408960Ftz == null ? 0 : c408960Ftz.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIJJI;
        int iHashCode12 = (((iHashCode11 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + this.LJIIL) * 31;
        String str6 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIILL;
        int iHashCode15 = (iHashCode14 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILLIIL;
        int iHashCode16 = (iHashCode15 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIZILJ;
        return iHashCode16 + (str10 != null ? str10.hashCode() : 0);
    }

    public final String toString() {
        return "SwitchUserInfoData(userId=" + this.LIZ + ", secUid=" + this.LIZIZ + ", nickname=" + this.LIZJ + ", avatar=" + this.LIZLLL + ", followers=" + this.LJ + ", friends=" + this.LJFF + ", secret=" + this.LJI + ", customVerify=" + this.LJII + ", enterpriseVerifyReason=" + this.LJIIIIZZ + ", verificationType=" + this.LJIIIZ + ", isVerified=" + this.LJIIJ + ", isHotsoonAcc=" + this.LJIIJJI + ", enterpriseUserType=" + this.LJIIL + ", businessIdentityName=" + this.LJIILIIL + ", vcdAccountUid=" + this.LJIILJJIL + ", relationUid=" + this.LJIILL + ", relationUserToken=" + this.LJIILLIIL + ", accountCertInfo=" + this.LJIIZILJ + ')';
    }

    public final C408960Ftz LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJIILIIL;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LJIIL;
    }

    public final String LJFF() {
        return this.LJIIIIZZ;
    }

    public final Long LJI() {
        return this.LJ;
    }

    public final Long LJII() {
        return this.LJFF;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    public final String LJIIIZ() {
        return this.LJIILL;
    }

    public final String LJIIJ() {
        return this.LJIILLIIL;
    }

    public final String LJIIJJI() {
        return this.LIZIZ;
    }

    public final Integer LJIIL() {
        return this.LJI;
    }

    public final String LJIILIIL() {
        return this.LIZ;
    }

    public final String LJIILJJIL() {
        return this.LJIILJJIL;
    }

    public final Integer LJIILL() {
        return this.LJIIIZ;
    }

    public final Boolean LJIIZILJ() {
        return this.LJIIJJI;
    }

    public final boolean LJIILLIIL() {
        if (this.LJIIL == 6) {
            return true;
        }
        return false;
    }

    public C806850VeC() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 0, "", null, null, null, null);
    }

    public final void LJIJ() {
        String str = this.LJIIZILJ;
        if (str != null && str.length() != 0) {
            this.LJIJ = UserCertInfo.Companion.fromJsonString(this.LJIIZILJ);
        }
    }

    public final void LJIJI(String str) {
        this.LJIILIIL = str;
    }

    public final void LJIJJ(int i) {
        this.LJIIL = i;
    }

    public final void LJIJJLI(Long l) {
        this.LJ = l;
    }

    public final void LJIL(Long l) {
        this.LJFF = l;
    }

    public final void LJJ(Boolean bool) {
        this.LJIIJJI = bool;
    }

    public final void LJJI(String str) {
        this.LJIILL = str;
    }

    public final void LJJIFFI(String str) {
        this.LJIILLIIL = str;
    }

    public final void LJJII(Integer num) {
        this.LJI = num;
    }

    public final void LJJIII(String str) {
        this.LJIILJJIL = str;
    }

    public static C806850VeC LIZ(C806850VeC c806850VeC, String str, int i) {
        String str2;
        String str3;
        C408960Ftz c408960Ftz;
        Long l;
        Long l2;
        Integer num;
        String str4;
        String str5;
        Integer num2;
        Boolean bool;
        Boolean bool2;
        int i2;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10 = str;
        String str11 = null;
        if ((i & 1) != 0) {
            str2 = c806850VeC.LIZ;
        } else {
            str2 = null;
        }
        if ((i & 2) != 0) {
            str10 = c806850VeC.LIZIZ;
        }
        if ((i & 4) != 0) {
            str3 = c806850VeC.LIZJ;
        } else {
            str3 = null;
        }
        if ((i & 8) != 0) {
            c408960Ftz = c806850VeC.LIZLLL;
        } else {
            c408960Ftz = null;
        }
        if ((i & 16) != 0) {
            l = c806850VeC.LJ;
        } else {
            l = null;
        }
        if ((i & 32) != 0) {
            l2 = c806850VeC.LJFF;
        } else {
            l2 = null;
        }
        if ((i & 64) != 0) {
            num = c806850VeC.LJI;
        } else {
            num = null;
        }
        if ((i & 128) != 0) {
            str4 = c806850VeC.LJII;
        } else {
            str4 = null;
        }
        if ((i & 256) != 0) {
            str5 = c806850VeC.LJIIIIZZ;
        } else {
            str5 = null;
        }
        if ((i & 512) != 0) {
            num2 = c806850VeC.LJIIIZ;
        } else {
            num2 = null;
        }
        if ((i & 1024) != 0) {
            bool = c806850VeC.LJIIJ;
        } else {
            bool = null;
        }
        if ((i & 2048) != 0) {
            bool2 = c806850VeC.LJIIJJI;
        } else {
            bool2 = null;
        }
        if ((i & 4096) != 0) {
            i2 = c806850VeC.LJIIL;
        } else {
            i2 = 0;
        }
        if ((i & 8192) != 0) {
            str6 = c806850VeC.LJIILIIL;
        } else {
            str6 = null;
        }
        if ((i & 16384) != 0) {
            str7 = c806850VeC.LJIILJJIL;
        } else {
            str7 = null;
        }
        if ((32768 & i) != 0) {
            str8 = c806850VeC.LJIILL;
        } else {
            str8 = null;
        }
        if ((65536 & i) != 0) {
            str9 = c806850VeC.LJIILLIIL;
        } else {
            str9 = null;
        }
        if ((i & 131072) != 0) {
            str11 = c806850VeC.LJIIZILJ;
        }
        return new C806850VeC(str2, str10, str3, c408960Ftz, l, l2, num, str4, str5, num2, bool, bool2, i2, str6, str7, str8, str9, str11);
    }

    public C806850VeC(String str, String str2, String str3, C408960Ftz c408960Ftz, Long l, Long l2, Integer num, String str4, String str5, Integer num2, Boolean bool, Boolean bool2, int i, String str6, String str7, String str8, String str9, String str10) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c408960Ftz;
        this.LJ = l;
        this.LJFF = l2;
        this.LJI = num;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = num2;
        this.LJIIJ = bool;
        this.LJIIJJI = bool2;
        this.LJIIL = i;
        this.LJIILIIL = str6;
        this.LJIILJJIL = str7;
        this.LJIILL = str8;
        this.LJIILLIIL = str9;
        this.LJIIZILJ = str10;
    }
}
