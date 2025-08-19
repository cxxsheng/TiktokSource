package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0Vfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807880Vfr {

    @SerializedName("max_show_login_btn_times_per_day")
    public final int LIZ;

    @SerializedName("max_play_complete_show_login_btn_times")
    public final int LIZIZ;

    @SerializedName("max_show_login_btn_times")
    public final int LIZJ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("show_frequency")
    public final int LIZLLL = 7;

    @SerializedName("button_icon")
    public final String LJ;

    @SerializedName("button_title")
    public final String LJFF;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZLLL;
    }
}
