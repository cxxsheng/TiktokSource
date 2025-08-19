package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LV {

    @SerializedName("ext")
    public final Map<String, String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LV) && Intrinsics.areEqual(this.LIZ, ((C01LV) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, String> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetServiceContainerGlobalConfigRequest(ext=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01LV() {
        this(null);
    }

    public C01LV(Map<String, String> map) {
        this.LIZ = map;
    }
}
