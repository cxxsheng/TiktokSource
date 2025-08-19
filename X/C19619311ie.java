package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19619311ie {

    @SerializedName("is_download_support")
    public final Boolean LIZ;

    @SerializedName("download_extra")
    public String LIZIZ;

    @SerializedName("anti_hijack_content")
    public final String LIZJ;

    @SerializedName("anti_hijack_image")
    public final String LIZLLL;

    @SerializedName("ios_app_id")
    public final String LJ;

    @SerializedName("ios_bundle_id")
    public final String LJFF;

    @SerializedName("open_game_url")
    public final String LJI;

    @SerializedName("has_group_task")
    public final Boolean LJII;

    @SerializedName("unsupported_download_toast")
    public final String LJIIIIZZ;

    @SerializedName("related_pkg_names")
    public final List<String> LJIIIZ;

    @SerializedName("official_package_info")
    public final C963810b4y LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19619311ie)) {
            return false;
        }
        C19619311ie c19619311ie = (C19619311ie) obj;
        return Intrinsics.areEqual(this.LIZ, c19619311ie.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19619311ie.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19619311ie.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19619311ie.LIZLLL) && Intrinsics.areEqual(this.LJ, c19619311ie.LJ) && Intrinsics.areEqual(this.LJFF, c19619311ie.LJFF) && Intrinsics.areEqual(this.LJI, c19619311ie.LJI) && Intrinsics.areEqual(this.LJII, c19619311ie.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19619311ie.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19619311ie.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19619311ie.LJIIJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<String> list = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        C963810b4y c963810b4y = this.LJIIJ;
        return iHashCode10 + (c963810b4y != null ? c963810b4y.hashCode() : 0);
    }

    public final String toString() {
        return "CommonDownloadInfo(isDownloadSupport=" + this.LIZ + ", downloadExtra=" + this.LIZIZ + ", antiHijackContent=" + this.LIZJ + ", antiHijackImage=" + this.LIZLLL + ", iosAppId=" + this.LJ + ", iosBundleId=" + this.LJFF + ", openGameUrl=" + this.LJI + ", hasGroupTask=" + this.LJII + ", unsupportedDownloadToast=" + this.LJIIIIZZ + ", relatedPkgNames=" + this.LJIIIZ + ", officialSamePackageTipsInfo=" + this.LJIIJ + ')';
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final C963810b4y LJ() {
        return this.LJIIJ;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public final List<String> LJI() {
        return this.LJIIIZ;
    }

    public final String LJII() {
        return this.LJIIIIZZ;
    }

    public C19619311ie() {
        this(null, "", "", "", "", "", "", null, "", null, null);
    }

    public C19619311ie(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool2, String str7, List<String> list, C963810b4y c963810b4y) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = bool2;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = list;
        this.LJIIJ = c963810b4y;
    }
}
