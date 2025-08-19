package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;

/* renamed from: X.0xMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820630xMw {

    @SerializedName("enable_media_engine")
    public final boolean LIZ;

    @SerializedName("gl_version")
    public final int LIZIZ;

    @SerializedName("capture_width")
    public final int LIZJ;

    @SerializedName("capture_height")
    public final int LIZLLL;

    @SerializedName("capture_fps")
    public final int LJ;

    @SerializedName("fast_switch")
    public final boolean LJFF;

    @SerializedName("extra_params")
    public final String LJI;

    @SerializedName("edge_effect_render")
    public final boolean LJII;

    @SerializedName("max_allow_video_frame_interval")
    public final long LJIIIIZZ;

    @SerializedName("output_width")
    public final int LJIIIZ;

    @SerializedName("output_height")
    public final int LJIIJ;

    @SerializedName("output_fps")
    public final int LJIIJJI;

    @SerializedName("display_mode")
    public final long LJIIL;

    @SerializedName("video_black_frame_detect_threshold")
    public final int LJIILIIL;

    @SerializedName("enable_video_black_frame_detect")
    public final boolean LJIILJJIL;

    public final int LIZ() {
        return this.LJIIJJI;
    }

    public final int LIZIZ() {
        return this.LJIIJ;
    }

    public final int LIZJ() {
        return this.LJIIIZ;
    }

    public C1820630xMw() {
        this(false, 2, OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 15, false, "{\"camera_open_retry_cnt\": 30}", false, 500L, 540, 960, 15, 0L, 10, true);
    }

    public C1820630xMw(boolean z, int i, int i2, int i3, int i4, boolean z2, String str, boolean z3, long j, int i5, int i6, int i7, long j2, int i8, boolean z4) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
        this.LJFF = z2;
        this.LJI = str;
        this.LJII = z3;
        this.LJIIIIZZ = j;
        this.LJIIIZ = i5;
        this.LJIIJ = i6;
        this.LJIIJJI = i7;
        this.LJIIL = j2;
        this.LJIILIIL = i8;
        this.LJIILJJIL = z4;
    }
}
