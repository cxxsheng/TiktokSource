package X;

import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0a4Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925110a4Y {

    @SerializedName("enable")
    public boolean LIZIZ;

    @SerializedName("close_card_opt")
    public boolean LJII;

    @SerializedName("disable_when_slide")
    public boolean LJIIJ;

    @SerializedName("enable_preload_cover")
    public boolean LJIIJJI;

    @SerializedName("strategy")
    public int LJIILIIL;

    @SerializedName(Scene.SCENE_SERVICE)
    public String LIZ = "";

    @SerializedName("style")
    public int LIZJ = -1;

    @SerializedName("trigger_strategy")
    public int LIZLLL = 1;

    @SerializedName("stay_time")
    public int LJ = -1;

    @SerializedName("max_request_count")
    public int LJFF = -1;

    @SerializedName("refresh_interval")
    public int LJI = -1;

    @SerializedName("max_close_times")
    public int LJIIIIZZ = -1;

    @SerializedName("max_block_day")
    public int LJIIIZ = -1;
    public String LJIIL = "";

    @SerializedName("api_timeout")
    public final int LJIILJJIL = 15000;

    public final void LJIILJJIL() {
        this.LIZJ = 2;
    }

    public final int LIZ() {
        return this.LJIILJJIL;
    }

    public final boolean LIZIZ() {
        return this.LJII;
    }

    public final boolean LIZJ() {
        return this.LJIIJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LJIIJJI;
    }

    public final int LJFF() {
        return this.LJIIIZ;
    }

    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public final int LJII() {
        return this.LJFF;
    }

    public final int LJIIIIZZ() {
        return this.LJI;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public final int LJIIJ() {
        return this.LJ;
    }

    public final int LJIIJJI() {
        return this.LJIILIIL;
    }

    public final int LJIIL() {
        return this.LIZJ;
    }

    public final int LJIILIIL() {
        return this.LIZLLL;
    }

    public final String toString() {
        return "LivePreviewCardConfig(scene='" + this.LIZ + "', enable=" + this.LIZIZ + ", style=" + this.LIZJ + ", triggerStrategy=" + this.LIZLLL + ", stayTime=" + this.LJ + ", maxRequestCount=" + this.LJFF + ", refreshInterval=" + this.LJI + ", closeCarOpt=" + this.LJII + ", maxCloseTimes=" + this.LJIIIIZZ + ", maxBlockDay=" + this.LJIIIZ + ", disableWhenSlide=" + this.LJIIJ + ", strategy=" + this.LJIILIIL + ')';
    }
}
