package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01M9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01M9 {

    @SerializedName("data")
    public final Map<String, List<String>> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01M9) && Intrinsics.areEqual(this.LIZ, ((C01M9) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, List<String>> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachRecallScenesConfig(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<String>> LIZ() {
        return this.LIZ;
    }

    public C01M9() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C01M9(Map<String, ? extends List<String>> map) {
        this.LIZ = map;
    }
}
