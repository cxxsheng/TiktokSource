package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342481Gfz {
    public final LiveGoodsShelvesCard LIZ;
    public final Map<String, Object> LIZIZ;
    public Map<String, Object> LIZJ;
    public boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2342481Gfz)) {
            return false;
        }
        C2342481Gfz c2342481Gfz = (C2342481Gfz) obj;
        return Intrinsics.areEqual(this.LIZ, c2342481Gfz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2342481Gfz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2342481Gfz.LIZJ);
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

    public C2342481Gfz(LiveGoodsShelvesCard nativeShelvesCardData, Map<String, Object> lynxCardData, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(nativeShelvesCardData, "nativeShelvesCardData");
        Intrinsics.checkNotNullParameter(lynxCardData, "lynxCardData");
        this.LIZ = nativeShelvesCardData;
        this.LIZIZ = lynxCardData;
        this.LIZJ = map;
    }
}
