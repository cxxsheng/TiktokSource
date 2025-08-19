package X;

import com.bytedance.locallife.aweme.groupon.container.impl.model.ditoprotocol.GrouponNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bL0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973750bL0 {

    @SerializedName("pageInfo")
    public C973810bL6 LIZ;

    @SerializedName("layout")
    public Map<String, ? extends List<String>> LIZIZ;

    @SerializedName("nodes")
    public Map<String, GrouponNode> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C973750bL0)) {
            return false;
        }
        C973750bL0 c973750bL0 = (C973750bL0) obj;
        return Intrinsics.areEqual(this.LIZ, c973750bL0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c973750bL0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c973750bL0.LIZJ);
    }

    public final int hashCode() {
        C973810bL6 c973810bL6 = this.LIZ;
        int iHashCode = (c973810bL6 == null ? 0 : c973810bL6.hashCode()) * 31;
        Map<String, ? extends List<String>> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, GrouponNode> map2 = this.LIZJ;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponPageModel(pageInfo=");
        sb.append(this.LIZ);
        sb.append(", layout=");
        sb.append(this.LIZIZ);
        sb.append(", nodes=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<String>> LIZ() {
        return this.LIZIZ;
    }

    public final Map<String, GrouponNode> LIZIZ() {
        return this.LIZJ;
    }

    public final C973810bL6 LIZJ() {
        return this.LIZ;
    }

    public C973750bL0() {
        this(null, null, null);
    }

    public final void LIZLLL(Map<String, ? extends List<String>> map) {
        this.LIZIZ = map;
    }

    public final void LJ(Map<String, GrouponNode> map) {
        this.LIZJ = map;
    }

    public final void LJFF(C973810bL6 c973810bL6) {
        this.LIZ = c973810bL6;
    }

    public C973750bL0(C973810bL6 c973810bL6, Map<String, ? extends List<String>> map, Map<String, GrouponNode> map2) {
        this.LIZ = c973810bL6;
        this.LIZIZ = map;
        this.LIZJ = map2;
    }
}
