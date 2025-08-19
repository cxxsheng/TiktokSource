package com.bytedance.android.ec.common.api.abilities;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CollectRequired {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CollectRequired) {
            return CheckNpe.checkEqual(((CollectRequired) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CollectRequired:%s,%s,%s,%s", LIZ());
    }

    public final boolean getCollected() {
        return this.LIZ;
    }

    public final String getProductId() {
        return this.LIZLLL;
    }

    public final String getPromotionId() {
        return this.LIZJ;
    }

    public CollectRequired(boolean z, String sourcePage, String promotionId, String productId) {
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(productId, "productId");
        this.LIZ = z;
        this.LIZIZ = sourcePage;
        this.LIZJ = promotionId;
        this.LIZLLL = productId;
    }
}
