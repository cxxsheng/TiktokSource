package X;

import com.bytedance.android.format.model.CommodityData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DyJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277401DyJ implements State {
    public final CommodityData a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2277401DyJ) && Intrinsics.areEqual(this.a, ((C2277401DyJ) obj).a);
    }

    public final int hashCode() {
        CommodityData commodityData = this.a;
        if (commodityData == null) {
            return 0;
        }
        return commodityData.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FormatLivePromotionCardState(commodityData=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2277401DyJ() {
        this(null);
    }

    public C2277401DyJ(CommodityData commodityData) {
        this.a = commodityData;
    }
}
