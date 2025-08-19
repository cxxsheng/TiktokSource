package X;

import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.shopping.ligo.container.event.AddCartExtraData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GO1, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GO1 {
    public final DynamicRegion LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final AddCartExtraData LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GO1)) {
            return false;
        }
        C1GO1 c1go1 = (C1GO1) obj;
        return Intrinsics.areEqual(this.LIZ, c1go1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1go1.LIZIZ) && this.LIZJ == c1go1.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1go1.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        AddCartExtraData addCartExtraData = this.LIZLLL;
        return iHashCode + (addCartExtraData == null ? 0 : addCartExtraData.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddOnFloorCardRegionData(region=");
        sb.append(this.LIZ);
        sb.append(", cardType=");
        sb.append(this.LIZIZ);
        sb.append(", quitOthers=");
        sb.append(this.LIZJ);
        sb.append(", cartExtra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1GO1(DynamicRegion region, String cardType, boolean z, AddCartExtraData addCartExtraData) {
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        this.LIZ = region;
        this.LIZIZ = cardType;
        this.LIZJ = z;
        this.LIZLLL = addCartExtraData;
    }
}
