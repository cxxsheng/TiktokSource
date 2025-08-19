package com.bytedance.android.ec.common.api;

import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PromotionItem implements QModel {
    public final UpdateLocalViewType bindType;
    public final ECUIPromotion promotion;

    private Object[] getObjects() {
        return new Object[]{this.promotion, this.bindType};
    }

    public final PromotionItem copy(ECUIPromotion promotion, UpdateLocalViewType bindType) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        return new PromotionItem(promotion, bindType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromotionItem) {
            return CheckNpe.checkEqual(((PromotionItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public int modelType() {
        return 88;
    }

    public String toString() {
        return CheckNpe.toStringFormat("PromotionItem:%s,%s", getObjects());
    }

    public final UpdateLocalViewType getBindType() {
        return this.bindType;
    }

    public final ECUIPromotion getPromotion() {
        return this.promotion;
    }

    public PromotionItem(ECUIPromotion promotion, UpdateLocalViewType bindType) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        this.promotion = promotion;
        this.bindType = bindType;
    }
}
