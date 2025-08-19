package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0py9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536180py9 {

    @SerializedName("enable_url_usage_track")
    public boolean LIZ;

    @SerializedName("enable_top_usage_url_code_cache")
    public boolean LIZIZ;

    @SerializedName("enable_top_usage_url_code_cache_task")
    public boolean LIZJ;

    @SerializedName("enable_top_usage_url_code_cache_blacklist")
    public List<String> LJIIIZ;

    @SerializedName("code_cache_preload_by_score")
    public boolean LJIILL;

    @SerializedName("code_cache_preload_score_model")
    public List<Float> LJIILLIIL;

    @SerializedName("url_usage_flush_threshold")
    public int LIZLLL = 10;

    @SerializedName("url_usage_query_threshold")
    public int LJ = 10;

    @SerializedName("url_usage_flush_delay")
    public long LJFF = 2000;

    @SerializedName("url_record_table_size")
    public long LJI = 500;

    @SerializedName("url_usage_clear_threshold")
    public int LJII = 10;

    @SerializedName("url_usage_decay_factor")
    public double LJIIIIZZ = 0.2d;

    @SerializedName("top_usage_code_cache_max_size")
    public long LJIIJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    @SerializedName("code_cache_preload_interval")
    public long LJIIJJI = 240;

    @SerializedName("code_cache_preload_task_interval")
    public long LJIIL = 1000;

    @SerializedName("url_usage_query_interval")
    public long LJIILIIL = 30000;

    @SerializedName("code_cache_preload_by_pv")
    public boolean LJIILJJIL = true;

    @SerializedName("ab_vid")
    public Long LJIIZILJ = 0L;

    public final Long LIZ() {
        return this.LJIIZILJ;
    }

    public final boolean LIZIZ() {
        return this.LJIILJJIL;
    }

    public final boolean LIZJ() {
        return this.LJIILL;
    }

    public final long LIZLLL() {
        return this.LJIIJJI;
    }

    public final List<Float> LJ() {
        return this.LJIILLIIL;
    }

    public final long LJFF() {
        return this.LJIIL;
    }

    public final boolean LJI() {
        return this.LIZIZ;
    }

    public final List<String> LJII() {
        return this.LJIIIZ;
    }

    public final boolean LJIIIIZZ() {
        return this.LIZJ;
    }

    public final boolean LJIIIZ() {
        return this.LIZ;
    }

    public final long LJIIJ() {
        return this.LJIIJ;
    }

    public final long LJIIJJI() {
        return this.LJI;
    }

    public final int LJIIL() {
        return this.LJII;
    }

    public final double LJIILIIL() {
        return this.LJIIIIZZ;
    }

    public final long LJIILJJIL() {
        return this.LJFF;
    }

    public final int LJIILL() {
        return this.LIZLLL;
    }

    public final long LJIILLIIL() {
        return this.LJIILIIL;
    }

    public final int LJIIZILJ() {
        return this.LJ;
    }
}
