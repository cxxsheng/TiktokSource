package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysChangeAB;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.12PV, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12PV {

    @SerializedName("delay_time_exit_chat")
    public long LJI;

    @SerializedName("use_downloaded_apk_cache")
    public boolean LJII;

    @SerializedName("check_downloaded_apk_cache_version_opt")
    public boolean LJIIIZ;

    @SerializedName("apk_install_dialog_btn_text")
    public String LJIIJ;

    @SerializedName("install_downloaded_apk_before_dialog_scene_white_list")
    public List<String> LJIIJJI;

    @SerializedName("max_time_delay_opt1")
    public long LIZ = 120000;

    @SerializedName("interval_time_opt1")
    public long LIZIZ = 60000;

    @SerializedName("max_time_delay_opt2")
    public long LIZJ = 120000;

    @SerializedName("delay_time_feed_select")
    public long LIZLLL = 1000;

    @SerializedName("delay_time_comment_dialog_close")
    public long LJ = 500;

    @SerializedName("delay_time_profile_back")
    public long LJFF = 500;

    @SerializedName("use_downloaded_apk_cache_expired_time")
    public long LJIIIIZZ = 604800000;

    public final boolean LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIIJ;
    }

    public final long LIZJ() {
        return this.LJIIIIZZ;
    }

    public C12PV() {
        String str;
        if (DownloadComplianceKeysChangeAB.LIZ()) {
            str = "去汽水音乐听完整版";
        } else {
            str = "去汽水听完整版";
        }
        this.LJIIJ = str;
        this.LJIIJJI = CollectionsKt__CollectionsKt.emptyList();
    }
}
