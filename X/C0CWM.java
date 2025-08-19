package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.car.AnchorV4CarAddressDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.car.AnchorV4CarAddressMeta;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWM, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWM extends VOIdentifier {
    public static final C320440CaV e = new C320440CaV();
    public AnchorV4CarAddressDisplay b;
    public AnchorV4CarAddressMeta c;
    public ComponentDTO d;

    public C0CWM() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWM)) {
            return false;
        }
        C0CWM c0cwm = (C0CWM) obj;
        return Intrinsics.areEqual(this.b, c0cwm.b) && Intrinsics.areEqual(this.c, c0cwm.c) && Intrinsics.areEqual(this.d, c0cwm.d);
    }

    public final int hashCode() {
        AnchorV4CarAddressDisplay anchorV4CarAddressDisplay = this.b;
        int iHashCode = (anchorV4CarAddressDisplay == null ? 0 : anchorV4CarAddressDisplay.hashCode()) * 31;
        AnchorV4CarAddressMeta anchorV4CarAddressMeta = this.c;
        int iHashCode2 = (iHashCode + (anchorV4CarAddressMeta == null ? 0 : anchorV4CarAddressMeta.hashCode())) * 31;
        ComponentDTO componentDTO = this.d;
        return iHashCode2 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4CarAddressVO(display=");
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

    public C0CWM(int i) {
        this.b = null;
        this.c = null;
        this.d = null;
    }
}
