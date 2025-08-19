package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Zls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913530Zls {

    @SerializedName("enable_dynamic_skip_task")
    public boolean LIZ;

    @SerializedName("enable_similar_image_skip_task")
    public boolean LIZIZ;

    @SerializedName("enable")
    public boolean LJFF;

    @SerializedName("enable_save_image")
    public final boolean LJI;

    @SerializedName("image_hash_tolerance")
    public int LIZJ = 5;

    @SerializedName("device_performance_thresholds")
    public final Map<String, Double> LIZLLL = new HashMap();

    @SerializedName("pitaya_ab_params")
    public Map<String, ? extends Object> LJ = new HashMap();

    @SerializedName("predict_interval")
    public int LJII = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;

    @SerializedName("live_type")
    public List<String> LJIIIIZZ = CollectionsKt__CollectionsKt.arrayListOf("video_live");

    @SerializedName("enable_release_resource")
    public boolean LJIIIZ = true;

    @SerializedName("image_height")
    public final int LJIIJ = 640;

    @SerializedName("image_width")
    public final int LJIIJJI = 360;

    @SerializedName("image_compress_rate")
    public final float LJIIL = 0.9f;

    @SerializedName("max_concurrent_detect_tasks")
    public final int LJIILIIL = 1;

    @SerializedName("max_detect_queue_size")
    public final int LJIILJJIL = 2;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final Map<String, Double> LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LJFF;
    }

    public final boolean LIZLLL() {
        return this.LJIIIZ;
    }

    public final boolean LJ() {
        return this.LJI;
    }

    public final boolean LJFF() {
        return this.LIZIZ;
    }

    public final float LJI() {
        return this.LJIIL;
    }

    public final int LJII() {
        return this.LIZJ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIIZ() {
        return this.LJIIJJI;
    }

    public final List<String> LJIIJ() {
        return this.LJIIIIZZ;
    }

    public final int LJIIJJI() {
        return this.LJIILIIL;
    }

    public final int LJIIL() {
        return this.LJIILJJIL;
    }

    public final Map<String, Object> LJIILIIL() {
        return this.LJ;
    }

    public final int LJIILJJIL() {
        return this.LJII;
    }
}
