package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.1HnF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372461HnF {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("monitor_interval")
    public final int LIZIZ = 30;

    @SerializedName("live_max_traffic")
    public final int LIZJ = CameraPositionConfigMaxFrameSize.DEFAULT;

    @SerializedName("video_max_traffic")
    public final int LIZLLL = 512;

    @SerializedName("ttnet_max_traffic")
    public final int LJ = 512;

    @SerializedName("buffer_size")
    public final int LJFF = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("buffer_min_traffic")
    public final int LJI = 10;

    public final int LIZ() {
        return this.LJI;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LIZLLL;
    }

    public final boolean LJI() {
        return this.LIZ;
    }
}
