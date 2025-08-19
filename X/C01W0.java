package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01W0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01W0 {

    @SerializedName("CheckResult")
    public Map<String, Integer> LIZ;

    @SerializedName("CommonBarInfo")
    public Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01W0)) {
            return false;
        }
        C01W0 c01w0 = (C01W0) obj;
        return Intrinsics.areEqual(this.LIZ, c01w0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01w0.LIZIZ);
    }

    public final int hashCode() {
        Map<String, Integer> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<String, String> map2 = this.LIZIZ;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeCheckResult(checkResult=");
        sb.append(this.LIZ);
        sb.append(", bottomBarMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, Integer> LIZIZ() {
        return this.LIZ;
    }

    public C01W0() {
        this(null, null);
    }

    public C01W0(Map<String, Integer> map, Map<String, String> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
