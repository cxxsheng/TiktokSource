package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.12Os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19791112Os {

    @SerializedName("use_app_download_task")
    public boolean LIZ;

    @SerializedName("show_notification")
    public boolean LIZLLL;

    @SerializedName("download_settings")
    public String LIZIZ = "{\"modify_force\":0}";

    @SerializedName("segment_settings")
    public String LIZJ = "{\"segment_mode\":1,\"thread_count\":6,\"url_balance\":2,\"ratio_segment\":1,\"buffer_count\":1024,\"buffer_size\":32768}";

    @SerializedName("monitor_scene")
    public String LJ = "luna_download";

    @SerializedName("mime_type")
    public String LJFF = "application/vnd.android.package-archive";

    @SerializedName("need_sdk_monitor")
    public boolean LJI = true;

    @SerializedName("retry_count")
    public int LJII = 4;

    @SerializedName("back_up_retry_count")
    public int LJIIIIZZ = 6;

    @SerializedName("task_priority")
    public int LJIIIZ = 5;

    public final int LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJII;
    }

    public final String LJI() {
        return this.LIZJ;
    }

    public final int LJII() {
        return this.LJIIIZ;
    }
}
