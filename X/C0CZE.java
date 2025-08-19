package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZE, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CZE {

    @SerializedName("edge_enable")
    public boolean LIZ;

    @SerializedName("edge_bubble_conf")
    public C0CZD LIZIZ;

    @SerializedName("edge_resource_split_frame")
    public final List<Integer> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CZE)) {
            return false;
        }
        C0CZE c0cze = (C0CZE) obj;
        return this.LIZ == c0cze.LIZ && Intrinsics.areEqual(this.LIZIZ, c0cze.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cze.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C0CZD c0czd = this.LIZIZ;
        int iHashCode = (i + (c0czd == null ? 0 : c0czd.hashCode())) * 31;
        List<Integer> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EdgeConf(edgeEnable=");
        sb.append(this.LIZ);
        sb.append(", edgeBubbleConf=");
        sb.append(this.LIZIZ);
        sb.append(", edgeResourceSplitFrame=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZJ;
    }

    public C0CZE() {
        this(false, new C0CZD("再次点击可重新展开", 3), CollectionsKt__CollectionsKt.arrayListOf(162, 195, 350));
    }

    public C0CZE(boolean z, C0CZD c0czd, List<Integer> list) {
        this.LIZ = z;
        this.LIZIZ = c0czd;
        this.LIZJ = list;
    }
}
