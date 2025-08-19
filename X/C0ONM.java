package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemGuideModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ONM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0ONM extends QPresenter {
    public final LivePromotionCardArgs a;
    public boolean b;
    public PromotionCardItem c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public C0ONM(LivePromotionCardArgs argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = argument;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        PromotionCardItem promotionCardItem;
        PromotionCardItem promotionCardItem2 = null;
        if ((qModel instanceof PromotionCardItem) && (promotionCardItem = (PromotionCardItem) qModel) != null) {
            if (!this.b) {
                this.b = true;
                ((ListItemGuideModule) getQuery().find(R.id.ors).view()).setArgument(this.a);
            }
            this.c = promotionCardItem;
            ListItemGuideModule listItemGuideModule = (ListItemGuideModule) getQuery().find(R.id.ors).view();
            PromotionCardItem promotionCardItem3 = this.c;
            if (promotionCardItem3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            } else {
                promotionCardItem2 = promotionCardItem3;
            }
            listItemGuideModule.LJI(promotionCardItem2.a, new ALambdaS845S0100000_14(this, 161));
            UpdateType updateType = UpdateType.UPDATE_ALL;
        }
    }
}
