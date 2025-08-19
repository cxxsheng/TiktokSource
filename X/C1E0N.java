package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1E0N, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E0N {

    @SerializedName("follow_feed_lifestyle")
    public boolean LIZ;

    @SerializedName("need_reduce_resolution")
    public boolean LIZJ;

    @SerializedName("feed_remove_duplicates_enable")
    public boolean LJ;

    @SerializedName("1vN_background_timeout_detect")
    public JsonObject LJFF;

    @SerializedName("xplay_enter_wait_background")
    public boolean LJI;

    @SerializedName("max_load_more_times")
    public int LIZIZ = 5;

    @SerializedName("target_resolution")
    public int LIZLLL = 1080;

    public final void LJII() {
        this.LJ = false;
    }

    public final void LJIIIIZZ() {
        this.LIZ = false;
    }

    public final void LJIIIZ() {
        this.LIZIZ = 5;
    }

    public final void LJIIJ() {
        this.LIZJ = false;
    }

    public final void LJIIL() {
        this.LJI = false;
    }

    public final boolean LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final JsonObject LJ() {
        return this.LJFF;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final void LJIIJJI() {
        this.LIZLLL = 1080;
    }
}
