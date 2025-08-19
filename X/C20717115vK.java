package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.15vK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20717115vK {

    @SerializedName("enable_scan_video")
    public final boolean LIZ;

    @SerializedName("water_mark_video_start_time")
    public final int LJ;

    @SerializedName("enable_video_reflow")
    public final boolean LJI;

    @SerializedName("enable_read_implicit_video")
    public final boolean LIZIZ = true;

    @SerializedName("video_scan_time_to_last")
    public final int LIZJ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("video_scan_timeout")
    public final int LIZLLL = 5000;

    @SerializedName("water_mark_video_end_time")
    public final int LJFF = 3000;

    @SerializedName("enable_scan_monitor")
    public final boolean LJII = true;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LJII;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final boolean LIZLLL() {
        return this.LJI;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final int LJFF() {
        return this.LIZJ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final int LJII() {
        return this.LJ;
    }
}
