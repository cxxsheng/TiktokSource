package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;

/* renamed from: X.127W, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C127W {

    @SerializedName("multi_path_enable")
    public final int LIZ;

    @SerializedName("block_rate")
    public final double LIZIZ = 0.4d;

    @SerializedName("setting_display_period")
    public final int LIZJ = 10;

    @SerializedName("setting_display_max_count")
    public final int LIZLLL = 4;

    @SerializedName("mobile_data_consumption")
    public final int LJ = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("consumption_toast_count_per_day")
    public final int LJFF = 2;

    @SerializedName("play_time")
    public final int LJI = 180;

    public final double LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final int LJI() {
        return this.LJI;
    }
}
