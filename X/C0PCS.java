package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PCS, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PCS {

    @SerializedName("global_sample_rate")
    public final double LIZ;

    @SerializedName("scene_sample_rate")
    public final JsonObject LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PCS)) {
            return false;
        }
        C0PCS c0pcs = (C0PCS) obj;
        return Double.compare(this.LIZ, c0pcs.LIZ) == 0 && Intrinsics.areEqual(this.LIZIZ, c0pcs.LIZIZ);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZ);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        JsonObject jsonObject = this.LIZIZ;
        return i + (jsonObject == null ? 0 : jsonObject.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdSampleRateConfig(globalSampleRate=");
        sb.append(this.LIZ);
        sb.append(", sceneSampleRate=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final double LIZ() {
        return this.LIZ;
    }

    public final JsonObject LIZIZ() {
        return this.LIZIZ;
    }

    public C0PCS() {
        this(0.01d, null);
    }

    public C0PCS(double d, JsonObject jsonObject) {
        this.LIZ = d;
        this.LIZIZ = jsonObject;
    }
}
