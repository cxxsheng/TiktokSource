package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Pxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666240Pxz {

    @SerializedName("user_info_center_forward_init")
    public boolean LJFF;

    @SerializedName("total_switch")
    public boolean LIZ = true;

    @SerializedName("smooth_enter_room")
    public boolean LIZIZ = true;

    @SerializedName("load_feed_view_adapter")
    public final boolean LIZJ = true;

    @SerializedName("smooth_view_mock")
    public boolean LIZLLL = true;

    @SerializedName("feed_info_transport")
    public boolean LJ = true;

    @SerializedName("remove_frame_view_mock_when_pause")
    public boolean LJI = true;

    @SerializedName("remove_frame_view_mock_time_out")
    public long LJII = 10;

    @SerializedName("disable_wrds_when_enter_room")
    public boolean LJIIIIZZ = true;

    @SerializedName("feed_view_display_when_guest_list_ready")
    public boolean LJIIIZ = true;

    @SerializedName("avatar_anti_flink")
    public boolean LJIIJ = true;

    @SerializedName("avatar_anti_flink_debounce")
    public long LJIIJJI = 5000;

    @SerializedName("show_content_when_seat_draw_protect")
    public long LJIIL = 300;

    @SerializedName("ktv_bg_visible_fallback_time")
    public long LJIILIIL = 7000;

    public final long LIZ() {
        return this.LJIIJJI;
    }

    public final long LIZIZ() {
        return this.LJIILIIL;
    }

    public final long LIZJ() {
        return this.LJII;
    }

    public final long LIZLLL() {
        return this.LJIIL;
    }

    public final boolean LJIIJJI() {
        return this.LIZ;
    }

    public final boolean LJ() {
        if (this.LIZ && this.LJIIJ) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (this.LIZ && this.LJIIIIZZ) {
            return true;
        }
        return false;
    }

    public final boolean LJI() {
        if (this.LIZ && this.LJ) {
            return true;
        }
        return false;
    }

    public final boolean LJII() {
        if (this.LIZ && this.LJIIIZ) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIIZZ() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ() {
        if (this.LIZ && this.LIZLLL) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ() {
        if (this.LIZ && this.LJI) {
            return true;
        }
        return false;
    }

    public final boolean LJIIL() {
        if (this.LIZ && this.LJFF) {
            return true;
        }
        return false;
    }
}
