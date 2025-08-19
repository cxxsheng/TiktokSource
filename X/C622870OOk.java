package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622870OOk {
    public final C622930OOq LIZ;
    public final UpdateType LIZIZ;
    public final C0OIG LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C622870OOk) {
            return CheckNpe.checkEqual(((C622870OOk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PromotionTitleModel:%s,%s,%s,%s", LIZ());
    }

    public C622870OOk(C622930OOq promotionTitle, UpdateType bindType, C0OIG style, String uniqueNodeId) {
        Intrinsics.checkNotNullParameter(promotionTitle, "promotionTitle");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(uniqueNodeId, "uniqueNodeId");
        this.LIZ = promotionTitle;
        this.LIZIZ = bindType;
        this.LIZJ = style;
        this.LIZLLL = uniqueNodeId;
    }
}
