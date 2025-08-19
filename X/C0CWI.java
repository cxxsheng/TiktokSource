package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.offerrecord.AnchorV4OfferRecordsDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.offerrecord.AnchorV4OfferRecordsMeta;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWI extends VOIdentifier {
    public static final C320460CaX e = new C320460CaX();
    public AnchorV4OfferRecordsDisplay b;
    public AnchorV4OfferRecordsMeta c;
    public ComponentDTO d;

    public C0CWI() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWI)) {
            return false;
        }
        C0CWI c0cwi = (C0CWI) obj;
        return Intrinsics.areEqual(this.b, c0cwi.b) && Intrinsics.areEqual(this.c, c0cwi.c) && Intrinsics.areEqual(this.d, c0cwi.d);
    }

    public final int hashCode() {
        AnchorV4OfferRecordsDisplay anchorV4OfferRecordsDisplay = this.b;
        int iHashCode = (anchorV4OfferRecordsDisplay == null ? 0 : anchorV4OfferRecordsDisplay.hashCode()) * 31;
        AnchorV4OfferRecordsMeta anchorV4OfferRecordsMeta = this.c;
        int iHashCode2 = (iHashCode + (anchorV4OfferRecordsMeta == null ? 0 : anchorV4OfferRecordsMeta.hashCode())) * 31;
        ComponentDTO componentDTO = this.d;
        return iHashCode2 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4OfferRecordsVO(display=");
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

    public C0CWI(int i) {
        this.b = null;
        this.c = null;
        this.d = null;
    }
}
