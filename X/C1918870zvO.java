package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918870zvO {

    @SerializedName("enable")
    public final Boolean LIZ;

    @SerializedName("valueDiffWhiteList")
    public final List<String> LIZIZ;

    @SerializedName("valueDiffBlackList")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918870zvO)) {
            return false;
        }
        C1918870zvO c1918870zvO = (C1918870zvO) obj;
        return Intrinsics.areEqual(this.LIZ, c1918870zvO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918870zvO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1918870zvO.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiGoodsDetailTrackerDetection(enable=");
        sb.append(this.LIZ);
        sb.append(", valueDiffWhiteList=");
        sb.append(this.LIZIZ);
        sb.append(", valueDiffBlackList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public C1918870zvO() {
        this(Boolean.FALSE, null, null);
    }

    public C1918870zvO(Boolean bool, List<String> list, List<String> list2) {
        this.LIZ = bool;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
