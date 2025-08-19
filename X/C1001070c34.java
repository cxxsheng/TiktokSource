package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c34, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001070c34 {

    @SerializedName("enable_image_set_high_priority")
    public final Integer LIZ;

    @SerializedName("enable_image_set_custom_cache")
    public final Integer LIZIZ;

    @SerializedName("allow_set_custom_cache_order")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1001070c34)) {
            return false;
        }
        C1001070c34 c1001070c34 = (C1001070c34) obj;
        return Intrinsics.areEqual(this.LIZ, c1001070c34.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1001070c34.LIZIZ) && this.LIZJ == c1001070c34.LIZJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(enableHighPriority=");
        sb.append(this.LIZ);
        sb.append(", enableCustomCache=");
        sb.append(this.LIZIZ);
        sb.append(", allowOrder=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public C1001070c34() {
        this(null, null, 5);
    }

    public C1001070c34(Integer num, Integer num2, int i) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = i;
    }
}
