package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Vp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C387001Vp {

    @SerializedName("data")
    public final Map<String, List<C964830b6c>> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C387001Vp) && Intrinsics.areEqual(this.LIZ, ((C387001Vp) obj).LIZ);
    }

    public final int hashCode() {
        Map<String, List<C964830b6c>> map = this.LIZ;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MsgReachPreVerifyComponentsConfig(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<C964830b6c>> LIZ() {
        return this.LIZ;
    }

    public C387001Vp() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C387001Vp(Map<String, ? extends List<C964830b6c>> map) {
        this.LIZ = map;
    }
}
