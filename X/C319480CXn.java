package X;

import com.bytedance.android.shopping.anchorv3.repository.dto.RecommendInShopProductStruct;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319480CXn {
    public static final /* synthetic */ int LIZLLL = 0;
    public final RecommendInShopProductStruct LIZ;
    public final int LIZIZ;
    public final Map<String, Object> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319480CXn)) {
            return false;
        }
        C319480CXn c319480CXn = (C319480CXn) obj;
        return Intrinsics.areEqual(this.LIZ, c319480CXn.LIZ) && this.LIZIZ == c319480CXn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c319480CXn.LIZJ);
    }

    public final int hashCode() {
        RecommendInShopProductStruct recommendInShopProductStruct = this.LIZ;
        int iHashCode = (((recommendInShopProductStruct == null ? 0 : recommendInShopProductStruct.hashCode()) * 31) + this.LIZIZ) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPRecommendGoodsShowActionHandlerParam(showProduct=");
        sb.append(this.LIZ);
        sb.append(", index=");
        sb.append(this.LIZIZ);
        sb.append(", params=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319480CXn(RecommendInShopProductStruct recommendInShopProductStruct, int i, Map<String, ? extends Object> map) {
        this.LIZ = recommendInShopProductStruct;
        this.LIZIZ = i;
        this.LIZJ = map;
    }
}
