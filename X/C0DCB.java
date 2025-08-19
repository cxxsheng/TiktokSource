package X;

import Y.ACListenerS8S0300000_7;
import android.content.Context;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.widget.FlowTinyProductView;
import com.bytedance.android.shopping.product.flow.view.bottom.ProductFlowCardBuyButton;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DCB, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DCB extends C0DCL {
    public static final /* synthetic */ int f = 0;
    public final FlowTinyProductView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DCB(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e28, this, true);
        this.e = (FlowTinyProductView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qm_);
    }

    @Override // X.C0DCL, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.RowPanelView", "com_bytedance_android_shopping_feed_resourcecard_view_RowPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0DCL
    public final void LIZ(C0DE8 anchorInflowFeedItem, int i) {
        PromotionProductStruct promotionInfo;
        ProductFlowCardBuyButton buyButton;
        int i2;
        C0DCO c0dcoLJIIJJI;
        Integer numLJFF;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        super.LIZ(anchorInflowFeedItem, i);
        Promotion promotion = getPromotion();
        if (promotion != null && (promotionInfo = promotion.getPromotionInfo()) != null) {
            FlowTinyProductView flowTinyProductView = this.e;
            if (flowTinyProductView != null) {
                C0DHV c0dhvLJIIIIZZ = anchorInflowFeedItem.LJIIIIZZ();
                if (c0dhvLJIIIIZZ != null && (c0dcoLJIIJJI = c0dhvLJIIIIZZ.LJIIJJI()) != null && (numLJFF = c0dcoLJIIJJI.LJFF()) != null && numLJFF.intValue() == 4) {
                    i2 = 6;
                } else {
                    i2 = 5;
                }
                flowTinyProductView.setStyle(i2);
                flowTinyProductView.LIZ(promotionInfo);
            }
            FlowTinyProductView flowTinyProductView2 = this.e;
            if (flowTinyProductView2 != null && (buyButton = flowTinyProductView2.getBuyButton()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(buyButton, new ACListenerS8S0300000_7(anchorInflowFeedItem, this, promotionInfo, 12));
            }
        }
    }
}
