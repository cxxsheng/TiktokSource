package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01QU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QU {

    @SerializedName("monitor_sample_rate")
    public Map<String, Float> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01QU) && Intrinsics.areEqual(this.LIZ, ((C01QU) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Float> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountMonitorConfig(monitorSampleRate=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Float> LIZ() {
        return this.LIZ;
    }

    public C01QU() {
        this(new LinkedHashMap());
    }

    public C01QU(Map<String, Float> map) {
        this.LIZ = map;
    }
}
