package com.bytedance.android.ec.common.api.abilities;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PDPRequired {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PDPRequired) {
            return CheckNpe.checkEqual(((PDPRequired) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PDPRequired:%s,%s", LIZ());
    }

    public final String getEnterFrom() {
        return this.LIZIZ;
    }

    public final String getPromotionId() {
        return this.LIZ;
    }

    public PDPRequired(String promotionId, String enterFrom) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = promotionId;
        this.LIZIZ = enterFrom;
    }
}
