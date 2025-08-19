package X;

import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.widget.FlowTinyProductViewStyle67;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DCC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DCC extends C0DCL {
    public static final /* synthetic */ int f = 0;
    public final FlowTinyProductViewStyle67 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DCC(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0e29, this, true);
        this.e = (FlowTinyProductViewStyle67) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qm_);
    }

    private final void setImage(C0DCO c0dco) {
        ECDraweeView discountMinPriceBg;
        ECDraweeView lineDv;
        ECUrlModel eCUrlModelLJI;
        FlowTinyProductViewStyle67 flowTinyProductViewStyle67 = this.e;
        ECUrlModel eCUrlModelLIZLLL = null;
        if (flowTinyProductViewStyle67 != null && (lineDv = flowTinyProductViewStyle67.getLineDv()) != null) {
            if (c0dco != null) {
                eCUrlModelLJI = c0dco.LJI();
            } else {
                eCUrlModelLJI = null;
            }
            ImageHelper.LIZIZ(lineDv, eCUrlModelLJI, null, null, null, null, null);
        }
        FlowTinyProductViewStyle67 flowTinyProductViewStyle672 = this.e;
        if (flowTinyProductViewStyle672 != null && (discountMinPriceBg = flowTinyProductViewStyle672.getDiscountMinPriceBg()) != null) {
            if (c0dco != null) {
                eCUrlModelLIZLLL = c0dco.LIZLLL();
            }
            ImageHelper.LIZIZ(discountMinPriceBg, eCUrlModelLIZLLL, null, null, null, null, null);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.RowPanelViewStyle67", "com_bytedance_android_shopping_feed_resourcecard_view_RowPanelViewStyle67_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0DCL
    public final void LIZ(C0DE8 anchorInflowFeedItem, int i) {
        C0DCO c0dcoLJIIJJI;
        PromotionProductStruct promotionInfo;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        super.LIZ(anchorInflowFeedItem, i);
        C0DHV c0dhvLJIIIIZZ = anchorInflowFeedItem.LJIIIIZZ();
        if (c0dhvLJIIIIZZ != null) {
            c0dcoLJIIJJI = c0dhvLJIIIIZZ.LJIIJJI();
        } else {
            c0dcoLJIIJJI = null;
        }
        Promotion promotion = getPromotion();
        if (promotion != null && (promotionInfo = promotion.getPromotionInfo()) != null) {
            FlowTinyProductViewStyle67 flowTinyProductViewStyle67 = this.e;
            if (flowTinyProductViewStyle67 != null) {
                flowTinyProductViewStyle67.LIZ(promotionInfo);
            }
            setImage(c0dcoLJIIJJI);
            FlowTinyProductViewStyle67 flowTinyProductViewStyle672 = this.e;
            if (flowTinyProductViewStyle672 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(flowTinyProductViewStyle672, new ACListenerS20S0200000_7(anchorInflowFeedItem, this, 16));
            }
        }
    }
}
