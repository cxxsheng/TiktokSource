package X;

import com.bytedance.android.shopping.anchorv3.repository.dto.RecommendInShopProductStruct;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319500CXp {
    public static final /* synthetic */ int LJ = 0;
    public final RecommendInShopProductStruct LIZ;
    public final int LIZIZ;
    public final Map<String, Object> LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319500CXp)) {
            return false;
        }
        C319500CXp c319500CXp = (C319500CXp) obj;
        return Intrinsics.areEqual(this.LIZ, c319500CXp.LIZ) && this.LIZIZ == c319500CXp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c319500CXp.LIZJ) && this.LIZLLL == c319500CXp.LIZLLL;
    }

    public final int hashCode() {
        RecommendInShopProductStruct recommendInShopProductStruct = this.LIZ;
        int iHashCode = (((recommendInShopProductStruct == null ? 0 : recommendInShopProductStruct.hashCode()) * 31) + this.LIZIZ) * 31;
        Map<String, Object> map = this.LIZJ;
        return ((iHashCode + (map != null ? map.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPRecommendGoodsClickActionHandlerParam(clickedProduct=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(", isInstantRevision=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319500CXp(RecommendInShopProductStruct recommendInShopProductStruct, int i, Map<String, ? extends Object> map, boolean z) {
        this.LIZ = recommendInShopProductStruct;
        this.LIZIZ = i;
        this.LIZJ = map;
        this.LIZLLL = z;
    }
}
