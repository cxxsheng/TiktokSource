package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586440MsZ {

    @SerializedName("filter_params")
    public final List<String> LIZ;

    @SerializedName("besides_enter_method")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C586440MsZ)) {
            return false;
        }
        C586440MsZ c586440MsZ = (C586440MsZ) obj;
        return Intrinsics.areEqual(this.LIZ, c586440MsZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c586440MsZ.LIZIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallTrafficParamsFilterConfig(filterParams=");
        sb.append(this.LIZ);
        sb.append(", besidesEnterMethod=");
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

    public C586440MsZ() {
        this(null, null);
    }

    public C586440MsZ(List<String> list, List<String> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
