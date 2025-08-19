package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01L0, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01L0 {

    @SerializedName("interface_header_params")
    public final Map<String, Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01L0) && Intrinsics.areEqual(this.LIZ, ((C01L0) obj).LIZ);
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
        sb.append("PoiBasicSettingsEntity(interfaceHeaderParams=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> LIZ() {
        return this.LIZ;
    }

    public C01L0() {
        this(null);
    }

    public C01L0(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }
}
