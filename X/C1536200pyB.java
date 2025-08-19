package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0pyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536200pyB {

    @SerializedName("enable_next_predict")
    public boolean LIZ;

    @SerializedName("enable_threshold_strategy")
    public boolean LJ;

    @SerializedName("predict_min_scene_avg_duration")
    public long LIZIZ = 1000;

    @SerializedName("predict_min_interval_ms")
    public long LIZJ = 1000;

    @SerializedName("predict_stats_report_interval")
    public int LIZLLL = 10;

    @SerializedName("common_strategy_threshold")
    public float LJFF = 0.2f;

    @SerializedName("top_n_strategy_n")
    public int LJI = 3;

    @SerializedName("ab_vid")
    public Long LJII = 0L;

    public final Long LIZ() {
        return this.LJII;
    }

    public final float LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LJ;
    }

    public final long LJ() {
        return this.LIZJ;
    }

    public final long LJFF() {
        return this.LIZIZ;
    }

    public final int LJI() {
        return this.LIZLLL;
    }

    public final int LJII() {
        return this.LJI;
    }
}
