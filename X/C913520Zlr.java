package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Zlr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913520Zlr {

    @SerializedName("enable_dynamic_skip_task")
    public boolean LIZIZ;

    @SerializedName("enable_similar_image_skip_task")
    public final boolean LIZJ;

    @SerializedName("detect_type")
    public final int LJ;

    @SerializedName("texture_converter_type")
    public final int LJFF;

    @SerializedName("enable_save_image")
    public final boolean LJI;

    @SerializedName("enable")
    public boolean LJII;

    @SerializedName("enable_release_resource")
    public boolean LJIIIIZZ;

    @SerializedName("enable_feature_report")
    public boolean LJIIIZ;

    @SerializedName("enable_detect_result_report")
    public int LJIIJ;

    @SerializedName("lab_version")
    public final String LJIJJLI;

    @SerializedName("image_hash_tolerance")
    public final int LIZ = 5;

    @SerializedName("device_performance_thresholds")
    public final Map<String, Double> LIZLLL = new HashMap();

    @SerializedName("predict_interval")
    public int LJIIJJI = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("score_threshold")
    public double LJIIL = 0.1d;

    @SerializedName("multiple_classify_score_threshold")
    public Map<String, Double> LJIILIIL = new HashMap();

    @SerializedName("pitaya_ab_params")
    public Map<String, ? extends Object> LJIILJJIL = new HashMap();

    @SerializedName("live_type")
    public List<String> LJIILL = CollectionsKt__CollectionsKt.arrayListOf("video_live");

    @SerializedName("image_height")
    public final int LJIILLIIL = 640;

    @SerializedName("image_width")
    public final int LJIIZILJ = 360;

    @SerializedName("image_compress_rate")
    public final float LJIJ = 0.4f;

    @SerializedName("max_concurrent_detect_tasks")
    public final int LJIJI = 1;

    @SerializedName("max_detect_queue_size")
    public final int LJIJJ = 2;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJIIJ;
    }

    public final Map<String, Double> LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJII;
    }

    public final boolean LJ() {
        return this.LJIIIZ;
    }

    public final boolean LJFF() {
        return this.LJIIIIZZ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LIZJ;
    }

    public final float LJIIIIZZ() {
        return this.LJIJ;
    }

    public final int LJIIIZ() {
        return this.LIZ;
    }

    public final int LJIIJ() {
        return this.LJIILLIIL;
    }

    public final int LJIIJJI() {
        return this.LJIIZILJ;
    }

    public final String LJIIL() {
        return this.LJIJJLI;
    }

    public final List<String> LJIILIIL() {
        return this.LJIILL;
    }

    public final int LJIILJJIL() {
        return this.LJIJI;
    }

    public final int LJIILL() {
        return this.LJIJJ;
    }

    public final Map<String, Double> LJIILLIIL() {
        return this.LJIILIIL;
    }

    public final Map<String, Object> LJIIZILJ() {
        return this.LJIILJJIL;
    }

    public final int LJIJ() {
        return this.LJIIJJI;
    }

    public final double LJIJI() {
        return this.LJIIL;
    }
}
