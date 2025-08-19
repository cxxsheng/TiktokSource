package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02yY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C805502yY {

    @SerializedName("param_extra")
    public final Map<String, Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C805502yY) && Intrinsics.areEqual(this.LIZ, ((C805502yY) obj).LIZ);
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
        sb.append("GetDynamicStreamDataRequest(paramExtra=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C805502yY() {
        this(null);
    }

    public C805502yY(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }
}
