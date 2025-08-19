package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.039B, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C039B {

    @SerializedName("ttnet_log_upload")
    public final boolean LIZ;

    @SerializedName("ttnet_log_sample")
    public final Map<String, Integer> LIZIZ;

    @SerializedName("ttnet_log_strategy")
    public final Integer LIZJ;

    @SerializedName("ttnet_log_report")
    public final Map<String, Map<String, List<String>>> LIZLLL;

    @SerializedName("performance_sample_rate")
    public final int LJ;

    @SerializedName("traffic_receive_body")
    public final boolean LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C039B)) {
            return false;
        }
        C039B c039b = (C039B) obj;
        return this.LIZ == c039b.LIZ && Intrinsics.areEqual(this.LIZIZ, c039b.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c039b.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c039b.LIZLLL) && this.LJ == c039b.LJ && this.LJFF == c039b.LJFF;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        Map<String, Integer> map = this.LIZIZ;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, Map<String, List<String>>> map2 = this.LIZLLL;
        return ((((iHashCode2 + (map2 != null ? map2.hashCode() : 0)) * 31) + this.LJ) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTNetAlertReportConfig(ttnet_log_upload=");
        sb.append(this.LIZ);
        sb.append(", ttnet_log_sample=");
        sb.append(this.LIZIZ);
        sb.append(", ttnet_log_strategy=");
        sb.append(this.LIZJ);
        sb.append(", ttnet_log_report=");
        sb.append(this.LIZLLL);
        sb.append(", performance_sample_rate=");
        sb.append(this.LJ);
        sb.append(", traffic_receive_body=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final Map<String, Map<String, List<String>>> LIZJ() {
        return this.LIZLLL;
    }

    public final Map<String, Integer> LIZLLL() {
        return this.LIZIZ;
    }

    public final Integer LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LIZ;
    }

    public C039B() {
        this(false, MapsKt__MapsKt.emptyMap(), 1, MapsKt__MapsKt.emptyMap(), 0, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C039B(boolean z, Map<String, Integer> map, Integer num, Map<String, ? extends Map<String, ? extends List<String>>> map2, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = map;
        this.LIZJ = num;
        this.LIZLLL = map2;
        this.LJ = i;
        this.LJFF = z2;
    }
}
