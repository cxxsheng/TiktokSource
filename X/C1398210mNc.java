package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.List;

/* renamed from: X.0mNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1398210mNc {

    @SerializedName("playlet_history_record_enable_previous_page")
    public final List<String> LIZ;

    @SerializedName("playlet_history_record_limitation")
    public final int LIZIZ = CameraPositionSearchWaitTime.DEFAULT;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }
}
