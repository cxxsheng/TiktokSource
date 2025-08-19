package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0BZ7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BZ7 {

    @SerializedName("total_switch")
    public boolean LIZ;

    @SerializedName("enable_linked_panel_opt")
    public boolean LIZIZ = true;

    @SerializedName("enable_order_song_panel_opt")
    public boolean LIZJ = true;

    @SerializedName("linked_panel_memory_leak_fix")
    public boolean LIZLLL = true;

    @SerializedName("linked_apply_panel_count_per_page")
    public long LJ = 10;

    @SerializedName("linked_invite_panel_count_per_page")
    public long LJFF = 15;

    @SerializedName("order_song_panel_default_count_per_page")
    public int LJI = 20;

    @SerializedName("order_song_panel_first_load_count_per_page")
    public int LJII = 8;

    @SerializedName("linked_panel_delay_load_time")
    public long LJIIIIZZ = PageSessionHandleDelay.DEFAULT;

    @SerializedName("banner_widget_delay_load_time")
    public long LJIIIZ = 1000;

    public final long LIZ() {
        return this.LJIIIZ;
    }

    public final long LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LJIIIIZZ;
    }

    public final int LJII() {
        return this.LJI;
    }

    public final int LJIIIIZZ() {
        return this.LJII;
    }

    public final boolean LJIIIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        if (this.LIZ && this.LIZLLL) {
            return true;
        }
        return false;
    }
}
