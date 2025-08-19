package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02NZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02NZ {

    @SerializedName("list")
    public final List<Map<?, ?>> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C02NZ) && Intrinsics.areEqual(this.LIZ, ((C02NZ) obj).LIZ);
    }

    public final int hashCode() {
        List<Map<?, ?>> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabGatewayDisableList(list=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Map<?, ?>> LIZ() {
        return this.LIZ;
    }

    public C02NZ() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C02NZ(List<? extends Map<?, ?>> list) {
        this.LIZ = list;
    }
}
