package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OIF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OIF extends RecyclerView.ViewHolder implements ILivePromotionCard {
    public final ILivePromotionCard a;

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void LLLIL(PromotionParams promotionParams, UpdateType updateType) {
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        Intrinsics.checkNotNullParameter(updateType, "updateType");
        this.a.LLLIL(promotionParams, updateType);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final PromotionParams getPromotion() {
        return this.a.getPromotion();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final Map<PromotionCardModuleName, IPromotionUIConfig.Style> getUIConfig() {
        return this.a.getUIConfig();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final View getView(PromotionCardModuleName module) {
        Intrinsics.checkNotNullParameter(module, "module");
        return this.a.getView(module);
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void release() {
        this.a.release();
    }

    @Override // com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCard
    public final void updateUIConfig(Map<PromotionCardModuleName, IPromotionUIConfig.Style> config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a.updateUIConfig(config);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OIF(ILivePromotionCard promotionCard) {
        super(ILivePromotionCard.DefaultImpls.getView$default(promotionCard, null, 1, null));
        Intrinsics.checkNotNullParameter(promotionCard, "promotionCard");
        this.a = promotionCard;
    }
}
