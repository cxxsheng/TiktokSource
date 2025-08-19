package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108170epo {

    @SerializedName("resource_type")
    public int LIZ;

    @SerializedName("fold_text")
    public final String LIZIZ;

    @SerializedName("pic_url")
    public String LIZJ;

    @SerializedName("lottie_url")
    public String LIZLLL;

    @SerializedName("lottie_md5")
    public String LJ;

    @SerializedName("lottie_play_type")
    public int LJFF;

    @SerializedName("text")
    public String LJI;

    @SerializedName("icon_lottie_url")
    public final String LJII;

    @SerializedName("icon_lottie_md5")
    public final String LJIIIIZZ;

    @SerializedName("show_lottie")
    public final boolean LJIIIZ;

    @SerializedName("show_close_button")
    public final boolean LJIIJ;

    @SerializedName("close_icon_url")
    public final String LJIIJJI;

    @SerializedName("click_action")
    public final C1103770eii LJIIL;

    @SerializedName("activity_schema")
    public final String LJIILIIL;

    @SerializedName("schema_jump_type")
    public final int LJIILJJIL;

    @SerializedName("finish_auto_dismiss_time_ms")
    public final int LJIILL;

    @SerializedName("hide_toast")
    public final String LJIILLIIL;

    @SerializedName("click_toast_before_resp")
    public final String LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1108170epo)) {
            return false;
        }
        C1108170epo c1108170epo = (C1108170epo) obj;
        return this.LIZ == c1108170epo.LIZ && Intrinsics.areEqual(this.LIZIZ, c1108170epo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1108170epo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1108170epo.LIZLLL) && Intrinsics.areEqual(this.LJ, c1108170epo.LJ) && this.LJFF == c1108170epo.LJFF && Intrinsics.areEqual(this.LJI, c1108170epo.LJI) && Intrinsics.areEqual(this.LJII, c1108170epo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1108170epo.LJIIIIZZ) && this.LJIIIZ == c1108170epo.LJIIIZ && this.LJIIJ == c1108170epo.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1108170epo.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1108170epo.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1108170epo.LJIILIIL) && this.LJIILJJIL == c1108170epo.LJIILJJIL && this.LJIILL == c1108170epo.LJIILL && Intrinsics.areEqual(this.LJIILLIIL, c1108170epo.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c1108170epo.LJIIZILJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJFF) * 31;
        String str5 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode7 = (((((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        String str8 = this.LJIIJJI;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        C1103770eii c1103770eii = this.LJIIL;
        int iHashCode9 = (iHashCode8 + (c1103770eii == null ? 0 : c1103770eii.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode10 = (((((iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.LJIILJJIL) * 31) + this.LJIILL) * 31;
        String str10 = this.LJIILLIIL;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIZILJ;
        return iHashCode11 + (str11 != null ? str11.hashCode() : 0);
    }

    public final String toString() {
        return "FinishFloatViewModel(resourceType=" + this.LIZ + ", foldText=" + this.LIZIZ + ", picUrl=" + this.LIZJ + ", lottieUrl=" + this.LIZLLL + ", lottieMd5=" + this.LJ + ", lottiePlayType=" + this.LJFF + ", descText=" + this.LJI + ", iconLottieUrl=" + this.LJII + ", iconLottieMd5=" + this.LJIIIIZZ + ", showLottie=" + this.LJIIIZ + ", showCloseButton=" + this.LJIIJ + ", closeIconUrl=" + this.LJIIJJI + ", clickAction=" + this.LJIIL + ", activitySchema=" + this.LJIILIIL + ", schemaJumpType=" + this.LJIILJJIL + ", finishAutoDismissTimeMs=" + this.LJIILL + ", hideToast=" + this.LJIILLIIL + ", clickToastBeforeResp=" + this.LJIIZILJ + ')';
    }

    public final String LIZ() {
        return this.LJIILIIL;
    }

    public final C1103770eii LIZIZ() {
        return this.LJIIL;
    }

    public final String LIZJ() {
        return this.LJIIZILJ;
    }

    public final String LIZLLL() {
        return this.LJIIJJI;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJIILL;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LJIILLIIL;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public final int LJIIIZ() {
        return this.LJFF;
    }

    public final String LJIIJ() {
        return this.LIZLLL;
    }

    public final String LJIIJJI() {
        return this.LIZJ;
    }

    public final int LJIIL() {
        return this.LIZ;
    }

    public final int LJIILIIL() {
        return this.LJIILJJIL;
    }

    public C1108170epo() {
        this(0, null, null, null, null, 0, null, null, null, false, true, null, null, null, 0, 0, null, null);
    }

    public final void LJIILJJIL(String str) {
        this.LJI = str;
    }

    public C1108170epo(int i, String str, String str2, String str3, String str4, int i2, String str5, String str6, String str7, boolean z, boolean z2, String str8, C1103770eii c1103770eii, String str9, int i3, int i4, String str10, String str11) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = i2;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = z;
        this.LJIIJ = z2;
        this.LJIIJJI = str8;
        this.LJIIL = c1103770eii;
        this.LJIILIIL = str9;
        this.LJIILJJIL = i3;
        this.LJIILL = i4;
        this.LJIILLIIL = str10;
        this.LJIIZILJ = str11;
    }
}
