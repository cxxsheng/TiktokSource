package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808400Vgh {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("popup_type")
    public final int LIZJ;

    @SerializedName("popup_layout")
    public final int LIZLLL;

    @SerializedName("account_popup")
    public final C808420Vgj LJ;

    @SerializedName("relation_popup")
    public final C808420Vgj LJFF;

    @SerializedName("close_vcd_v1_popup")
    public final C808420Vgj LJI;

    @SerializedName("import_fans_popup")
    public final C808420Vgj LJII;

    @SerializedName("finish_popup")
    public final C808420Vgj LJIIIIZZ;

    @SerializedName("vcd_user_info")
    public final C808270VgU LJIIIZ;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public final int LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C808400Vgh)) {
            return false;
        }
        C808400Vgh c808400Vgh = (C808400Vgh) obj;
        return this.LIZ == c808400Vgh.LIZ && Intrinsics.areEqual(this.LIZIZ, c808400Vgh.LIZIZ) && this.LIZJ == c808400Vgh.LIZJ && this.LIZLLL == c808400Vgh.LIZLLL && Intrinsics.areEqual(this.LJ, c808400Vgh.LJ) && Intrinsics.areEqual(this.LJFF, c808400Vgh.LJFF) && Intrinsics.areEqual(this.LJI, c808400Vgh.LJI) && Intrinsics.areEqual(this.LJII, c808400Vgh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c808400Vgh.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c808400Vgh.LJIIIZ) && this.LJIIJ == c808400Vgh.LJIIJ;
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        C808420Vgj c808420Vgj = this.LJ;
        int iHashCode2 = (iHashCode + (c808420Vgj == null ? 0 : c808420Vgj.hashCode())) * 31;
        C808420Vgj c808420Vgj2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (c808420Vgj2 == null ? 0 : c808420Vgj2.hashCode())) * 31;
        C808420Vgj c808420Vgj3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (c808420Vgj3 == null ? 0 : c808420Vgj3.hashCode())) * 31;
        C808420Vgj c808420Vgj4 = this.LJII;
        int iHashCode5 = (iHashCode4 + (c808420Vgj4 == null ? 0 : c808420Vgj4.hashCode())) * 31;
        C808420Vgj c808420Vgj5 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (c808420Vgj5 == null ? 0 : c808420Vgj5.hashCode())) * 31;
        C808270VgU c808270VgU = this.LJIIIZ;
        return ((iHashCode6 + (c808270VgU != null ? c808270VgU.hashCode() : 0)) * 31) + this.LJIIJ;
    }

    public final String toString() {
        return "VcdGuideResponse(statusCode=" + this.LIZ + ", statusMessage=" + this.LIZIZ + ", popupType=" + this.LIZJ + ", popupLayout=" + this.LIZLLL + ", accountPopup=" + this.LJ + ", relationPopup=" + this.LJFF + ", closeVcdV1Popup=" + this.LJI + ", importFollowersPopup=" + this.LJII + ", importFollowersFinalPopup=" + this.LJIIIIZZ + ", vcdUserInfo=" + this.LJIIIZ + ", minSupportedAppVersion=" + this.LJIIJ + ')';
    }

    public final C808420Vgj LIZ() {
        return this.LJ;
    }

    public final C808420Vgj LIZIZ() {
        return this.LJI;
    }

    public final C808420Vgj LIZJ() {
        return this.LJIIIIZZ;
    }

    public final C808420Vgj LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final C808420Vgj LJI() {
        return this.LJFF;
    }

    public final C808270VgU LJII() {
        return this.LJIIIZ;
    }

    public C808400Vgh() {
        this(0, "", 0, 0, null, null, null, null, null, null, 0);
    }

    public C808400Vgh(int i, String statusMessage, int i2, int i3, C808420Vgj c808420Vgj, C808420Vgj c808420Vgj2, C808420Vgj c808420Vgj3, C808420Vgj c808420Vgj4, C808420Vgj c808420Vgj5, C808270VgU c808270VgU, int i4) {
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        this.LIZ = i;
        this.LIZIZ = statusMessage;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = c808420Vgj;
        this.LJFF = c808420Vgj2;
        this.LJI = c808420Vgj3;
        this.LJII = c808420Vgj4;
        this.LJIIIIZZ = c808420Vgj5;
        this.LJIIIZ = c808270VgU;
        this.LJIIJ = i4;
    }
}
