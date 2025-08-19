package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.0iqk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1262510iqk {

    @SerializedName("is_open")
    public boolean LIZ;

    @SerializedName("oom_collect_rate")
    public int LIZIZ;

    @SerializedName("gc_finish_collect_rate")
    public int LIZJ;

    @SerializedName("gc_max_free_memory")
    public long LIZLLL;

    @SerializedName("gc_pre_collect_rate")
    public int LJ;

    @SerializedName("gc_pre_detail_collect_rate")
    public Map<Integer, Integer> LJFF;

    @SerializedName("update_to_rig")
    public boolean LJI = true;

    @SerializedName("collectOtherProcesses")
    public List<String> LJII;

    @SerializedName("old_vision_ignore_days")
    public int LJIIIIZZ;

    @SerializedName("update_interval_hour")
    public int LJIIIZ;

    public final void LJI() {
        this.LIZ = true;
    }

    public final List<String> LIZ() {
        return this.LJII;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJ() {
        return this.LJIIIZ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }
}
