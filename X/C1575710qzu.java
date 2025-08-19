package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0qzu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1575710qzu {

    @SerializedName("enable_opt_for_narrow")
    public boolean LIZ;

    @SerializedName("enable_delay_load")
    public boolean LIZJ;

    @SerializedName("min_width")
    public int LIZIZ = 360;

    @SerializedName("delay_time")
    public int LIZLLL = CameraPositionSearchWaitTime.DEFAULT;

    public final int LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }
}
