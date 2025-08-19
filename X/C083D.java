package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083D, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083D {

    @SerializedName("dynamic_remind_multiplier")
    public final Double LIZ;

    @SerializedName("dynamic_remind_usage_range")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C083D)) {
            return false;
        }
        C083D c083d = (C083D) obj;
        return Intrinsics.areEqual((Object) this.LIZ, (Object) c083d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c083d.LIZIZ);
    }

    public final int hashCode() {
        Double d = this.LIZ;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        List<Integer> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicToastAddiction(dynamicRemindMultiplier=");
        sb.append(this.LIZ);
        sb.append(", dynamicRemindThreshold=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Double LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C083D() {
        this(null, null);
    }

    public final boolean LIZJ() {
        if (this.LIZ != null && this.LIZIZ != null) {
            return false;
        }
        return true;
    }

    public C083D(Double d, List<Integer> list) {
        this.LIZ = d;
        this.LIZIZ = list;
    }
}
