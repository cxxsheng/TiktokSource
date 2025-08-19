package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622940OOr {
    public final C623060OPd LIZ;
    public final UpdateType LIZIZ;
    public final C0OIG LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C622940OOr) {
            return CheckNpe.checkEqual(((C622940OOr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PromotionPriceModel:%s,%s,%s", LIZ());
    }

    public C622940OOr(C623060OPd promotionPrice, UpdateType bindType, C0OIG style) {
        Intrinsics.checkNotNullParameter(promotionPrice, "promotionPrice");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = promotionPrice;
        this.LIZIZ = bindType;
        this.LIZJ = style;
    }
}
