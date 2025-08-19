package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11dX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19587611dX {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("pkg_name")
    public final String LIZJ;

    @SerializedName("download_url")
    public final String LIZLLL;

    @SerializedName("event_tag")
    public final String LJ;

    @SerializedName("group_id")
    public final String LJFF;

    @SerializedName("is_ad")
    public final int LJI;

    @SerializedName("log_extra")
    public final String LJII;

    @SerializedName("quick_app_url")
    public final String LJIIIIZZ;

    @SerializedName("download_mode")
    public final int LJIIIZ;

    @SerializedName("version_name")
    public final String LJIIJ;

    @SerializedName("auto_open")
    public final int LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19587611dX)) {
            return false;
        }
        C19587611dX c19587611dX = (C19587611dX) obj;
        return Intrinsics.areEqual(this.LIZ, c19587611dX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19587611dX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19587611dX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19587611dX.LIZLLL) && Intrinsics.areEqual(this.LJ, c19587611dX.LJ) && Intrinsics.areEqual(this.LJFF, c19587611dX.LJFF) && this.LJI == c19587611dX.LJI && Intrinsics.areEqual(this.LJII, c19587611dX.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19587611dX.LJIIIIZZ) && this.LJIIIZ == c19587611dX.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c19587611dX.LJIIJ) && this.LJIIJJI == c19587611dX.LJIIJJI;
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
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJI) * 31;
        String str7 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.LJIIIZ) * 31;
        String str9 = this.LJIIJ;
        return ((iHashCode8 + (str9 != null ? str9.hashCode() : 0)) * 31) + this.LJIIJJI;
    }

    public final String toString() {
        return O.C("AppData(id=", this.LIZ, ", name=", this.LIZIZ, ", pkgName=", this.LIZJ, ", downloadUrl=", this.LIZLLL, ", eventTag=", this.LJ, ", groupId=", this.LJFF, ", isAd=", Integer.valueOf(this.LJI), ", logExtra=", this.LJII, ", quickAppUrl=", this.LJIIIIZZ, ", downloadMode=", Integer.valueOf(this.LJIIIZ), ", versionName=", this.LJIIJ, ", autoOpen=", Integer.valueOf(this.LJIIJJI), ')');
    }

    public final int LIZ() {
        return this.LJIIJJI;
    }

    public C19587611dX() {
        this(null, null, null, null, null, null, 0, null, null, 0, null, 0);
    }

    public C19587611dX(String str, String str2, String str3, String str4, String str5, String str6, int i, String str7, String str8, int i2, String str9, int i3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = i;
        this.LJII = str7;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = i2;
        this.LJIIJ = str9;
        this.LJIIJJI = i3;
    }
}
