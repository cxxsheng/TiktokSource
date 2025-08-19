package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LX {

    @SerializedName("disable_hot_sale_price")
    public final Boolean LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LX) && Intrinsics.areEqual(this.LIZ, ((C01LX) obj).LIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InnerFlowConfig(disableHotSalePrice=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C01LX() {
        this(null);
    }

    public C01LX(Boolean bool) {
        this.LIZ = bool;
    }
}
