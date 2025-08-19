package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.0Hfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C451110Hfm {

    @SerializedName("cancel_dialog_on_touch_out_side")
    public boolean LJI;

    @SerializedName("scenes_request_interval")
    public long LIZ = 60000;

    @SerializedName("app_request_interval")
    public long LIZIZ = 30000;

    @SerializedName("loop_detect_result_interval")
    public long LIZJ = 500;

    @SerializedName("loop_detect_result_timeout")
    public long LIZLLL = 2000;

    @SerializedName("auth_kill_event_interval")
    public long LJ = 3600000;

    @SerializedName("sys_dialog_show_timeout")
    public long LJFF = PageSessionHandleDelay.DEFAULT;

    @SerializedName("disable_dialog_back_btn")
    public boolean LJII = true;

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LJ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZLLL;
    }

    public final long LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LJI;
    }

    public final boolean LJI() {
        return this.LJII;
    }
}
