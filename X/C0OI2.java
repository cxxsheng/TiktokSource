package X;

import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.common.api.IFinishPlaybackPageListener;
import com.bytedance.android.ec.common.api.jump.IPromotionJumpDispatcher;
import com.bytedance.android.ec.common.api.jump.model.PromotionParams;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.widget.price.PriceView;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0OI2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OI2 extends RelativeLayout implements InterfaceC621130OHs {
    public final SimpleDraweeView a;
    public final PriceView b;
    public final ImageView c;
    public final TextView d;
    public final ImageView e;
    public final View f;
    public final View g;
    public final View h;
    public final TextView i;
    public final C5648021z j;
    public IFinishPlaybackPageListener k;
    public ObjectAnimator l;

    /* renamed from: m, reason: collision with root package name */
    public ObjectAnimator f1915m;
    public ObjectAnimator n;
    public ObjectAnimator o;
    public ObjectAnimator p;
    public ObjectAnimator q;
    public int r;
    public int s;

    public final void LIZJ() {
        TextView textView = this.d;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f060a30));
        this.e.setImageResource(R.drawable.__res_0x7f0819bb);
    }

    @Override // X.InterfaceC621130OHs
    public void setFinishPlaybackPageListener(IFinishPlaybackPageListener iFinishPlaybackPageListener) {
        this.k = iFinishPlaybackPageListener;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.car.w.ExplainProductCardWithBuyButtonView", "com_bytedance_android_livesdk_livecommerce_playback_card_widget_ExplainProductCardWithBuyButtonView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OI2(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new C5648021z();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0db7, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gxq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gxe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gwt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gxu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gwu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gxd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.egr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gxv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gxw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0OHx
            {
                super(null, null, 3);
            }

            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.g.g.setVisibility(8);
                C0OG0 c0og0 = C0OG0.LIZ;
                HashMap map = new HashMap();
                map.put("ecom_entrance_form", "replay_popup_card");
                map.put("card_status", "2");
                c0og0.getClass();
                C0OG0.LIZJ("livesdk_replay_popup_card_close", null, null, map);
            }
        });
    }

    @Override // X.InterfaceC621130OHs
    public final void LIZ(boolean z, final C621160OHv cardViewState, final Function0<Unit> function0) {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(cardViewState, "cardViewState");
        AnimatorSet animatorSet = new AnimatorSet();
        if (z) {
            ViewGroup.LayoutParams layoutParams3 = this.g.getLayoutParams();
            boolean z2 = layoutParams3 instanceof RelativeLayout.LayoutParams;
            if (z2) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
                if (layoutParams4 != null) {
                    layoutParams4.width = this.s;
                }
                if (z2 && (layoutParams2 = (RelativeLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams2.height = this.r;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.g, layoutParams3);
            ViewGroup.LayoutParams layoutParams5 = this.a.getLayoutParams();
            boolean z3 = layoutParams5 instanceof RelativeLayout.LayoutParams;
            if (z3) {
                RelativeLayout.LayoutParams layoutParams6 = (RelativeLayout.LayoutParams) layoutParams5;
                if (layoutParams6 != null) {
                    layoutParams6.width = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07052f);
                }
                if (z3 && (layoutParams = (RelativeLayout.LayoutParams) layoutParams5) != null) {
                    layoutParams.height = getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07052f);
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams5);
            animatorSet.playTogether(this.o, this.p, this.q);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.07nQ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }
            });
            animatorSet.setDuration(200L);
            animatorSet.start();
            this.g.setVisibility(0);
            return;
        }
        if (cardViewState.LIZ > 0 && cardViewState.LIZIZ > 0 && cardViewState.LIZJ > 0) {
            animatorSet.playTogether(this.l, this.f1915m, this.n);
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0OHz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    final C0OI2 c0oi2 = this.a;
                    C621160OHv c621160OHv = cardViewState;
                    int i = c621160OHv.LIZ;
                    int i2 = c621160OHv.LIZIZ;
                    int i3 = c621160OHv.LIZJ;
                    final Function0<Unit> function02 = function0;
                    c0oi2.getClass();
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(c0oi2.getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f07052f), i3);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS199S0100000_14(c0oi2, 6));
                    valueAnimatorOfInt.setTarget(c0oi2.a);
                    ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(c0oi2.s, i);
                    valueAnimatorOfInt2.addUpdateListener(new AUListenerS199S0100000_14(c0oi2, 7));
                    valueAnimatorOfInt2.setTarget(c0oi2.g);
                    ValueAnimator valueAnimatorOfInt3 = ValueAnimator.ofInt(c0oi2.r, i2);
                    valueAnimatorOfInt3.addUpdateListener(new AUListenerS199S0100000_14(c0oi2, 8));
                    valueAnimatorOfInt3.setTarget(c0oi2.g);
                    animatorSet2.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2, valueAnimatorOfInt3);
                    animatorSet2.setDuration(300L);
                    animatorSet2.start();
                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0OI0
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation2) {
                            Intrinsics.checkNotNullParameter(animation2, "animation");
                            c0oi2.g.setVisibility(8);
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }
                    });
                }
            });
            animatorSet.setDuration(200L);
        }
        animatorSet.start();
    }

    /* JADX WARN: Type inference failed for: r0v46, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v79, types: [T, java.lang.String] */
    public final void LIZIZ(ECUIPromotion eCUIPromotion, final boolean z, final Context context, final IPromotionJumpDispatcher iPromotionJumpDispatcher, final PromotionParams promotionParams) {
        String price;
        String maxPrice;
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDraweeView simpleDraweeView = this.a;
        String str = eCUIPromotion.imageUrl;
        C1886380z4z.LJII.getClass();
        ImageHelper.LJ(simpleDraweeView, str, C612440NtP.LIZIZ("explain_playback"), null, null, 120);
        C5648021z c5648021z = this.j;
        PriceView productPriceView = this.b;
        c5648021z.getClass();
        Intrinsics.checkNotNullParameter(productPriceView, "productPriceView");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!TextUtils.isEmpty(eCUIPromotion.priceHeader)) {
            ECUICampaign eCUICampaign = eCUIPromotion.campaign;
            if (eCUICampaign != null && jElapsedRealtime < eCUICampaign.endTime) {
                price = eCUICampaign.price;
            } else {
                price = eCUIPromotion.price;
            }
            Intrinsics.checkNotNullExpressionValue(price, "price");
            ECUICampaign eCUICampaign2 = eCUIPromotion.campaign;
            if (eCUICampaign2 != null && jElapsedRealtime < eCUICampaign2.endTime) {
                maxPrice = eCUICampaign2.maxPrice;
            } else {
                maxPrice = eCUIPromotion.maxPrice;
            }
            Intrinsics.checkNotNullExpressionValue(maxPrice, "maxPrice");
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (C5648021z.LIZ(price, maxPrice)) {
                objectRef.element = productPriceView.getContext().getResources().getString(R.string.__res_0x7f1127c0);
            }
            productPriceView.updatePrice(new ALambdaS487S0200000_14(objectRef, (Ref.ObjectRef<String>) eCUIPromotion, (ECUIPromotion) 24));
        } else {
            ECUICampaign eCUICampaign3 = eCUIPromotion.campaign;
            if (eCUICampaign3 != null && jElapsedRealtime <= eCUICampaign3.endTime && eCUICampaign3.isGroup().booleanValue()) {
                Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                String price2 = eCUIPromotion.campaign.price;
                Intrinsics.checkNotNullExpressionValue(price2, "price");
                String maxPrice2 = eCUIPromotion.campaign.maxPrice;
                Intrinsics.checkNotNullExpressionValue(maxPrice2, "maxPrice");
                if (C5648021z.LIZ(price2, maxPrice2)) {
                    objectRef2.element = productPriceView.getContext().getResources().getString(R.string.__res_0x7f1127c0);
                }
                productPriceView.updatePrice(new ALambdaS237S0300000_14(eCUIPromotion, (ECUIPromotion) objectRef2, (Ref.ObjectRef<String>) productPriceView, (PriceView) 14));
            } else {
                ECUICampaign eCUICampaign4 = eCUIPromotion.campaign;
                if (eCUICampaign4 != null && eCUICampaign4.isPreSale().booleanValue() && eCUIPromotion.campaign.inCampaignTime()) {
                    productPriceView.updatePrice(new ALambdaS487S0200000_14(eCUIPromotion, productPriceView, 25));
                } else {
                    ECUICampaign eCUICampaign5 = eCUIPromotion.campaign;
                    if (eCUICampaign5 != null && eCUICampaign5.startTime <= jElapsedRealtime && jElapsedRealtime <= eCUICampaign5.endTime) {
                        if (eCUIPromotion.isSecKill().booleanValue()) {
                            productPriceView.updatePrice(new ALambdaS891S0100000_7(productPriceView, 55));
                        }
                        productPriceView.updatePrice(new ALambdaS898S0100000_14(eCUIPromotion, 85));
                    } else {
                        productPriceView.updatePrice(new ALambdaS898S0100000_14(eCUIPromotion, 86));
                    }
                    ECUICampaign eCUICampaign6 = eCUIPromotion.campaign;
                    if (eCUICampaign6 != null && eCUICampaign6.startTime <= jElapsedRealtime && jElapsedRealtime <= eCUICampaign6.endTime) {
                        String price3 = eCUICampaign6.price;
                        Intrinsics.checkNotNullExpressionValue(price3, "price");
                        String maxPrice3 = eCUIPromotion.campaign.maxPrice;
                        Intrinsics.checkNotNullExpressionValue(maxPrice3, "maxPrice");
                        if (C5648021z.LIZ(price3, maxPrice3)) {
                            productPriceView.updatePrice(new ALambdaS891S0100000_7(productPriceView, 56));
                        } else {
                            productPriceView.updatePrice(AFLambdaS368S0000000_14.get$arr$(64));
                        }
                    } else if (eCUIPromotion.isInsuranceProduct()) {
                        String price4 = eCUIPromotion.price;
                        Intrinsics.checkNotNullExpressionValue(price4, "price");
                        String maxPrice4 = eCUIPromotion.maxPrice;
                        Intrinsics.checkNotNullExpressionValue(maxPrice4, "maxPrice");
                        if (C5648021z.LIZ(price4, maxPrice4)) {
                            productPriceView.updatePrice(new ALambdaS891S0100000_7(productPriceView, 57));
                        }
                    } else {
                        productPriceView.updatePrice(AFLambdaS368S0000000_14.get$arr$(63));
                    }
                }
            }
        }
        int status = eCUIPromotion.getStatus();
        if (status != 2) {
            if (status != 3 && status != 4) {
                if (status == 5) {
                    LIZJ();
                    this.d.setText(R.string.__res_0x7f1127c3);
                    this.h.setVisibility(0);
                    this.i.setText(R.string.__res_0x7f1127bf);
                }
            } else {
                LIZJ();
                this.d.setText(R.string.__res_0x7f1127a8);
                this.h.setVisibility(0);
                this.i.setText(R.string.__res_0x7f1127ba);
            }
        } else {
            LIZJ();
            this.d.setText(R.string.__res_0x7f1127ae);
            this.h.setVisibility(0);
            this.i.setText(R.string.__res_0x7f1127bd);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0OI4
            @Override // X.AbstractViewOnClickListenerC324150CgU
            public final void LIZ(View v) {
                PromotionParams promotionParams2;
                IPromotionJumpDispatcher iPromotionJumpDispatcher2;
                PromotionParams promotionParams3;
                Intrinsics.checkNotNullParameter(v, "v");
                if (!z && (iPromotionJumpDispatcher2 = iPromotionJumpDispatcher) != null && (promotionParams3 = promotionParams) != null) {
                    iPromotionJumpDispatcher2.LJ(context, promotionParams3, "card", false, BtmUtilsKt.LIZLLL(PageFinder.via(v), "a1.b3390.c11834.d45925"), null, 0);
                }
                C0OG0.LJ("click_blank", "2", null, null, null, null);
                IPromotionJumpDispatcher iPromotionJumpDispatcher3 = iPromotionJumpDispatcher;
                if (iPromotionJumpDispatcher3 != null && (promotionParams2 = promotionParams) != null) {
                    iPromotionJumpDispatcher3.LIZJ(promotionParams2, "card", true, "a1.b3390.c11834.d45925", null, v, false);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, null, 3);
            }
        });
        this.l = ObjectAnimator.ofFloat(this.f, "alpha", 1.0f, 0.0f);
        this.f1915m = ObjectAnimator.ofFloat(this.b, "alpha", 1.0f, 0.0f);
        this.n = ObjectAnimator.ofFloat(this.c, "alpha", 1.0f, 0.0f);
        this.o = ObjectAnimator.ofFloat(this.f, "alpha", 0.0f, 1.0f);
        this.p = ObjectAnimator.ofFloat(this.b, "alpha", 0.0f, 1.0f);
        this.q = ObjectAnimator.ofFloat(this.c, "alpha", 0.0f, 1.0f);
        TimonTransmit.android_view_View_post(this.g, new Runnable() { // from class: X.0OI1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0OI2 c0oi2 = this.a;
                c0oi2.s = c0oi2.g.getWidth();
                C0OI2 c0oi22 = this.a;
                c0oi22.r = c0oi22.g.getHeight();
            }
        });
    }
}
