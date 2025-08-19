package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14wD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20467814wD {

    @SerializedName("cursor")
    public final long LIZ;

    @SerializedName("category")
    public final List<Object> LIZIZ;

    @SerializedName("template")
    public final List<C2318401FiF> LIZJ;

    @SerializedName("filtered_template")
    public final List<C779590UbK> LIZLLL;

    @SerializedName("has_next")
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20467814wD)) {
            return false;
        }
        C20467814wD c20467814wD = (C20467814wD) obj;
        return this.LIZ == c20467814wD.LIZ && Intrinsics.areEqual(this.LIZIZ, c20467814wD.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20467814wD.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c20467814wD.LIZLLL) && this.LJ == c20467814wD.LJ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<Object> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<C2318401FiF> list2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C779590UbK> list3 = this.LIZLLL;
        return ((iHashCode2 + (list3 != null ? list3.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DataListInfo(cursor=");
        sb.append(this.LIZ);
        sb.append(", category=");
        sb.append(this.LIZIZ);
        sb.append(", template=");
        sb.append(this.LIZJ);
        sb.append(", filterMessage=");
        sb.append(this.LIZLLL);
        sb.append(", hasNext=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C779590UbK> LIZ() {
        return this.LIZLLL;
    }

    public final List<C2318401FiF> LIZIZ() {
        return this.LIZJ;
    }

    public C20467814wD() {
        this(0L, null, null, null, false);
    }

    public C20467814wD(long j, List<Object> list, List<C2318401FiF> list2, List<C779590UbK> list3, boolean z) {
        this.LIZ = j;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = list3;
        this.LJ = z;
    }
}
