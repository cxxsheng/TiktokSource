package X;

import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342471Gfy {
    public final LiveGoodsShelvesCard LIZ;
    public final Map<String, Object> LIZIZ;
    public Map<String, Object> LIZJ;
    public boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2342471Gfy)) {
            return false;
        }
        C2342471Gfy c2342471Gfy = (C2342471Gfy) obj;
        return Intrinsics.areEqual(this.LIZ, c2342471Gfy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2342471Gfy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2342471Gfy.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        Map<String, Object> map = this.LIZJ;
        return iHashCode + (map == null ? 0 : map.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsShelfCardDataWrapper(nativeShelvesCardData=");
        sb.append(this.LIZ);
        sb.append(", lynxCardData=");
        sb.append(this.LIZIZ);
        sb.append(", dslCardData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2342471Gfy(LiveGoodsShelvesCard nativeShelvesCardData, Map<String, Object> lynxCardData, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(nativeShelvesCardData, "nativeShelvesCardData");
        Intrinsics.checkNotNullParameter(lynxCardData, "lynxCardData");
        this.LIZ = nativeShelvesCardData;
        this.LIZIZ = lynxCardData;
        this.LIZJ = map;
    }
}
