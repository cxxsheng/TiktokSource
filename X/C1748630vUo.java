package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vUo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748630vUo {

    @SerializedName("start_time")
    public final String LIZ;

    @SerializedName("end_time")
    public final String LIZIZ;

    @SerializedName("after_screen_shot_fetch_achieve")
    public final boolean LIZJ;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1748630vUo() {
        this("00:00", "00:20", true);
    }

    public C1748630vUo(String startTime, String endTime, boolean z) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        this.LIZ = startTime;
        this.LIZIZ = endTime;
        this.LIZJ = z;
    }
}
