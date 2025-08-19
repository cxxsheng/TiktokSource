package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.126m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197437126m {

    @SerializedName("enable")
    public Integer LIZ;

    @SerializedName("start_delay_min")
    public Integer LIZIZ;

    @SerializedName("show_times_in_period")
    public Integer LIZJ;

    @SerializedName("show_times_period_seconds")
    public Integer LIZLLL;

    @SerializedName("block_threshold")
    public Float LJ;

    @SerializedName("bitrate_kbps_threshold")
    public Integer LJFF;

    @SerializedName("bitrate_detect_period")
    public Integer LJI;

    @SerializedName("no_operation_duration_ms")
    public Integer LJII;

    @SerializedName("no_operation_interval_ms")
    public Integer LJIIIIZZ;

    @SerializedName("performance_data_cal_period")
    public Integer LJIIIZ;

    @SerializedName("performance_data_cal_times")
    public Integer LJIIJ;

    public final Integer LIZ() {
        return this.LJI;
    }

    public final Integer LIZIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LJII;
    }

    public final Integer LJ() {
        return this.LJIIIIZZ;
    }

    public final Integer LJFF() {
        return this.LJIIIZ;
    }

    public final Integer LJI() {
        return this.LJIIJ;
    }

    public final Integer LJII() {
        return this.LIZLLL;
    }

    public final Integer LJIIIIZZ() {
        return this.LIZJ;
    }

    public final Integer LJIIIZ() {
        return this.LIZIZ;
    }

    public final Float LJIIJ() {
        return this.LJ;
    }

    public C197437126m() {
        this(0, 3, 1, 604800, Float.valueOf(0.25f), 1000, 30, Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), 100, 4, 5);
    }

    public C197437126m(Integer num, Integer num2, Integer num3, Integer num4, Float f, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = f;
        this.LJFF = num5;
        this.LJI = num6;
        this.LJII = num7;
        this.LJIIIIZZ = num8;
        this.LJIIIZ = num9;
        this.LJIIJ = num10;
    }
}
