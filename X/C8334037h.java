package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8334037h {

    @SerializedName("enable_strategy_optimize")
    public final boolean LIZ;

    @SerializedName("enable_strategy_types")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8334037h)) {
            return false;
        }
        C8334037h c8334037h = (C8334037h) obj;
        return this.LIZ == c8334037h.LIZ && Intrinsics.areEqual(this.LIZIZ, c8334037h.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PizzaStrategyVerifyOptimizeConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", enableStrategyTypes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public C8334037h() {
        this(false, null);
    }

    public C8334037h(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
