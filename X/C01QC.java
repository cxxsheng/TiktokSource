package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01QC, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QC {

    @SerializedName("data_source")
    public final String LIZ;

    @SerializedName("shelf_simple_info")
    public final Map<String, Object> LIZIZ;

    @SerializedName("shelf_prefetch_info")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01QC)) {
            return false;
        }
        C01QC c01qc = (C01QC) obj;
        return Intrinsics.areEqual(this.LIZ, c01qc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01qc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01qc.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Object> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrefetchData(dataSource=");
        sb.append(this.LIZ);
        sb.append(", shelfSimpleInfo=");
        sb.append(this.LIZIZ);
        sb.append(", shelfPrefetchInfo=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01QC() {
        this(null, null, null);
    }

    public C01QC(String str, Map<String, Object> map, String str2) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = str2;
    }
}
