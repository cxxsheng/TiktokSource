package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.07dL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1948007dL {

    @SerializedName("stall_monitor_enable")
    public int LIZ = 1;

    @SerializedName("stall_monitor_window_size")
    public int LIZIZ = 100000;

    @SerializedName("stall_monitor_downgrade_count_thresh")
    public int LIZJ = 3;

    @SerializedName("stall_monitor_downgrade_duration_thresh")
    public int LIZLLL = 3000;

    @SerializedName("stall_monitor_max_notice_count")
    public int LJ = 2;

    @SerializedName("resolution_downgrade_notice_show_time")
    public int LJFF = 3000;

    @SerializedName("resolution_downgrade_notice_anim_show")
    public int LJI;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }
}
