package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Zwj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C920260Zwj {

    @SerializedName("marquee_enable")
    public final boolean LIZ;

    @SerializedName("enable_live_tab")
    public final boolean LIZJ;

    @SerializedName("enable_float_adjust")
    public final boolean LIZLLL;

    @SerializedName("use_new_strategy")
    public final boolean LJI;

    @SerializedName("refresh_style")
    public final int LJIIIIZZ;

    @SerializedName("delay_time")
    public final long LIZIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("default_margin_bottom")
    public final int LJ = 12;

    @SerializedName("default_margin_right")
    public final int LJFF = 8;

    @SerializedName("single_internal_duration")
    public final long LJII = 3600;

    @SerializedName("max_request_time")
    public final int LJIIIZ = 1;

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public final long LJII() {
        return this.LJII;
    }

    public final int LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final boolean LJIIIZ() {
        return this.LJI;
    }
}
