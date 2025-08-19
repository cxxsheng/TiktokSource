package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.096e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23593096e {

    @SerializedName("enable")
    public final int LIZ;

    @SerializedName("allow_event_types")
    public final List<String> LIZIZ;

    @SerializedName("disallow_aweme_types")
    public final List<Integer> LIZJ;

    @SerializedName("pause_button_in_left")
    public final int LIZLLL;

    @SerializedName("auto_dismiss_time")
    public final long LJ;

    @SerializedName("click_pause_exit_player_mode")
    public final int LJFF;

    @SerializedName("play_complete_recover_to_basic_mode")
    public final int LJI;

    @SerializedName("enable_anchor_show_types")
    public final List<Integer> LJII;

    @SerializedName("ad_compensate")
    public final int LJIIIIZZ;

    public final int LIZ() {
        return this.LJIIIIZZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LJ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final List<Integer> LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LIZ;
    }

    public final List<Integer> LJI() {
        return this.LJII;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public final int LJIIIIZZ() {
        return this.LJI;
    }

    public C23593096e(int i, List<String> list, List<Integer> list2, int i2, long j, int i3, int i4, List<Integer> list3, int i5) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = i2;
        this.LJ = j;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = list3;
        this.LJIIIIZZ = i5;
    }
}
