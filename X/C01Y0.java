package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Y0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Y0 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("default_max_waiting_time")
    public final long LIZIZ;

    @SerializedName("max_waiting_time_map")
    public final Map<String, Long> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01Y0)) {
            return false;
        }
        C01Y0 c01y0 = (C01Y0) obj;
        return this.LIZ == c01y0.LIZ && this.LIZIZ == c01y0.LIZIZ && Intrinsics.areEqual(this.LIZJ, c01y0.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, Long> map = this.LIZJ;
        return i2 + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleWaitInPopViewConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", defaultMaxWaitingTime=");
        sb.append(this.LIZIZ);
        sb.append(", maxWaitingTimeMap=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final Map<String, Long> LIZJ() {
        return this.LIZJ;
    }

    public C01Y0() {
        this(false, 5000L, null);
    }

    public C01Y0(boolean z, long j, Map<String, Long> map) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = map;
    }
}
