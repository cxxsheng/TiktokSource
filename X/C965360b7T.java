package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b7T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965360b7T {

    @SerializedName("colorCard")
    public final Map<String, List<String>> LIZ;

    @SerializedName("half_container_type")
    public final Integer LIZIZ;

    @SerializedName("dito_enable_stick_sub_view_variable_height")
    public final Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C965360b7T)) {
            return false;
        }
        C965360b7T c965360b7T = (C965360b7T) obj;
        return Intrinsics.areEqual(this.LIZ, c965360b7T.LIZ) && Intrinsics.areEqual(this.LIZIZ, c965360b7T.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c965360b7T.LIZJ);
    }

    public final int hashCode() {
        Map<String, List<String>> map = this.LIZ;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoPageInfoExtraConfig(colorCard=");
        sb.append(this.LIZ);
        sb.append(", halfContainerType=");
        sb.append(this.LIZIZ);
        sb.append(", ditoEnableStickSubViewVariableHeight=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<String>> LIZ() {
        return this.LIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public C965360b7T() {
        this(null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C965360b7T(Map<String, ? extends List<String>> map, Integer num, Boolean bool) {
        this.LIZ = map;
        this.LIZIZ = num;
        this.LIZJ = bool;
    }
}
