package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19589311do {

    @SerializedName("app_name")
    public final String LIZ;

    @SerializedName(Constants.PACKAGE_NAME)
    public final String LIZIZ;

    @SerializedName("version_name")
    public final String LIZJ;

    @SerializedName("update_time")
    public final Long LIZLLL;

    @SerializedName("size")
    public final Integer LJ;

    @SerializedName("desc")
    public final String LJFF;

    @SerializedName("desc_url")
    public final String LJI;

    @SerializedName("developer_name")
    public final String LJII;

    @SerializedName("policy_url")
    public final String LJIIIIZZ;

    @SerializedName("permission_url")
    public final String LJIIIZ;

    @SerializedName("policy_display_url")
    public final String LJIIJ;

    @SerializedName("permission_display_url")
    public final String LJIIJJI;

    @SerializedName("icon")
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19589311do)) {
            return false;
        }
        C19589311do c19589311do = (C19589311do) obj;
        return Intrinsics.areEqual(this.LIZ, c19589311do.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19589311do.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19589311do.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19589311do.LIZLLL) && Intrinsics.areEqual(this.LJ, c19589311do.LJ) && Intrinsics.areEqual(this.LJFF, c19589311do.LJFF) && Intrinsics.areEqual(this.LJI, c19589311do.LJI) && Intrinsics.areEqual(this.LJII, c19589311do.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19589311do.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19589311do.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19589311do.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c19589311do.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c19589311do.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIL;
        return iHashCode12 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        return "GameAppPkgAuthInfo(appName=" + this.LIZ + ", packageName=" + this.LIZIZ + ", versionName=" + this.LIZJ + ", updateTime=" + this.LIZLLL + ", size=" + this.LJ + ", desc=" + this.LJFF + ", descUrl=" + this.LJI + ", developerName=" + this.LJII + ", policyUrl=" + this.LJIIIIZZ + ", permissionUrl=" + this.LJIIIZ + ", policyDisplayUrl=" + this.LJIIJ + ", permissionDisplayUrl=" + this.LJIIJJI + ", icon=" + this.LJIIL + ')';
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJIIL;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public final String LJI() {
        return this.LJIIIZ;
    }

    public final String LJII() {
        return this.LJIIIIZZ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LIZJ;
    }

    public C19589311do(String str, String str2, String str3, Long l, Integer num, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
        this.LJ = num;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
        this.LJIIJ = str9;
        this.LJIIJJI = str10;
        this.LJIIL = str11;
    }
}
