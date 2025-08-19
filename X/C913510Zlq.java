package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Zlq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913510Zlq {

    @SerializedName("enable_similar_image_skip_task")
    public final boolean LIZIZ;

    @SerializedName("enable")
    public boolean LIZJ;

    @SerializedName("customize_image_type")
    public final int LJI;

    @SerializedName("enable_save_image")
    public final boolean LJIIJ;

    @SerializedName("enable_dynamic_skip_task")
    public boolean LJIJ;

    @SerializedName("enable_scan_timeout")
    public boolean LJIJJ;

    @SerializedName("enable_recycle_bitmap_when_timeout")
    public boolean LJIL;

    @SerializedName("enableRandomSampling")
    public boolean LJJ;

    @SerializedName("libra_version")
    public String LJJIFFI;

    @SerializedName("test_enable")
    public final boolean LJJII;

    @SerializedName("lab_version")
    public final String LJJIII;

    @SerializedName("image_hash_tolerance")
    public final int LIZ = 5;

    @SerializedName("predict_interval")
    public long LIZLLL = 1000;

    @SerializedName("live_type")
    public List<String> LJ = CollectionsKt__CollectionsKt.arrayListOf("video_live");

    @SerializedName("enable_customize_image_size")
    public final boolean LJFF = true;

    @SerializedName("image_height")
    public final int LJII = 320;

    @SerializedName("image_width")
    public final int LJIIIIZZ = 180;

    @SerializedName("image_scale_value")
    public final float LJIIIZ = 0.8f;

    @SerializedName("scan_tool_type")
    public final int LJIIJJI = 2;

    @SerializedName("max_concurrent_detect_tasks")
    public final int LJIIL = 1;

    @SerializedName("max_detect_queue_size")
    public final int LJIILIIL = 2;

    @SerializedName("enable_multi_reader")
    public final boolean LJIILJJIL = true;

    @SerializedName("enable_vision_small_qrcode_detect")
    public final boolean LJIILL = true;

    @SerializedName("is_picture_scan_mode")
    public final boolean LJIILLIIL = true;

    @SerializedName("cacheResultDuration")
    public final float LJIIZILJ = 1.0f;

    @SerializedName("device_performance_thresholds")
    public final Map<String, Double> LJIJI = new HashMap();

    @SerializedName("timeout_ms_threshold")
    public final long LJIJJLI = 1000;

    @SerializedName("sample_threshold")
    public int LJJI = 50;

    public final float LIZ() {
        return this.LJIIZILJ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final Map<String, Double> LIZJ() {
        return this.LJIJI;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final boolean LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LJIJ;
    }

    public final boolean LJI() {
        return this.LJIILJJIL;
    }

    public final boolean LJII() {
        return this.LJJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIL;
    }

    public final boolean LJIIIZ() {
        return this.LJIIJ;
    }

    public final boolean LJIIJ() {
        return this.LJIJJ;
    }

    public final boolean LJIIJJI() {
        return this.LIZIZ;
    }

    public final boolean LJIIL() {
        return this.LJIILL;
    }

    public final int LJIILIIL() {
        return this.LJII;
    }

    public final float LJIILJJIL() {
        return this.LJIIIZ;
    }

    public final int LJIILL() {
        return this.LJIIIIZZ;
    }

    public final String LJIILLIIL() {
        return this.LJJIII;
    }

    public final String LJIIZILJ() {
        return this.LJJIFFI;
    }

    public final List<String> LJIJ() {
        return this.LJ;
    }

    public final int LJIJI() {
        return this.LJIIL;
    }

    public final int LJIJJ() {
        return this.LJIILIIL;
    }

    public final long LJIJJLI() {
        return this.LIZLLL;
    }

    public final int LJIL() {
        return this.LJJI;
    }

    public final int LJJ() {
        return this.LJIIJJI;
    }

    public final long LJJI() {
        return this.LJIJJLI;
    }

    public final boolean LJJIFFI() {
        return this.LJIILLIIL;
    }
}
