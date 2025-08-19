package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01N0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01N0 {

    @SerializedName("path_replace")
    public final Map<String, String> LIZ;

    @SerializedName("query_replace")
    public final List<Map<String, String>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01N0)) {
            return false;
        }
        C01N0 c01n0 = (C01N0) obj;
        return Intrinsics.areEqual(this.LIZ, c01n0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01n0.LIZIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        List<Map<String, String>> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScanQrCodePathMatchRule(pathReplace=");
        sb.append(this.LIZ);
        sb.append(", queryReplace=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public final List<Map<String, String>> LIZIZ() {
        return this.LIZIZ;
    }

    public C01N0() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01N0(Map<String, String> map, List<? extends Map<String, String>> list) {
        this.LIZ = map;
        this.LIZIZ = list;
    }
}
