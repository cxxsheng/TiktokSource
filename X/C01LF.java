package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.01LF, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LF {

    @SerializedName("enable")
    public boolean LIZ = true;

    @SerializedName("maxStartStageDuration")
    public long LIZIZ = 180000;

    @SerializedName("maxCrashCount")
    public int LIZJ = 3;

    @SerializedName("requestQuietPeriod")
    public long LIZLLL = 600000;

    @SerializedName("protectedPeriod")
    public long LJ = 86400000;

    @SerializedName("accumulativeCrashCount")
    public long LJFF = 2;

    @SerializedName("maxCrashInQuietCount")
    public long LJI = 5;

    @SerializedName("smartRequestQuietPeriod")
    public long LJII = 5400000;

    @SerializedName("smartAccumulativeCrashCount")
    public long LJIIIIZZ = 2;

    @SerializedName("smartMaxCrashInQuietCount")
    public long LJIIIZ = 5;

    @SerializedName("stackSameThreshold")
    public double LJIIJ = -1.0d;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartProtectorConfig{enable=");
        sb.append(this.LIZ);
        sb.append(", maxCrashCount=");
        sb.append(this.LIZJ);
        sb.append(", maxStartStageDuration=");
        sb.append(this.LIZIZ);
        sb.append(", requestQuietPeriod=");
        sb.append(this.LIZLLL);
        sb.append(", protectedPeriod=");
        sb.append(this.LJ);
        sb.append(", accumulativeCrashCount=");
        sb.append(this.LJFF);
        sb.append(", maxCrashInQuietCount=");
        sb.append(this.LJI);
        sb.append(", smartRequestQuietPeriod=");
        sb.append(this.LJII);
        sb.append(", smartAccumulativeCrashCount=");
        sb.append(this.LJIIIIZZ);
        sb.append(", smartMaxCrashInQuietCount=");
        sb.append(this.LJIIIZ);
        sb.append(", stackSameThreshold=");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
