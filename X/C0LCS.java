package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LCS, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LCS {

    @SerializedName("confirm_text")
    public final String LIZ;

    @SerializedName("aggregating_text")
    public final String LIZIZ;

    @SerializedName("agreement_text")
    public final String LIZJ;

    @SerializedName("agreement_link")
    public final String LIZLLL;

    @SerializedName("over_time_limit")
    public final int LJ;

    @SerializedName("take_count")
    public final int LJFF;

    @SerializedName("per_month_limit")
    public final int LJI;

    @SerializedName("boot_preload_video")
    public final Boolean LJII;

    @SerializedName("preload_video_timeout")
    public final int LJIIIIZZ;

    @SerializedName("download_model_name")
    public final List<String> LJIIIZ;

    @SerializedName("group_month_step")
    public final int LJIIJ;

    @SerializedName("erase_aggregation_data")
    public final Boolean LJIIJJI;

    @SerializedName("disable_user_avatar")
    public final Boolean LJIIL;

    @SerializedName("enable_button_animation")
    public final Boolean LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LCS)) {
            return false;
        }
        C0LCS c0lcs = (C0LCS) obj;
        return Intrinsics.areEqual(this.LIZ, c0lcs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0lcs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0lcs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0lcs.LIZLLL) && this.LJ == c0lcs.LJ && this.LJFF == c0lcs.LJFF && this.LJI == c0lcs.LJI && Intrinsics.areEqual(this.LJII, c0lcs.LJII) && this.LJIIIIZZ == c0lcs.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c0lcs.LJIIIZ) && this.LJIIJ == c0lcs.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c0lcs.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0lcs.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0lcs.LJIILIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31;
        Boolean bool = this.LJII;
        int iHashCode5 = (((iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31) + this.LJIIIIZZ) * 31;
        List<String> list = this.LJIIIZ;
        int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + this.LJIIJ) * 31;
        Boolean bool2 = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIILIIL;
        return iHashCode8 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        return "AnnualMemoryAuthorityConfigModel(confirmText=" + this.LIZ + ", aggregatingText=" + this.LIZIZ + ", agreementText=" + this.LIZJ + ", agreementLink=" + this.LIZLLL + ", overTimeLimit=" + this.LJ + ", takeCount=" + this.LJFF + ", perMonthLimit=" + this.LJI + ", bootPreloadVideo=" + this.LJII + ", preloadVideoTimeout=" + this.LJIIIIZZ + ", downloadModelName=" + this.LJIIIZ + ", groupMonthStep=" + this.LJIIJ + ", eraseAggregationData=" + this.LJIIJJI + ", disableUserAvatar=" + this.LJIIL + ", enableButtonAnimation=" + this.LJIILIIL + ')';
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final Boolean LJFF() {
        return this.LJIIL;
    }

    public final List<String> LJI() {
        return this.LJIIIZ;
    }

    public final Boolean LJII() {
        return this.LJIILIIL;
    }

    public final Boolean LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final int LJIIIZ() {
        return this.LJIIJ;
    }

    public final int LJIIJ() {
        return this.LJ;
    }

    public final int LJIIJJI() {
        return this.LJI;
    }

    public final int LJIIL() {
        return this.LJIIIIZZ;
    }

    public final int LJIILIIL() {
        return this.LJFF;
    }

    public C0LCS() {
        this(null, null, null, null, 60, 12, 20, Boolean.FALSE, 1440, CollectionsKt__CollectionsKt.arrayListOf("tt_porn_classifier", "tt_face"), 3, Boolean.FALSE, Boolean.FALSE, Boolean.TRUE);
    }

    public C0LCS(String str, String str2, String str3, String str4, int i, int i2, int i3, Boolean bool, int i4, List<String> list, int i5, Boolean bool2, Boolean bool3, Boolean bool4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = bool;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = list;
        this.LJIIJ = i5;
        this.LJIIJJI = bool2;
        this.LJIIL = bool3;
        this.LJIILIIL = bool4;
    }
}
