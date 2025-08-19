package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622850OOi {
    public final C0OQ5 LIZ;
    public final UpdateType LIZIZ;
    public final C0OIG LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final long LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Long.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C622850OOi) {
            return CheckNpe.checkEqual(((C622850OOi) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PromotionInfoModel:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C622850OOi(C0OQ5 promotionBenefits, UpdateType bindType, C0OIG style, String uniqueNodeId, boolean z, long j) {
        Intrinsics.checkNotNullParameter(promotionBenefits, "promotionBenefits");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(uniqueNodeId, "uniqueNodeId");
        this.LIZ = promotionBenefits;
        this.LIZIZ = bindType;
        this.LIZJ = style;
        this.LIZLLL = uniqueNodeId;
        this.LJ = z;
        this.LJFF = j;
    }
}
