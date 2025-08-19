package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.view.CountDownView;
import com.bytedance.android.livesdk.livecommerce.promotion.card.view.ECStockProgressLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OOZ extends FrameLayout implements InterfaceC622950OOs {
    public final LivePromotionCardArgs a;
    public ECUIPromotion b;
    public final C622920OOp c;

    @Override // X.InterfaceC622950OOs
    public String getCurrentContentDescription() {
        return "";
    }

    @Override // X.InterfaceC622950OOs
    public String getType() {
        return "seckill_bar_widget";
    }

    @Override // X.InterfaceC622950OOs
    public final boolean LIZ() {
        return C617580O4b.LIZIZ(this);
    }

    @Override // X.InterfaceC622950OOs
    public InterfaceC623140OPl getParentContainer() {
        return C617580O4b.LIZ(this);
    }

    @Override // X.InterfaceC622950OOs
    public final void release() {
        IPromotionCardTickManager iPromotionCardTickManagerTickManager = this.a.getContainerHandler().tickManager();
        if (iPromotionCardTickManagerTickManager == null) {
            iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
        }
        iPromotionCardTickManagerTickManager.unRegisterTickListener(this.c);
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        release();
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.w.ECSeckillBarWidget", "com_bytedance_android_livesdk_livecommerce_promotion_card_widget_ECSeckillBarWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC622950OOs
    public final void LIZIZ(C621580OJl data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ECUIPromotion eCUIPromotion = data.a;
        this.b = eCUIPromotion;
        if (eCUIPromotion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotion");
            eCUIPromotion = null;
        }
        ECUICampaign campaign = eCUIPromotion.getCampaign();
        if (campaign != null) {
            ((ECStockProgressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.c1j)).LIZIZ(campaign.stock, campaign.leftStock, campaign.progressText, campaign.label);
            LIZJ(SystemClock.elapsedRealtime(), campaign.endTime);
        }
        IPromotionCardTickManager iPromotionCardTickManagerTickManager = this.a.getContainerHandler().tickManager();
        if (iPromotionCardTickManagerTickManager == null) {
            iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
        }
        iPromotionCardTickManagerTickManager.registerTickListener(this.c);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0OOp] */
    public C0OOZ(Context context, LivePromotionCardArgs argument) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = argument;
        addView(ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d3492, this, false));
        this.c = new TickListener() { // from class: X.0OOp
            @Override // com.bytedance.android.shopping.api.common.TickListener
            public final boolean onTick(long j) {
                ECUIPromotion eCUIPromotion = this.a.b;
                if (eCUIPromotion == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("promotion");
                    eCUIPromotion = null;
                }
                ECUICampaign campaign = eCUIPromotion.getCampaign();
                if (campaign != null && campaign.inCampaignTime()) {
                    this.a.LIZJ(j, campaign.endTime);
                    return true;
                }
                return false;
            }
        };
    }

    public final void LIZJ(long j, long j2) {
        long j3 = j2 - j;
        CountDownView countDownView = (CountDownView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dpi);
        ECUIPromotion eCUIPromotion = this.b;
        if (eCUIPromotion == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotion");
            eCUIPromotion = null;
        }
        if (eCUIPromotion.isOnSale() && j3 < 86400000) {
            Intrinsics.checkNotNull(countDownView);
            countDownView.setVisibility(0);
            countDownView.LIZ(j3);
        } else {
            Intrinsics.checkNotNull(countDownView);
            countDownView.setVisibility(4);
        }
    }
}
