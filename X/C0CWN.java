package X;

import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailStruct;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWN, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWN extends VOIdentifier {
    public static final /* synthetic */ int d = 0;
    public final PromotionProductDetailStruct b = null;
    public final ComponentDTO c = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWN)) {
            return false;
        }
        C0CWN c0cwn = (C0CWN) obj;
        return Intrinsics.areEqual(this.b, c0cwn.b) && Intrinsics.areEqual(this.c, c0cwn.c);
    }

    public final int hashCode() {
        PromotionProductDetailStruct promotionProductDetailStruct = this.b;
        int iHashCode = (promotionProductDetailStruct == null ? 0 : promotionProductDetailStruct.hashCode()) * 31;
        ComponentDTO componentDTO = this.c;
        return iHashCode + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4CombineVO(display=");
        sb.append(this.b);
        sb.append(", component=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier
    public final String identifier() {
        String componentId;
        ComponentDTO componentDTO = this.c;
        if (componentDTO == null || (componentId = componentDTO.getComponentId()) == null) {
            return "";
        }
        return componentId;
    }
}
