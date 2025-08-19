package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01N8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01N8 {

    @SerializedName("sku_mappings")
    public final Map<String, String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01N8) && Intrinsics.areEqual(this.LIZ, ((C01N8) obj).LIZ);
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
        sb.append("SkuMeta(skuMappings=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, String> LIZ() {
        return this.LIZ;
    }

    public C01N8() {
        this(null);
    }

    public C01N8(Map<String, String> map) {
        this.LIZ = map;
    }
}
