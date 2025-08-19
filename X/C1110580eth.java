package X;

import com.bytedance.android.ug.legacy.api.model.ApkDownloadInfoResponse;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0eth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110580eth extends C1110340etJ {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LJ = "";

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LJFF = "";

    @SerializedName("right_button_text")
    public final String LJI = "";

    @SerializedName("mini_apk_app_id")
    public final String LJII = "";

    @SerializedName("mini_apk_install_name")
    public final String LJIIIIZZ = "";

    @SerializedName("mini_apk_package_name")
    public final String LJIIIZ = "";

    @SerializedName("mini_apk_privacy_img")
    public final String LJIIJ = "";

    @SerializedName("mini_apk_begin_download_info")
    public final String LJIIJJI = "";

    @SerializedName("mini_apk_privacy_permission_link")
    public final String LJIIL = "";

    @SerializedName("mini_apk_privacy_privacy_link")
    public final String LJIILIIL = "";

    @SerializedName("mini_apk_privacy_function_link")
    public final String LJIILJJIL = "";

    @SerializedName("mini_apk_privacy_operator")
    public final String LJIILL = "";

    @SerializedName("mini_apk_download_info")
    public final ApkDownloadInfoResponse LJIILLIIL;

    public final String LJIIIIZZ() {
        return this.LJIIIZ;
    }

    @Override // X.C1110340etJ
    public final String toString() {
        return "MiniAppDesktopInstallData(title=" + this.LJ + ", description=" + this.LJFF + ", rightButtonText=" + this.LJI + ", miniAkpAppId=" + this.LJII + ", miniApkAppInstallName=" + this.LJIIIIZZ + ", miniApkAppPackageName=" + this.LJIIIZ + ", miniApkAppPrivacyImg=" + this.LJIIJ + ", miniApkBeginDownloadInfo=" + this.LJIIJJI + ", miniApkPrivacyPermissionLink=" + this.LJIIL + ", miniApkPrivacyPrivacyLink=" + this.LJIILIIL + ", miniApkPrivacyFunctionLink=" + this.LJIILJJIL + ", miniApkDownloadInfo=" + this.LJIILLIIL + ") " + super.toString();
    }
}
