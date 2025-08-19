package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.032o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8211032o {

    @SerializedName("prefetch_url")
    public final String LIZ;

    @SerializedName("params_extra")
    public final Map<String, String> LIZIZ;

    @SerializedName("server_data_key")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8211032o)) {
            return false;
        }
        C8211032o c8211032o = (C8211032o) obj;
        return Intrinsics.areEqual(this.LIZ, c8211032o.LIZ) && Intrinsics.areEqual(this.LIZIZ, c8211032o.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c8211032o.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreRequestData(prefetchUrl=");
        sb.append(this.LIZ);
        sb.append(", paramsExtra=");
        sb.append(this.LIZIZ);
        sb.append(", serverDataKey=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C8211032o() {
        this(null, null, null);
    }

    public C8211032o(String str, Map<String, String> map, String str2) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = str2;
    }
}
