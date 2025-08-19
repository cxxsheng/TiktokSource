package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03W3, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03W3 {

    @SerializedName("enable")
    public final Map<String, Boolean> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C03W3) && Intrinsics.areEqual(this.LIZ, ((C03W3) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, Boolean> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Boolean> LIZ() {
        return this.LIZ;
    }

    public C03W3() {
        this(null);
    }

    public C03W3(Map<String, Boolean> map) {
        this.LIZ = map;
    }
}
