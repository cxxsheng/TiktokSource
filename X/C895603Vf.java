package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C895603Vf {

    @SerializedName("enable")
    public int LIZ;

    @SerializedName("threshold")
    public int LIZIZ;

    @SerializedName("instant_report_array")
    public String[] LIZJ;

    @SerializedName("action_score_map")
    public Map<String, Integer> LIZLLL;

    @SerializedName("reset_log_array")
    public String[] LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C895603Vf)) {
            return false;
        }
        C895603Vf c895603Vf = (C895603Vf) obj;
        return this.LIZ == c895603Vf.LIZ && this.LIZIZ == c895603Vf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c895603Vf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c895603Vf.LIZLLL) && Intrinsics.areEqual(this.LJ, c895603Vf.LJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        String[] strArr = this.LIZJ;
        int iHashCode = (i + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        Map<String, Integer> map = this.LIZLLL;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String[] strArr2 = this.LJ;
        return iHashCode2 + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnforceLogConfigBean(enable=");
        sb.append(this.LIZ);
        sb.append(", threshold=");
        sb.append(this.LIZIZ);
        sb.append(", instantReportArray=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", actionScoreMap=");
        sb.append(this.LIZLLL);
        sb.append(", resetLogArray=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Integer> LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String[] LIZJ() {
        return this.LIZJ;
    }

    public final String[] LIZLLL() {
        return this.LJ;
    }

    public final int LJ() {
        return this.LIZIZ;
    }

    public C895603Vf() {
        this(0, -1, new String[0], MapsKt__MapsKt.emptyMap(), new String[0]);
    }

    public C895603Vf(int i, int i2, String[] strArr, Map<String, Integer> map, String[] strArr2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = strArr;
        this.LIZLLL = map;
        this.LJ = strArr2;
    }
}
