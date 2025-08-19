package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ue, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2055307ue {

    @SerializedName("rules")
    public final List<List<String>> LIZ;

    @SerializedName("filter_value")
    public final Object LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2055307ue)) {
            return false;
        }
        C2055307ue c2055307ue = (C2055307ue) obj;
        return Intrinsics.areEqual(this.LIZ, c2055307ue.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2055307ue.LIZIZ);
    }

    public final int hashCode() {
        List<List<String>> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterConfig(rules=");
        sb.append(this.LIZ);
        sb.append(", filterValue=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ() {
        return this.LIZIZ;
    }

    public final List<List<String>> LIZIZ() {
        return this.LIZ;
    }

    public C2055307ue() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2055307ue(List<? extends List<String>> list, Object obj) {
        this.LIZ = list;
        this.LIZIZ = obj;
    }
}
