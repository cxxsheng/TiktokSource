package X;

import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.StandardEventTrack;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C621580OJl extends AbsBaseParams {
    public static final /* synthetic */ int c = 0;
    public final ECUIPromotion a;
    public final PromotionParams b;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C621580OJl) {
            return CheckNpe.checkEqual(((C621580OJl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OldPromotionParams:%s,%s", LIZ());
    }

    @Override // com.bytedance.android.ec.common.api.jump.model.AbsBaseParams
    public final Map<String, String> chainParams() {
        StandardEventTrack standardEventTrack = this.a.getStandardEventTrack();
        if (standardEventTrack != null) {
            return standardEventTrack.getChainParamsMap();
        }
        return null;
    }

    public C621580OJl(ECUIPromotion promotion, PromotionParams baseParams) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        this.a = promotion;
        this.b = baseParams;
    }
}
