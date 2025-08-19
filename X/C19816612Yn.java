package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Yn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19816612Yn {

    @SerializedName("style")
    public final int LIZ;

    @SerializedName("pause_video_on_show")
    public final boolean LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("detail")
    public final String LIZLLL;

    @SerializedName("detail_alignment")
    public final int LJ;

    @SerializedName("downloaded_detail")
    public final String LJFF;

    @SerializedName("downloaded_detail_alignment")
    public final int LJI;

    @SerializedName("confirm_btn_title")
    public final String LJII;

    @SerializedName("downloaded_confirm_btn_title")
    public final String LJIIIIZZ;

    @SerializedName("cancel_btn_title")
    public final String LJIIIZ;

    @SerializedName("image")
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19816612Yn)) {
            return false;
        }
        C19816612Yn c19816612Yn = (C19816612Yn) obj;
        return this.LIZ == c19816612Yn.LIZ && this.LIZIZ == c19816612Yn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19816612Yn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19816612Yn.LIZLLL) && this.LJ == c19816612Yn.LJ && Intrinsics.areEqual(this.LJFF, c19816612Yn.LJFF) && this.LJI == c19816612Yn.LJI && Intrinsics.areEqual(this.LJII, c19816612Yn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19816612Yn.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c19816612Yn.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c19816612Yn.LJIIJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJ) * 31;
        String str3 = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJI) * 31;
        String str4 = this.LJII;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJ;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return O.C("SettingsUpdateDialogConfig(style=", Integer.valueOf(this.LIZ), ", pauseVideoOnShow=", Boolean.valueOf(this.LIZIZ), ", title=", this.LIZJ, ", detailMessage=", this.LIZLLL, ", detailAlignment=", Integer.valueOf(this.LJ), ", downLoadedDetailMessage=", this.LJFF, ", downLoadedDetailAlignment=", Integer.valueOf(this.LJI), ", confirmBtnTitle=", this.LJII, ", downloadedConfirmBtnTitle=", this.LJIIIIZZ, ", cancelBtnTile=", this.LJIIIZ, ", imageUrl=", this.LJIIJ, ')');
    }

    public final String LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJIIJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZIZ;
    }

    public final int LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    public C19816612Yn(int i, boolean z, String str, String str2, int i2, String str3, int i3, String str4, String str5, String str6, String str7) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i2;
        this.LJFF = str3;
        this.LJI = i3;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = str7;
    }
}
