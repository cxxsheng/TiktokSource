package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Uki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785410Uki {

    @SerializedName("click_threshold_enable")
    public boolean LIZ;

    @SerializedName("click_time_threshold")
    public int LIZIZ;

    @SerializedName("click_move_distance_threshold")
    public int LIZJ;

    public final int LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickThresholdEnable:");
        sb.append(this.LIZ);
        sb.append("\n clickTimeThreshold:");
        sb.append(this.LIZIZ);
        sb.append("\n clickMoveDistanceThreshold:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
