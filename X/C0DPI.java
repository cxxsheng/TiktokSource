package X;

import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.shopping.threed.repository.dto.BasicComponent;
import com.bytedance.android.shopping.threed.repository.dto.BuyButtonComponent;
import com.bytedance.android.shopping.threed.repository.dto.NameComponent;
import com.bytedance.android.shopping.threed.repository.dto.TrackComponent;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DPI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DPI {
    public final List<BuyButtonComponent> LIZ;
    public final NameComponent LIZIZ;
    public final BasicComponent LIZJ;
    public final TrackComponent LIZLLL;
    public final List<PromotionDiscountLabel> LJ;
    public final Map<String, String> LJFF;

    public C0DPI() {
        this(null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DPI)) {
            return false;
        }
        C0DPI c0dpi = (C0DPI) obj;
        return Intrinsics.areEqual(this.LIZ, c0dpi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dpi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dpi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0dpi.LIZLLL) && Intrinsics.areEqual(this.LJ, c0dpi.LJ) && Intrinsics.areEqual(this.LJFF, c0dpi.LJFF);
    }

    public final int hashCode() {
        List<BuyButtonComponent> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        NameComponent nameComponent = this.LIZIZ;
        int iHashCode2 = (iHashCode + (nameComponent == null ? 0 : nameComponent.hashCode())) * 31;
        BasicComponent basicComponent = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (basicComponent == null ? 0 : basicComponent.hashCode())) * 31;
        TrackComponent trackComponent = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (trackComponent == null ? 0 : trackComponent.hashCode())) * 31;
        List<PromotionDiscountLabel> list2 = this.LJ;
        return ((iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonCombinedComponent(buyButtonComponent=");
        sb.append(this.LIZ);
        sb.append(", nameComponent=");
        sb.append(this.LIZIZ);
        sb.append(", basicComponent=");
        sb.append(this.LIZJ);
        sb.append(", trackComponent=");
        sb.append(this.LIZLLL);
        sb.append(", discountComponent=");
        sb.append(this.LJ);
        sb.append(", productParams=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DPI(List list, Map productParams, int i) {
        list = (i & 1) != 0 ? null : list;
        productParams = (i & 32) != 0 ? MapsKt__MapsKt.emptyMap() : productParams;
        Intrinsics.checkNotNullParameter(productParams, "productParams");
        this.LIZ = list;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = productParams;
    }
}
