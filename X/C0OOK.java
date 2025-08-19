package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOK, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OOK {
    public final C0OOL LIZ;
    public final UpdateType LIZIZ;
    public final C0OIG LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0OOK) {
            return CheckNpe.checkEqual(((C0OOK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PromotionButtonModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C0OOK(C0OOL promotionButton, UpdateType bindType, C0OIG style, String promotionId, String productId, int i) {
        Intrinsics.checkNotNullParameter(promotionButton, "promotionButton");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.LIZ = promotionButton;
        this.LIZIZ = bindType;
        this.LIZJ = style;
        this.LIZLLL = promotionId;
        this.LJ = productId;
        this.LJFF = i;
    }
}
