package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0rAI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582150rAI {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_landscape")
    public final boolean LIZIZ;

    @SerializedName("check_duration")
    public final int LIZJ = CameraPositionSearchWaitTime.DEFAULT;

    @SerializedName("enable_target_check")
    public final boolean LIZLLL;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }
}
