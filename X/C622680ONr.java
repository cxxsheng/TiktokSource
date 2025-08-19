package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ONr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622680ONr {
    public final C622630ONm LIZ;
    public final UpdateType LIZIZ;
    public final C0OIG LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C622680ONr) {
            return CheckNpe.checkEqual(((C622680ONr) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PromotionExtendModel:%s,%s,%s,%s", LIZ());
    }

    public C622680ONr(C622630ONm promotionExtend, UpdateType bindType, C0OIG style, int i) {
        Intrinsics.checkNotNullParameter(promotionExtend, "promotionExtend");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZ = promotionExtend;
        this.LIZIZ = bindType;
        this.LIZJ = style;
        this.LIZLLL = i;
    }
}
