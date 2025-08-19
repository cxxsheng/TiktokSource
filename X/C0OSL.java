package X;

import android.content.Context;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.common.api.jump.IDispatcherListener;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.promotionlist.viewmodel.LivePromotionListViewModel;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.android.shopping.model.buynow.BuyNowPrefetchType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OSL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OSL implements IDispatcherListener {
    public final /* synthetic */ LivePromotionListViewModel LIZ;

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LIZLLL() {
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LJFF() {
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LJIIJ() {
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void beforeOpenLandscapeLotteryPanel() {
        C2330211G3c.LIZLLL(this.LIZ, new C2345311GkY(false));
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void afterOpenPromotionDetail() {
        if (EComABUtils.getHuaweiFoldableDevice() == 1) {
            C2330211G3c.LIZLLL(this.LIZ, new C2345311GkY(false));
        }
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void checkSkuError(ECUIPromotion eCUIPromotion) {
        IDispatcherListener.DefaultImpls.checkSkuError(this, eCUIPromotion);
    }

    public C0OSL(LivePromotionListViewModel livePromotionListViewModel) {
        this.LIZ = livePromotionListViewModel;
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final boolean LJ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return false;
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LIZ(PromotionParams promotionParams, String str) {
        IDispatcherListener.DefaultImpls.LIZ(str, promotionParams);
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LIZJ(Context context, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LJIIIIZZ(Context context, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final boolean LJIIIZ(String clickArea, BtmModel btmModel) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        return false;
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final Map<String, String> appendClickProductEventParams(String str, Map<String, String> map) {
        return IDispatcherListener.DefaultImpls.appendClickProductEventParams(this, str, map);
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LIZIZ(PromotionParams promotionParams, String clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(promotionParams, "promotionParams");
        C624620OVd c624620OVd = this.LIZ.f6847O;
        C0OP6 c0op6 = promotionParams.a;
        BuyNowPrefetchType buyNowPrefetchType = BuyNowPrefetchType.CLICK;
        c624620OVd.getClass();
        C624620OVd.LJIIIIZZ(c0op6, buyNowPrefetchType);
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final boolean LJII(Context context, BtmModel btmModel, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.bytedance.android.ec.common.api.jump.IDispatcherListener
    public final void LJI(String clickArea, C0OP6 promotion, BtmItemBuilder btmItemBuilder) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(promotion, "promotion");
    }
}
