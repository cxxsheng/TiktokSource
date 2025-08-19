package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0w4V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1770760w4V {

    @SerializedName("disable_camera")
    public boolean LIZ;

    @SerializedName("enable_titian")
    public boolean LIZIZ;

    @SerializedName("filter_left_right_disable")
    public boolean LJIILIIL;

    @SerializedName("disable_refactor_recorder")
    public boolean LJIILJJIL;

    @SerializedName("exit_close_camera_delay")
    public long LJIIZILJ;

    @SerializedName("enter_frame_filter_render_delay")
    public long LJIJJLI;

    @SerializedName("enable_wide_angle")
    public boolean LIZJ = true;

    @SerializedName("need_holder_frame_global")
    public boolean LIZLLL = true;

    @SerializedName("need_holder_frame")
    public boolean LJ = true;

    @SerializedName("load_frame_timeout")
    public long LJFF = 200;

    @SerializedName("switch_need_blur")
    public boolean LJI = true;

    @SerializedName("switch_shot_screen_timeout")
    public long LJII = 150;

    @SerializedName("switch_blur_duration_after_frame")
    public long LJIIIIZZ = 100;

    @SerializedName("flash_on_shoot_delay")
    public long LJIIIZ = 500;

    @SerializedName("flash_on_shoot_duration")
    public long LJIIJ = 1000;

    @SerializedName("image_save_quality")
    public int LJIIJJI = 100;

    @SerializedName("filter_intensity")
    public float LJIIL = 1.0f;

    @SerializedName("use_video_camera_mode")
    public boolean LJIILL = true;

    @SerializedName("msg_last_frame_blur_radius")
    public float LJIILLIIL = 20.0f;

    @SerializedName("enter_frame_wait_filter")
    public boolean LJIJ = true;

    @SerializedName("enter_frame_no_filter_timeout")
    public long LJIJI = PageSessionHandleDelay.DEFAULT;

    @SerializedName("enter_frame_with_filter_timeout")
    public long LJIJJ = 4000;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LJIILJJIL;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LJIJJLI;
    }

    public final long LJFF() {
        return this.LJIJI;
    }

    public final boolean LJI() {
        return this.LJIJ;
    }

    public final long LJII() {
        return this.LJIJJ;
    }

    public final long LJIIIIZZ() {
        return this.LJIIZILJ;
    }

    public final float LJIIIZ() {
        return this.LJIIL;
    }

    public final boolean LJIIJ() {
        return this.LJIILIIL;
    }

    public final int LJIIJJI() {
        return this.LJIIJJI;
    }

    public final long LJIIL() {
        return this.LJFF;
    }

    public final float LJIILIIL() {
        return this.LJIILLIIL;
    }

    public final boolean LJIILJJIL() {
        return this.LJ;
    }

    public final boolean LJIILL() {
        return this.LIZLLL;
    }

    public final long LJIILLIIL() {
        return this.LJIIJ;
    }

    public final long LJIIZILJ() {
        return this.LJIIIZ;
    }

    public final long LJIJ() {
        return this.LJIIIIZZ;
    }

    public final long LJIJI() {
        return this.LJII;
    }

    public final boolean LJIJJ() {
        return this.LJI;
    }

    public final boolean LJIJJLI() {
        return this.LJIILL;
    }
}
