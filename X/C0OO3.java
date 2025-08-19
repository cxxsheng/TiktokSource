package X;

import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.widget.PromotionCardGuideView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OO3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OO3 extends QPresenter {
    public final LivePromotionCardArgsV2 a;
    public boolean b;
    public C0OO5 c;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public C0OO3(LivePromotionCardArgsV2 argument) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = argument;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C0OO5 c0oo5;
        C0OO5 c0oo52 = null;
        if ((qModel instanceof C0OO5) && (c0oo5 = (C0OO5) qModel) != null) {
            if (!this.b) {
                this.b = true;
                ((PromotionCardGuideView) getQuery().find(R.id.ors).view()).setArgument(this.a);
            }
            this.c = c0oo5;
            PromotionCardGuideView promotionCardGuideView = (PromotionCardGuideView) getQuery().find(R.id.ors).view();
            C0OO5 c0oo53 = this.c;
            if (c0oo53 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            } else {
                c0oo52 = c0oo53;
            }
            promotionCardGuideView.LJI(c0oo52.a, new ALambdaS845S0100000_14(this, 176));
            UpdateType updateType = UpdateType.UPDATE_ALL;
        }
    }
}
