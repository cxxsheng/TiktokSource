package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0EmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378850EmW {

    @SerializedName("local_modify_scene_blacklist")
    public final List<String> LIZ;

    @SerializedName("soft_delete_disable")
    public final boolean LIZIZ;

    @SerializedName("is_report_disable")
    public final boolean LIZJ;

    @SerializedName("get_row_size")
    public final int LIZLLL = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("report_interval")
    public final long LJ = 600;

    @SerializedName("db_read_success_monitor")
    public final boolean LJFF = true;

    @SerializedName("init_delay")
    public final long LJI = 2000;

    @SerializedName("init_at_main_activity")
    public final boolean LJII = true;

    @SerializedName("disable_db_launch_interval")
    public final long LJIIIIZZ;

    @SerializedName("out_sync_interval")
    public final long LJIIIZ;

    @SerializedName("out_sync_table_black_list")
    public final List<String> LJIIJ;

    @SerializedName("init_register_first")
    public final boolean LJIIJJI;

    @SerializedName("out_multi_sync_interval")
    public final long LJIIL;

    public final boolean LIZ() {
        return this.LJFF;
    }

    public final long LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final List<String> LJ() {
        return this.LIZ;
    }

    public final long LJFF() {
        return this.LJIIL;
    }

    public final long LJI() {
        return this.LJIIIZ;
    }

    public final List<String> LJII() {
        return this.LJIIJ;
    }

    public final long LJIIIIZZ() {
        return this.LJ;
    }

    public final boolean LJIIIZ() {
        return this.LIZIZ;
    }

    public final boolean LJIIJ() {
        return this.LIZJ;
    }

    public C378850EmW() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.LJIIIZ = timeUnit.toMillis(30L);
        this.LJIIJJI = true;
        this.LJIIL = timeUnit.toMillis(120L);
    }
}
