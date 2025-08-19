package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Yg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19815912Yg {

    @SerializedName(Constants.APP_ID)
    public final String LIZ;

    @SerializedName("app_name")
    public final String LIZIZ;

    @SerializedName("channel_name")
    public final String LIZJ;

    @SerializedName("developer_info")
    public final String LIZLLL;

    @SerializedName("display_name")
    public final String LJ;

    @SerializedName("icon_url")
    public final String LJFF;

    @SerializedName("privacy_policy_name")
    public final String LJI;

    @SerializedName("privacy_policy_url")
    public final String LJII;

    @SerializedName("privilege_list_name")
    public final String LJIIIIZZ;

    @SerializedName("privilege_list_url")
    public final String LJIIIZ;

    @SerializedName("feature_desc_name")
    public final String LJIIJ;

    @SerializedName("feature_desc_url")
    public final String LJIIJJI;

    @SerializedName("TrackShortLink")
    public final String LJIIL;

    @SerializedName("updated_time")
    public final String LJIILIIL;

    @SerializedName("version_code")
    public final String LJIILJJIL;

    @SerializedName("version_name")
    public final String LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19815912Yg)) {
            return false;
        }
        C19815912Yg c19815912Yg = (C19815912Yg) obj;
        return Intrinsics.areEqual(this.LIZ, c19815912Yg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19815912Yg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19815912Yg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19815912Yg.LIZLLL) && Intrinsics.areEqual(this.LJ, c19815912Yg.LJ) && Intrinsics.areEqual(this.LJFF, c19815912Yg.LJFF) && Intrinsics.areEqual(this.LJI, c19815912Yg.LJI) && Intrinsics.areEqual(this.LJII, c19815912Yg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19815912Yg.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19815912Yg.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19815912Yg.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19815912Yg.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19815912Yg.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c19815912Yg.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c19815912Yg.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c19815912Yg.LJIILL);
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
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.LJIILL;
        return iHashCode15 + (str16 != null ? str16.hashCode() : 0);
    }

    public final String toString() {
        return O.C("LegouComplianceInfo(appId=", this.LIZ, ", appName=", this.LIZIZ, ", channelName=", this.LIZJ, ", developerInfo=", this.LIZLLL, ", displayName=", this.LJ, ", iconURL=", this.LJFF, ", privacyPolicyName=", this.LJI, ", privacyPolicyURL=", this.LJII, ", privilegeListName=", this.LJIIIIZZ, ", privilegeListURL=", this.LJIIIZ, ", featureDescName=", this.LJIIJ, ", featureDescURL=", this.LJIIJJI, ", trackShortLink=", this.LJIIL, ", updatedTime=", this.LJIILIIL, ", versionCode=", this.LJIILJJIL, ", versionName=", this.LJIILL, ')');
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJIILJJIL;
    }

    public final String LJ() {
        return this.LJIILL;
    }

    public C19815912Yg() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C19815912Yg(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16) {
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
        this.LJIIJJI = str12;
        this.LJIIL = str13;
        this.LJIILIIL = str14;
        this.LJIILJJIL = str15;
        this.LJIILL = str16;
    }
}
