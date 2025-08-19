package com.bytedance.android.ec.model.event;

import com.bytedance.android.ec.model.response.anchorv3.PromotionProductQAStruct;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class QAInfoChangeEvent {
    public final PromotionProductQAStruct LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof QAInfoChangeEvent) && Intrinsics.areEqual(this.LIZ, ((QAInfoChangeEvent) obj).LIZ);
    }

    public final int hashCode() {
        PromotionProductQAStruct promotionProductQAStruct = this.LIZ;
        if (promotionProductQAStruct == null) {
            return 0;
        }
        return promotionProductQAStruct.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QAInfoChangeEvent(qAInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PromotionProductQAStruct getQAInfo() {
        return this.LIZ;
    }

    public QAInfoChangeEvent(PromotionProductQAStruct promotionProductQAStruct) {
        this.LIZ = promotionProductQAStruct;
    }
}
