package X;

import com.google.gson.annotations.SerializedName;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.1B7G, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B7G {

    @SerializedName("list_preload_count")
    public int LIZ;

    @SerializedName("background_preload")
    public boolean LIZIZ;

    @SerializedName("inner_preload_enable")
    public boolean LIZJ;

    @SerializedName("inner_preload_only_autoplay")
    public boolean LIZLLL;

    @SerializedName("inner_preload_horizontal_enable")
    public boolean LJ;

    @SerializedName("inner_preload_use_out_aweme_enable")
    public boolean LJFF;

    @SerializedName("inner_preload_count")
    public int LJI;

    @SerializedName("inner_preload_video_enable")
    public boolean LJII;

    @SerializedName("inner_preload_video_strategy")
    public int LJIIIIZZ;

    @SerializedName("inner_list_preload_count")
    public final int LJIIIZ;

    @SerializedName("cover_preload_count")
    public int LJIIJ;

    @SerializedName("video_preload_count")
    public int LJIIJJI;

    @SerializedName("video_preload_with_history")
    public boolean LJIIL;

    @SerializedName("video_preload_size")
    public long LJIILIIL;

    @SerializedName("use_dynamic_preload_size")
    public boolean LJIILJJIL;

    @SerializedName("smart_prediction_enable")
    public final boolean LJIILL;

    @SerializedName("smart_prediction_start_offset")
    public final int LJIILLIIL;

    @SerializedName("smart_prediction_grope_name")
    public final String LJIIZILJ;

    @SerializedName("smart_prediction_count")
    public final int LJIJ;

    @SerializedName("smart_prediction_score_threshold")
    public final float LJIJI;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJIIJ;
    }

    public final int LIZJ() {
        return this.LJIIIZ;
    }

    public final int LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJ;
    }

    public final boolean LJI() {
        return this.LIZLLL;
    }

    public final boolean LJII() {
        return this.LJFF;
    }

    public final boolean LJIIIIZZ() {
        return this.LJII;
    }

    public final int LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJ() {
        return this.LIZ;
    }

    public final int LJIIJJI() {
        return this.LJIJ;
    }

    public final String LJIIL() {
        return this.LJIIZILJ;
    }

    public final float LJIILIIL() {
        return this.LJIJI;
    }

    public final boolean LJIILJJIL() {
        return this.LJIILL;
    }

    public final int LJIILL() {
        return this.LJIILLIIL;
    }

    public final boolean LJIILLIIL() {
        return this.LJIILJJIL;
    }

    public final long LJIIZILJ() {
        return this.LJIILIIL;
    }

    public final int LJIJ() {
        return this.LJIIJJI;
    }

    public final boolean LJIJI() {
        return this.LJIIL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v22, types: [T, java.lang.Integer] */
    public C1B7G() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 6;
        }
        this.LIZ = ((Number) callScope.getCallResult().value).intValue();
        this.LIZIZ = true;
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Boolean.TRUE;
        }
        this.LIZLLL = ((Boolean) callScope2.getCallResult().value).booleanValue();
        this.LJI = 3;
        this.LJII = true;
        this.LJIIIZ = 3;
        CallScope callScope3 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope3.getHasMatched()) {
            callScope3.getCallResult().value = 10;
        }
        this.LJIIJ = ((Number) callScope3.getCallResult().value).intValue();
        this.LJIIJJI = 1;
        this.LJIILIIL = 800L;
        this.LJIIZILJ = "";
    }
}
