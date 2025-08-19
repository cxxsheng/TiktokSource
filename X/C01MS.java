package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01MS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01MS {

    @SerializedName("strategys")
    public final Map<String, Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01MS) && Intrinsics.areEqual(this.LIZ, ((C01MS) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Object> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PitayaGetLandingConfigMessage(strategies=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01MS() {
        this(null);
    }

    public C01MS(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }
}
