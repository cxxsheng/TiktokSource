package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.12md, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19898812md {

    @SerializedName("expire_days")
    public int LIZ = 7;

    @SerializedName("check_sensor_threshold")
    public int LIZIZ = 800;

    @SerializedName("fallback_config")
    public int LIZJ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SplashParallaxConfig(fallbackExpireDays=");
        sb.append(this.LIZ);
        sb.append(", checkSensorThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", fallbackConfig=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
