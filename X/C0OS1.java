package X;

import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.livesdk.livecommerce.iron.helper.PromotionJumpDispatcher;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionSimpleSku;
import dagger.internal.Preconditions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OS1, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OS1 {
    public C0OS3 LIZ;

    public C0OS1() {
        C2400341Ir7.LIZ().LIZ.getClass();
        C0OS3 c0os3 = new C0OS3() { // from class: X.0OS2
            @Override // X.C0OS3
            public final PromotionJumpDispatcher LIZ(InterfaceC623690ORo disposableScope, IDispatcherListener iDispatcherListener, IPromotionSimpleSku promotionSimpleSku) {
                Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
                Intrinsics.checkNotNullParameter(promotionSimpleSku, "promotionSimpleSku");
                return new PromotionJumpDispatcher(disposableScope, iDispatcherListener, promotionSimpleSku);
            }
        };
        Preconditions.checkNotNullFromProvides(c0os3);
        this.LIZ = c0os3;
    }
}
