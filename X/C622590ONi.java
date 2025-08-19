package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.shopping.api.common.TickListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ONi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622590ONi implements IPromotionCardTickManager {
    public static final C622590ONi LIZ = new C622590ONi();

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager
    public final void registerTickListener(TickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0OR7.LIZ.LIZIZ(listener);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager
    public final void unRegisterTickListener(TickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0OR7.LIZ.LIZJ(listener);
    }
}
