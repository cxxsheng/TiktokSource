package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.12Xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19815212Xz {

    @SerializedName("downloading_pause_show_icon")
    public boolean LJIIIIZZ;

    @SerializedName("downloading_progress_value_type")
    public int LJIIJ;

    @SerializedName("download_retry_count")
    public int LIZ = 3;

    @SerializedName("install_retry_count")
    public int LIZIZ = 3;

    @SerializedName("download_retain_limit_time")
    public int LIZJ = 15;

    @SerializedName("download_retain_max_time")
    public int LIZLLL = 60;

    @SerializedName("download_apk_invalid_days")
    public float LJ = 1.0f;

    @SerializedName("download_apk_version_black_list")
    public List<String> LJFF = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("downloading_pre_text")
    public String LJI = "下载中";

    @SerializedName("downloading_pause_pre_text")
    public String LJII = "点击继续下载";

    @SerializedName("downloading_install_progress")
    public int LJIIIZ = 100;

    @SerializedName("download_settings")
    public String LJIIJJI = "{\"modify_force\":0}";

    @SerializedName("always_download_new_apk")
    public boolean LJIIL = true;

    @SerializedName("always_download_new_compliance_info")
    public boolean LJIILIIL = true;

    @SerializedName("pause_dialog_config")
    public C12Y2 LJIILJJIL = new C12Y2();

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LJIIIZ;
    }

    public final boolean LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJIIJ;
    }

    public final int LJI() {
        return this.LIZIZ;
    }

    public final C12Y2 LJII() {
        return this.LJIILJJIL;
    }
}
