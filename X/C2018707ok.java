package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2018707ok {

    @SerializedName("status_code_list")
    public final List<Integer> LIZ;

    @SerializedName("check_code_list")
    public final List<Long> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2018707ok)) {
            return false;
        }
        C2018707ok c2018707ok = (C2018707ok) obj;
        return Intrinsics.areEqual(this.LIZ, c2018707ok.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2018707ok.LIZIZ);
    }

    public final int hashCode() {
        List<Integer> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Long> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShieldToastConfig(statusCodeList=");
        sb.append(this.LIZ);
        sb.append(", checkCodeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Long> LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZ;
    }

    public C2018707ok() {
        this(null, null);
    }

    public C2018707ok(List<Integer> list, List<Long> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
