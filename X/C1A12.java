package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A12, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A12 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("start_scene")
    public final int[] LIZIZ;

    @SerializedName("report_scene")
    public final Map<String, String> LIZJ;

    @SerializedName("rate")
    public final double LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1A12)) {
            return false;
        }
        C1A12 c1a12 = (C1A12) obj;
        return this.LIZ == c1a12.LIZ && Intrinsics.areEqual(this.LIZIZ, c1a12.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1a12.LIZJ) && Double.compare(this.LIZLLL, c1a12.LIZLLL) == 0;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        int[] iArr = this.LIZIZ;
        int iHashCode = (i + (iArr == null ? 0 : Arrays.hashCode(iArr))) * 31;
        Map<String, String> map = this.LIZJ;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZLLL);
        return iHashCode2 + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImPerformanceMobAddRamConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", startScene=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", reportScene=");
        sb.append(this.LIZJ);
        sb.append(", rate=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final double LIZIZ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZJ() {
        return this.LIZJ;
    }

    public final int[] LIZLLL() {
        return this.LIZIZ;
    }

    public C1A12() {
        this(false, new int[]{15, 16, 17, 18, 19, 20, 21, 22, 23, 24}, MapsKt__MapsKt.mapOf(TuplesKt.to("10", "javaRam"), TuplesKt.to("13", "remainRam"), TuplesKt.to("14", "maxRam"), TuplesKt.to("15", "gcCount"), TuplesKt.to("16", "gcTime"), TuplesKt.to("17", "allocGcCount"), TuplesKt.to("18", "allocGcTime"), TuplesKt.to("19", "mainAllocGcCount"), TuplesKt.to("20", "mainAllocGcCount"), TuplesKt.to("21", "gcEndRamOver80"), TuplesKt.to("22", "gcEndRamOver90"), TuplesKt.to("23", "gcEndLargeRamOver80"), TuplesKt.to("24", "gcEndLargeRamOver90"), TuplesKt.to("25", "largeObjPercent")), 0.01d);
    }

    public C1A12(boolean z, int[] iArr, Map<String, String> map, double d) {
        this.LIZ = z;
        this.LIZIZ = iArr;
        this.LIZJ = map;
        this.LIZLLL = d;
    }
}
