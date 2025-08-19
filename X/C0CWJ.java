package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4ProcessFlowDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.processflow.AnchorV4ProcessFlowMeta;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWJ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWJ extends VOIdentifier {
    public static final C320470CaY e = new C320470CaY();
    public AnchorV4ProcessFlowDisplay b;
    public AnchorV4ProcessFlowMeta c;
    public ComponentDTO d;

    public C0CWJ() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWJ)) {
            return false;
        }
        C0CWJ c0cwj = (C0CWJ) obj;
        return Intrinsics.areEqual(this.b, c0cwj.b) && Intrinsics.areEqual(this.c, c0cwj.c) && Intrinsics.areEqual(this.d, c0cwj.d);
    }

    public final int hashCode() {
        AnchorV4ProcessFlowDisplay anchorV4ProcessFlowDisplay = this.b;
        int iHashCode = (anchorV4ProcessFlowDisplay == null ? 0 : anchorV4ProcessFlowDisplay.hashCode()) * 31;
        AnchorV4ProcessFlowMeta anchorV4ProcessFlowMeta = this.c;
        int iHashCode2 = (iHashCode + (anchorV4ProcessFlowMeta == null ? 0 : anchorV4ProcessFlowMeta.hashCode())) * 31;
        ComponentDTO componentDTO = this.d;
        return iHashCode2 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4ProcessFlowVO(display=");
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

    public C0CWJ(int i) {
        this.b = null;
        this.c = null;
        this.d = null;
    }
}
