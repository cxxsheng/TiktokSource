package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319160CWh {

    @SerializedName("can_be_closed_id_list")
    public final List<String> LIZ;

    @SerializedName("override_config")
    public final Map<String, List<String>> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319160CWh)) {
            return false;
        }
        C319160CWh c319160CWh = (C319160CWh) obj;
        return Intrinsics.areEqual(this.LIZ, c319160CWh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319160CWh.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, List<String>> map = this.LIZIZ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BeClosedPopviewConfig(canBeClosedIdList=");
        sb.append(this.LIZ);
        sb.append(", overrideConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LIZIZ() {
        return this.LIZIZ;
    }

    public C319160CWh() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C319160CWh(List<String> list, Map<String, ? extends List<String>> map) {
        this.LIZ = list;
        this.LIZIZ = map;
    }
}
