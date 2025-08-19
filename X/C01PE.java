package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01PE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01PE {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("extra_params")
    public Map<String, String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01PE)) {
            return false;
        }
        C01PE c01pe = (C01PE) obj;
        return this.LIZ == c01pe.LIZ && Intrinsics.areEqual(this.LIZIZ, c01pe.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Map<String, String> map = this.LIZIZ;
        return i + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonGetSchemaRequest(type=");
        sb.append(this.LIZ);
        sb.append(", Params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01PE() {
        this(-1, new LinkedHashMap());
    }

    public C01PE(int i, Map<String, String> map) {
        this.LIZ = i;
        this.LIZIZ = map;
    }
}
