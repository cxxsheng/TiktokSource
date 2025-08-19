package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C388101Wa {

    @SerializedName("config")
    public final Map<String, C388201Wb> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C388101Wa) && Intrinsics.areEqual(this.LIZ, ((C388101Wa) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, C388201Wb> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemePrefixConfig(configMap=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, C388201Wb> LIZ() {
        return this.LIZ;
    }

    public C388101Wa() {
        this(new LinkedHashMap());
    }

    public C388101Wa(Map<String, C388201Wb> map) {
        this.LIZ = map;
    }
}
