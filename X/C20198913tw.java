package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* renamed from: X.13tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20198913tw {

    @SerializedName("show_frequency_hours_limit")
    public int LIZIZ;

    @SerializedName("show_frequency_count_limit_app_lifecycle")
    public int LIZ = UserPublishActiveness.INVALID_VALUE;

    @SerializedName("show_frequency_count_limit")
    public int LIZJ = 1;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }
}
