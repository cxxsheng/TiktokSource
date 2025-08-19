package X;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0Oul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638760Oul {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("max_current_tasks")
    public final int LIZIZ = 1;

    @SerializedName("max_queue_size")
    public final int LIZJ = 1;

    @SerializedName("max_text_count")
    public final int LIZLLL = 1;

    @SerializedName("enable_dynamic_skip")
    public final boolean LJ = true;

    @SerializedName("device_performance_thresholds")
    public final Map<String, Double> LJFF = new HashMap();

    public final boolean LIZ() {
        return this.LIZ;
    }
}
