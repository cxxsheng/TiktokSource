package X;

import com.livecore.base.tinyjson.annotations.Serialized;

/* renamed from: X.0OYV, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OYV {

    @Serialized("qulity_mode")
    public int qualityMode;

    @Serialized("strategy_adjust_mode")
    public int strategyAdjustMode = 1;

    @Serialized("category_params")
    public String categoryParams = "";

    @Serialized("bitrate_mode")
    public int bitrateMode = 1;

    @Serialized("bitrate_ratios")
    public String bitrateRatios = "";

    @Serialized("max_bps")
    public String maxBps = "";

    @Serialized("fps_ratios")
    public String fpsRatios = "";

    @Serialized("siti_type")
    public String sitiType = "";

    public final int LIZ() {
        return this.bitrateMode;
    }

    public final String LIZIZ() {
        return this.bitrateRatios;
    }

    public final String LIZJ() {
        return this.categoryParams;
    }

    public final String LIZLLL() {
        return this.fpsRatios;
    }

    public final String LJ() {
        return this.maxBps;
    }

    public final int LJFF() {
        return this.qualityMode;
    }

    public final String LJI() {
        return this.sitiType;
    }

    public final int LJII() {
        return this.strategyAdjustMode;
    }

    public final void LJIIIIZZ(int i) {
        this.strategyAdjustMode = i;
    }
}
