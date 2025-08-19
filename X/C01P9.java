package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01P9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01P9 {

    @SerializedName("mall_jsb_denylist")
    public List<String> LIZ;

    @SerializedName("mall_event_denylist")
    public List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01P9)) {
            return false;
        }
        C01P9 c01p9 = (C01P9) obj;
        return Intrinsics.areEqual(this.LIZ, c01p9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01p9.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallALogDenyConfig(jsbDenyList=");
        sb.append(this.LIZ);
        sb.append(", eventDenyList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    public C01P9() {
        this(null, null);
    }

    public C01P9(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
