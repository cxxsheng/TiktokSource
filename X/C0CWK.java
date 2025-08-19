package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.deletedproducttip.AnchorV4DeletedProductTipDisplay;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWK, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWK extends VOIdentifier {
    public static final C320520Cad d = new C320520Cad();
    public AnchorV4DeletedProductTipDisplay b;
    public ComponentDTO c;

    public C0CWK() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWK)) {
            return false;
        }
        C0CWK c0cwk = (C0CWK) obj;
        return Intrinsics.areEqual(this.b, c0cwk.b) && Intrinsics.areEqual(this.c, c0cwk.c);
    }

    public final int hashCode() {
        AnchorV4DeletedProductTipDisplay anchorV4DeletedProductTipDisplay = this.b;
        int iHashCode = (anchorV4DeletedProductTipDisplay == null ? 0 : anchorV4DeletedProductTipDisplay.hashCode()) * 31;
        ComponentDTO componentDTO = this.c;
        return iHashCode + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4DeletedProductTipVO(display=");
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

    public C0CWK(int i) {
        this.b = null;
        this.c = null;
    }
}
