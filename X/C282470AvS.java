package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AvS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282470AvS {

    @SerializedName("enable_tea_cid")
    public final List<String> LIZ;

    @SerializedName("aspect_max_limit")
    public final Map<String, Integer> LIZIZ;

    @SerializedName("report_tea_aspect")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C282470AvS)) {
            return false;
        }
        C282470AvS c282470AvS = (C282470AvS) obj;
        return Intrinsics.areEqual(this.LIZ, c282470AvS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c282470AvS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c282470AvS.LIZJ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, Integer> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReportConfig(enableTeaReportCidList=");
        sb.append(this.LIZ);
        sb.append(", aspectMaxLimit=");
        sb.append(this.LIZIZ);
        sb.append(", reportTeaAspect=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Integer> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public C282470AvS() {
        this(null, null, null);
    }

    public final boolean LIZIZ() {
        List<String> list = this.LIZ;
        if (list != null) {
            return list.contains("*");
        }
        return false;
    }

    public C282470AvS(List<String> list, Map<String, Integer> map, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = map;
        this.LIZJ = list2;
    }
}
