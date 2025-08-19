package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0aQ3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938440aQ3 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("pre_live_delete")
    public boolean LIZLLL;

    @SerializedName("next_live_delete")
    public boolean LJ;

    @SerializedName("video_head_fix")
    public boolean LJIIJ;

    @SerializedName("off_live_hot_update")
    public boolean LJIIJJI;

    @SerializedName("downgrade_live_hot_update")
    public boolean LJIIL;

    @SerializedName("change_hot_update_type")
    public boolean LJIILIIL;

    @SerializedName("check_live_leak_opt")
    public boolean LJIILJJIL;

    @SerializedName("use_new_replace_type")
    public boolean LJIILLIIL;

    @SerializedName("use_ai_service_scene_list")
    public List<String> LJIIZILJ;

    @SerializedName("hot_update_enable")
    public boolean LIZIZ = true;

    @SerializedName("update_window_time")
    public long LIZJ = -1;

    @SerializedName("subscribe_change_index")
    public int LJFF = 1;

    @SerializedName("subscribe_start_index")
    public int LJI = 8;

    @SerializedName("subscribe_end_index")
    public int LJII = 8;

    @SerializedName("http_request_delay_time")
    public long LJIIIIZZ = 3;

    @SerializedName("round_check_duration")
    public long LJIIIZ = 3600;

    @SerializedName("check_live_scene_list")
    public List<String> LJIILL = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_hot", "homepage_follow", "homepage_fresh"});

    public final boolean LIZ() {
        return this.LJIILIIL;
    }

    public final boolean LIZIZ() {
        return this.LJIILJJIL;
    }

    public final List<String> LIZJ() {
        return this.LJIILL;
    }

    public final boolean LIZLLL() {
        return this.LJIIL;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final long LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final boolean LJIIIZ() {
        return this.LIZLLL;
    }

    public final long LJIIJ() {
        return this.LJIIIZ;
    }

    public final int LJIIJJI() {
        return this.LJFF;
    }

    public final int LJIIL() {
        return this.LJII;
    }

    public final int LJIILIIL() {
        return this.LJI;
    }

    public final long LJIILJJIL() {
        return this.LIZJ;
    }

    public final List<String> LJIILL() {
        return this.LJIIZILJ;
    }

    public final boolean LJIILLIIL() {
        return this.LJIILLIIL;
    }

    public final boolean LJIIZILJ() {
        return this.LJIIJ;
    }
}
