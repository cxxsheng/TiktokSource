package X;

import com.bytedance.android.ec.common.api.jump.DefaultPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionSimpleSku;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OS0, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OS0 {
    public static final C0OS1 LIZ = new C0OS1();

    public static IPromotionJumpDispatcher LIZ(InterfaceC623690ORo disposableScope, IDispatcherListener iDispatcherListener, IPromotionSimpleSku promotionSimpleSku) {
        PromotionJumpDispatcher promotionJumpDispatcherLIZ;
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(promotionSimpleSku, "promotionSimpleSku");
        C0OS3 c0os3 = LIZ.LIZ;
        if (c0os3 == null || (promotionJumpDispatcherLIZ = c0os3.LIZ(disposableScope, iDispatcherListener, promotionSimpleSku)) == null) {
            return DefaultPromotionJumpDispatcher.INSTANCE;
        }
        return promotionJumpDispatcherLIZ;
    }
}
