package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;

/* renamed from: X.0py8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1536170py8 {

    @SerializedName("enable_scene_recognize")
    public boolean LIZ;

    @SerializedName("enable_na_stack_store")
    public boolean LIZIZ;

    @SerializedName("enable_view_attach_without_session_id")
    public boolean LIZJ;

    @SerializedName("enable_scene_bcm_chain_info")
    public boolean LIZLLL;

    @SerializedName("is_domain_standard")
    public boolean LJFF;

    @SerializedName("page_stack_black_list")
    public List<String> LJII;

    @SerializedName("page_stack_white_lite")
    public List<String> LJIIIIZZ;

    @SerializedName("bcm_chain_length")
    public int LJ = 3;

    @SerializedName("page_stack_subscribe_delay")
    public long LJI = 60000;

    @SerializedName("hybrid_view_window_duration_ms")
    public long LJIIIZ = PageSessionHandleDelay.DEFAULT;

    @SerializedName("page_stack_window_duration_ms")
    public long LJIIJ = 2000;

    @SerializedName("hot_url_cache_max_size")
    public int LJIIJJI = 100;

    @SerializedName("scene_count_map_max_size")
    public int LJIIL = 50;

    @SerializedName("scene_recognize_jaccard_threshold")
    public double LJIILIIL = 0.7d;

    @SerializedName("scene_recognize_cosine_threshold")
    public double LJIILJJIL = 0.7d;

    @SerializedName("recent_scene_lru_cache_max_size")
    public int LJIILL = 5;

    @SerializedName("scene_table_max_count")
    public int LJIILLIIL = 1000;

    @SerializedName("transition_table_max_count")
    public int LJIIZILJ = 1000;

    @SerializedName("sqlite_data_expire_ms")
    public long LJIJ = 2592000000L;

    @SerializedName("sqlite_clean_threshold")
    public int LJIJI = 5;

    @SerializedName("sqlite_trans_flush_threshold")
    public int LJIJJ = 5;

    public final int LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LJIIJJI;
    }

    public final long LJI() {
        return this.LJIIIZ;
    }

    public final List<String> LJII() {
        return this.LJII;
    }

    public final long LJIIIIZZ() {
        return this.LJI;
    }

    public final List<String> LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final long LJIIJ() {
        return this.LJIIJ;
    }

    public final int LJIIJJI() {
        return this.LJIILL;
    }

    public final int LJIIL() {
        return this.LJIIL;
    }

    public final double LJIILIIL() {
        return this.LJIILJJIL;
    }

    public final double LJIILJJIL() {
        return this.LJIILIIL;
    }

    public final int LJIILL() {
        return this.LJIILLIIL;
    }

    public final int LJIILLIIL() {
        return this.LJIJI;
    }

    public final long LJIIZILJ() {
        return this.LJIJ;
    }

    public final int LJIJ() {
        return this.LJIJJ;
    }

    public final int LJIJI() {
        return this.LJIIZILJ;
    }

    public final boolean LJIJJ() {
        return this.LJFF;
    }
}
