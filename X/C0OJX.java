package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OJX, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OJX {
    public static PromotionCardModuleName LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        for (PromotionCardModuleName promotionCardModuleName : PromotionCardModuleName.values()) {
            if (Intrinsics.areEqual(promotionCardModuleName.getModuleName(), name)) {
                return promotionCardModuleName;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No enum constant ");
        sb.append(name);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
