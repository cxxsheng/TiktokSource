package X;

import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.event.history.ECEventHistoryMap;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0OLI, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OLI implements C0OLF {
    public final ECEventHistoryMap a;
    public final IPromotionJumpDispatcher b;
    public final Function0<PromotionParams> c;
    public final ILivePromotionCardContainerHandler d;

    @Override // X.C0OLF
    public final ILivePromotionCardContainerHandler LJLLLL() {
        return this.d;
    }

    @Override // X.C0OLF
    public final IPromotionJumpDispatcher LLIIII() {
        return this.b;
    }

    @Override // X.C0OLF
    public final ECEventHistoryMap LLJJIJI() {
        return this.a;
    }

    @Override // X.C0OLF
    public final C622090OLk LJJIII() {
        PromotionParams promotionParamsInvoke = this.c.invoke();
        if (promotionParamsInvoke != null) {
            return (C622090OLk) promotionParamsInvoke.getParamsModel(Reflection.getOrCreateKotlinClass(C622090OLk.class));
        }
        return null;
    }

    public C0OLI(ECEventHistoryMap ecEventHistoryMap, IPromotionJumpDispatcher jumpDispatcher, Function0<PromotionParams> getPromotionParams, ILivePromotionCardContainerHandler containerHandler) {
        Intrinsics.checkNotNullParameter(ecEventHistoryMap, "ecEventHistoryMap");
        Intrinsics.checkNotNullParameter(jumpDispatcher, "jumpDispatcher");
        Intrinsics.checkNotNullParameter(getPromotionParams, "getPromotionParams");
        Intrinsics.checkNotNullParameter(containerHandler, "containerHandler");
        this.a = ecEventHistoryMap;
        this.b = jumpDispatcher;
        this.c = getPromotionParams;
        this.d = containerHandler;
    }
}
