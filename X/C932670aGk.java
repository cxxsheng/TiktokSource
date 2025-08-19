package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0aGk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C932670aGk {

    @SerializedName("revisit_area_unfold_check_duration")
    public long LIZ = 86400;

    @SerializedName("all_anim_show_duration")
    public long LIZIZ = 86400;

    @SerializedName("gesture_show_max_limit")
    public int LIZJ = 3;

    @SerializedName("slide_up_gesture_task_delay_time")
    public int LIZLLL = 10;

    @SerializedName("click_capsule_task_delay_time")
    public int LJ = 6;

    @SerializedName("revisit_start_live_task_delay_time")
    public int LJFF = 3;

    @SerializedName("revisit_start_live_show_max_limit")
    public int LJI = 1;

    @SerializedName("revisit_start_live_anim_show_time")
    public int LJII = 10;

    @SerializedName("watch_layers")
    public List<Integer> LJIIIIZZ = CollectionsKt__CollectionsJVMKt.listOf(4);

    @SerializedName("slide_up_gesture_text")
    public String LJIIIZ = "上滑查看更多精彩直播";

    @SerializedName("click_gesture_text")
    public String LJIIJ = "点击查看更多";

    @SerializedName("gesture_show_gap_time")
    public int LJIIJJI = 3600;

    @SerializedName("enable_server_unfold")
    public boolean LJIIL;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final boolean LIZLLL() {
        return this.LJIIL;
    }

    public final int LJ() {
        return this.LJIIJJI;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final long LJI() {
        return this.LIZ;
    }

    public final int LJII() {
        return this.LJII;
    }

    public final int LJIIIIZZ() {
        return this.LJFF;
    }

    public final int LJIIIZ() {
        return this.LIZLLL;
    }

    public final String LJIIJ() {
        return this.LJIIIZ;
    }

    public final List<Integer> LJIIJJI() {
        return this.LJIIIIZZ;
    }
}
