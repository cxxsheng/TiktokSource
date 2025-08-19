package com.bytedance.android.ec.common.api.abilities;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SKURequired {
    public final String LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SKURequired) {
            return CheckNpe.checkEqual(((SKURequired) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SKURequired:%s,%s", LIZ());
    }

    public final int getActionType() {
        return this.LIZIZ;
    }

    public final String getPromotionId() {
        return this.LIZ;
    }

    public SKURequired(String promotionId, int i) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        this.LIZ = promotionId;
        this.LIZIZ = i;
    }
}
