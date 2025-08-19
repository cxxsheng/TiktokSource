package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966840b9r {

    @SerializedName("preload_goods_detail")
    public final Boolean LIZ;

    @SerializedName("schemes")
    public final List<String> LIZIZ;

    @SerializedName("v2Schemas")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966840b9r)) {
            return false;
        }
        C966840b9r c966840b9r = (C966840b9r) obj;
        return Intrinsics.areEqual(this.LIZ, c966840b9r.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966840b9r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c966840b9r.LIZJ);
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
        sb.append("ComprehensiveLynxPreload(preloadGoodsDetail=");
        sb.append(this.LIZ);
        sb.append(", schemes=");
        sb.append(this.LIZIZ);
        sb.append(", v2Schemas=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C966840b9r() {
        this(null, null, null);
    }

    public C966840b9r(Boolean bool, List<String> list, List<String> list2) {
        this.LIZ = bool;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
