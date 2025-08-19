package X;

import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.kolevaluation.AnchorV4KolEvaluationMeta;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWL, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CWL extends VOIdentifier {
    public static final C320500Cab e = new C320500Cab();
    public final AnchorV4KolEvaluationDisplay b;
    public final AnchorV4KolEvaluationMeta c;
    public final ComponentDTO d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CWL)) {
            return false;
        }
        C0CWL c0cwl = (C0CWL) obj;
        return Intrinsics.areEqual(this.b, c0cwl.b) && Intrinsics.areEqual(this.c, c0cwl.c) && Intrinsics.areEqual(this.d, c0cwl.d);
    }

    public final int hashCode() {
        AnchorV4KolEvaluationDisplay anchorV4KolEvaluationDisplay = this.b;
        int iHashCode = (anchorV4KolEvaluationDisplay == null ? 0 : anchorV4KolEvaluationDisplay.hashCode()) * 31;
        AnchorV4KolEvaluationMeta anchorV4KolEvaluationMeta = this.c;
        int iHashCode2 = (iHashCode + (anchorV4KolEvaluationMeta == null ? 0 : anchorV4KolEvaluationMeta.hashCode())) * 31;
        ComponentDTO componentDTO = this.d;
        return iHashCode2 + (componentDTO != null ? componentDTO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnchorV4KolEvaluationVO(display=");
        sb.append(this.b);
        sb.append(", meta=");
        sb.append(this.c);
        sb.append(", component=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CWL() {
        this(null, null, null);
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

    public C0CWL(AnchorV4KolEvaluationDisplay anchorV4KolEvaluationDisplay, AnchorV4KolEvaluationMeta anchorV4KolEvaluationMeta, ComponentDTO componentDTO) {
        this.b = anchorV4KolEvaluationDisplay;
        this.c = anchorV4KolEvaluationMeta;
        this.d = componentDTO;
    }
}
