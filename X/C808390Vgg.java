package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vgg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808390Vgg {

    @SerializedName("popup_type")
    public final int LIZ;

    @SerializedName("popup_layout")
    public final int LIZIZ;

    @SerializedName("account_popup")
    public final C808420Vgj LIZJ;

    @SerializedName("relation_popup")
    public final C808420Vgj LIZLLL;

    @SerializedName("close_vcd_v1_popup")
    public final C808420Vgj LJ;

    @SerializedName("import_fans_popup")
    public final C808420Vgj LJFF;

    @SerializedName("finish_popup")
    public final C808420Vgj LJI;

    @SerializedName("jump_to_hotsoon")
    public final C808420Vgj LJII;

    @SerializedName("vcd_user_info")
    public final C808270VgU LJIIIIZZ;

    @SerializedName(Constants.EXTRA_KEY_APP_VERSION)
    public final int LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C808390Vgg)) {
            return false;
        }
        C808390Vgg c808390Vgg = (C808390Vgg) obj;
        return this.LIZ == c808390Vgg.LIZ && this.LIZIZ == c808390Vgg.LIZIZ && Intrinsics.areEqual(this.LIZJ, c808390Vgg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c808390Vgg.LIZLLL) && Intrinsics.areEqual(this.LJ, c808390Vgg.LJ) && Intrinsics.areEqual(this.LJFF, c808390Vgg.LJFF) && Intrinsics.areEqual(this.LJI, c808390Vgg.LJI) && Intrinsics.areEqual(this.LJII, c808390Vgg.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c808390Vgg.LJIIIIZZ) && this.LJIIIZ == c808390Vgg.LJIIIZ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        C808420Vgj c808420Vgj = this.LIZJ;
        int iHashCode = (i + (c808420Vgj == null ? 0 : c808420Vgj.hashCode())) * 31;
        C808420Vgj c808420Vgj2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c808420Vgj2 == null ? 0 : c808420Vgj2.hashCode())) * 31;
        C808420Vgj c808420Vgj3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (c808420Vgj3 == null ? 0 : c808420Vgj3.hashCode())) * 31;
        C808420Vgj c808420Vgj4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c808420Vgj4 == null ? 0 : c808420Vgj4.hashCode())) * 31;
        C808420Vgj c808420Vgj5 = this.LJI;
        int iHashCode5 = (iHashCode4 + (c808420Vgj5 == null ? 0 : c808420Vgj5.hashCode())) * 31;
        C808420Vgj c808420Vgj6 = this.LJII;
        int iHashCode6 = (iHashCode5 + (c808420Vgj6 == null ? 0 : c808420Vgj6.hashCode())) * 31;
        C808270VgU c808270VgU = this.LJIIIIZZ;
        return ((iHashCode6 + (c808270VgU != null ? c808270VgU.hashCode() : 0)) * 31) + this.LJIIIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VcdSettingsModel(popupType=");
        sb.append(this.LIZ);
        sb.append(", popupLayout=");
        sb.append(this.LIZIZ);
        sb.append(", accountPopup=");
        sb.append(this.LIZJ);
        sb.append(", relationPopup=");
        sb.append(this.LIZLLL);
        sb.append(", closeVcdV1Popup=");
        sb.append(this.LJ);
        sb.append(", importFollowersPopup=");
        sb.append(this.LJFF);
        sb.append(", importFollowersFinalPopup=");
        sb.append(this.LJI);
        sb.append(", jumpToHotsoonContent=");
        sb.append(this.LJII);
        sb.append(", vcdUserInfo=");
        sb.append(this.LJIIIIZZ);
        sb.append(", minSupportedAppVersion=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C808420Vgj LIZ() {
        return this.LIZJ;
    }

    public final C808420Vgj LIZIZ() {
        return this.LJ;
    }

    public final C808420Vgj LIZJ() {
        return this.LJI;
    }

    public final C808420Vgj LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LJIIIZ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final C808420Vgj LJI() {
        return this.LIZLLL;
    }

    public final C808270VgU LJII() {
        return this.LJIIIIZZ;
    }

    public C808390Vgg() {
        this(0, 0, null, null, null, null, null, null, null, 0);
    }

    public C808390Vgg(int i, int i2, C808420Vgj c808420Vgj, C808420Vgj c808420Vgj2, C808420Vgj c808420Vgj3, C808420Vgj c808420Vgj4, C808420Vgj c808420Vgj5, C808420Vgj c808420Vgj6, C808270VgU c808270VgU, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c808420Vgj;
        this.LIZLLL = c808420Vgj2;
        this.LJ = c808420Vgj3;
        this.LJFF = c808420Vgj4;
        this.LJI = c808420Vgj5;
        this.LJII = c808420Vgj6;
        this.LJIIIIZZ = c808270VgU;
        this.LJIIIZ = i3;
    }
}
