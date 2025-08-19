package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.logistics.AnchorV4LogisticsAndCouponDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.logistics.AnchorV4LogisticsAndCouponMeta;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWO extends VOIdentifier {
    public static final C320480CaZ e = new C320480CaZ();
    public AnchorV4LogisticsAndCouponDisplay b;
    public AnchorV4LogisticsAndCouponMeta c;
    public ComponentDTO d;

    public C0CWO() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWO)) {
            return false;
        }
        C0CWO c0cwo = (C0CWO) obj;
        return Intrinsics.areEqual(this.b, c0cwo.b) && Intrinsics.areEqual(this.c, c0cwo.c) && Intrinsics.areEqual(this.d, c0cwo.d);
    }

    public final int hashCode() {
        AnchorV4LogisticsAndCouponDisplay anchorV4LogisticsAndCouponDisplay = this.b;
        int iHashCode = (anchorV4LogisticsAndCouponDisplay == null ? 0 : anchorV4LogisticsAndCouponDisplay.hashCode()) * 31;
        AnchorV4LogisticsAndCouponMeta anchorV4LogisticsAndCouponMeta = this.c;
        int iHashCode2 = (iHashCode + (anchorV4LogisticsAndCouponMeta == null ? 0 : anchorV4LogisticsAndCouponMeta.hashCode())) * 31;
        ComponentDTO componentDTO = this.d;
        return iHashCode2 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4LogisticsAndCouponVO(display=");
        sb.append(this.b);
        sb.append(", meta=");
        sb.append(this.c);
        sb.append(", component=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier
    public final String identifier() {
        String componentId;
        ComponentDTO componentDTO = this.d;
        if (componentDTO == null || (componentId = componentDTO.getComponentId()) == null) {
            return "";
        }
        return componentId;
    }

    public C0CWO(int i) {
        this.b = null;
        this.c = null;
        this.d = null;
    }
}
