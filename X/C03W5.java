package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03W5, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03W5 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("rate_map")
    public final List<C03W6> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03W5)) {
            return false;
        }
        C03W5 c03w5 = (C03W5) obj;
        return this.LIZ == c03w5.LIZ && Intrinsics.areEqual(this.LIZIZ, c03w5.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<C03W6> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enable=");
        sb.append(this.LIZ);
        sb.append(", rateMap=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C03W6> LIZIZ() {
        return this.LIZIZ;
    }

    public C03W5() {
        this(false, new ArrayList());
    }

    public C03W5(boolean z, List<C03W6> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
