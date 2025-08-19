package X;

import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OO5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OO5 implements QModel {
    public final PromotionParams a;
    public final UpdateType b;
    public final C0OIG c;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0OO5) {
            return CheckNpe.checkEqual(((C0OO5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 89;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NewPromotionCardItem:%s,%s,%s", LIZ());
    }

    public C0OO5(PromotionParams promotionParams, UpdateType bindType, C0OIG style) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(style, "style");
        this.a = promotionParams;
        this.b = bindType;
        this.c = style;
    }
}
