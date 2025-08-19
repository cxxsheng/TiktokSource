package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo;

import X.AbstractC1649500suv;
import X.C040M;
import X.C0XNL;
import X.C10951049y;
import X.C15OF;
import X.C1621630sBy;
import X.C1638080scV;
import X.C1650210sw4;
import X.C1892920zFX;
import X.C1901910zU2;
import X.C1902010zUC;
import X.C788630Upu;
import X.InterfaceC1649560sv1;
import X.RunnableC1649540suz;
import Y.AConsumerS124S0100000_37;
import Y.AObjectS174S0100000_37;
import Y.AUListenerS173S0300000_37;
import Y.AUListenerS221S0100000_37;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.BaseAnimatorListener;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.ComboProgressAnimationViewNew;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.EXGaugeLevel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo.GiftRareShopComboHeatHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo.GiftRareShopComboView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.backend.AnimationBackend;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class GiftRareShopComboView extends AbstractC1649500suv implements InterfaceC1649560sv1 {
    public Animator A;
    public AnimatedDrawable2 B;
    public AnimatedDrawable2 C;
    public int D;
    public long E;
    public final C788630Upu F;
    public float G;
    public boolean H;
    public final GiftRareShopComboHeatHelper I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6473J;
    public Disposable K;
    public boolean L;
    public final AObjectS174S0100000_37 M;
    public final AObjectS174S0100000_37 N;
    public View a;
    public View b;
    public View c;
    public View d;
    public View e;
    public View f;
    public View g;
    public View h;
    public ComboProgressAnimationViewNew i;
    public HSImageView j;
    public HSImageView k;
    public HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public GiftRareShopComboWaveView f6474m;
    public HSImageView n;
    public HSImageView o;
    public View p;
    public AnimatorSet q;
    public final List<C1902010zUC> r;
    public AnimatedDrawable2 s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f6475t;
    public AnimatorSet u;
    public Animator v;
    public Animator w;
    public AnimatorSet x;
    public AnimatedDrawable2 y;
    public AnimatedDrawable2 z;

    @Override // X.AbstractC1649500suv
    public final void LIZ() {
        this.H = false;
    }

    @Override // X.AbstractC1649500suv
    public final void LIZJ() {
        this.H = true;
    }

    @Override // X.AbstractC1649500suv
    public void setCountDownTime(long j) {
    }

    @Override // X.AbstractC1649500suv
    public void setGiftType(String str) {
    }

    @Override // X.InterfaceC1649560sv1
    public EXGaugeLevel getCurrentEXGaugeLevel() {
        return this.F.LIZJ;
    }

    @Override // X.AbstractC1649500suv
    public final void LJFF() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.b = this.d;
    }

    @Override // X.AbstractC1649500suv
    public final void LJI() {
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.b = this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJIIIIZZ();
        Iterator<C1902010zUC> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(false);
        }
    }

    @Override // X.AbstractC1649500suv
    public final void LIZLLL() {
        LJIIIIZZ();
        Iterator it = ((ArrayList) this.r).iterator();
        while (it.hasNext()) {
            ((C1902010zUC) it.next()).LIZIZ(true);
        }
        GiftRareShopComboWaveView giftRareShopComboWaveView = this.f6474m;
        if (giftRareShopComboWaveView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(giftRareShopComboWaveView);
        }
    }

    public final void LJIIIIZZ() {
        ArrayList<Animator> childAnimations;
        this.I.LIZLLL.removeObserver(this.M);
        this.I.LJ.removeObserver(this.N);
        Animator animator = this.f6475t;
        if (animator != null) {
            C10951049y.LIZ(animator);
        }
        AnimatorSet animatorSet = this.q;
        if (animatorSet != null) {
            C10951049y.LIZ(animatorSet);
        }
        AnimatorSet animatorSet2 = this.u;
        if (animatorSet2 != null) {
            C10951049y.LIZ(animatorSet2);
        }
        Animator animator2 = this.v;
        if (animator2 != null) {
            C10951049y.LIZ(animator2);
        }
        Animator animator3 = this.w;
        if (animator3 != null) {
            C10951049y.LIZ(animator3);
        }
        AnimatorSet animatorSet3 = this.x;
        if (animatorSet3 != null) {
            C10951049y.LIZ(animatorSet3);
        }
        Animator animator4 = this.A;
        if (animator4 != null) {
            C10951049y.LIZ(animator4);
        }
        GiftRareShopComboHeatHelper giftRareShopComboHeatHelper = this.I;
        AnimatorSet animatorSet4 = giftRareShopComboHeatHelper.LIZJ;
        if (animatorSet4 != null) {
            C10951049y.LIZ(animatorSet4);
        }
        AnimatorSet animatorSet5 = giftRareShopComboHeatHelper.LIZJ;
        if (animatorSet5 != null && (childAnimations = animatorSet5.getChildAnimations()) != null) {
            Iterator<Animator> it = childAnimations.iterator();
            while (it.hasNext()) {
                Animator next = it.next();
                if (next instanceof ValueAnimator) {
                    ValueAnimator valueAnimator = (ValueAnimator) next;
                    valueAnimator.removeAllListeners();
                    valueAnimator.removeAllUpdateListeners();
                }
            }
        }
        Animator animator5 = giftRareShopComboHeatHelper.LIZIZ;
        if (animator5 != null) {
            C10951049y.LIZ(animator5);
        }
        giftRareShopComboHeatHelper.LIZJ = null;
        giftRareShopComboHeatHelper.LIZIZ = null;
        ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.i;
        if (comboProgressAnimationViewNew != null) {
            comboProgressAnimationViewNew.LJFF();
        }
        AnimatedDrawable2 animatedDrawable2 = this.s;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        AnimatedDrawable2 animatedDrawable22 = this.y;
        if (animatedDrawable22 != null) {
            animatedDrawable22.stop();
        }
        AnimatedDrawable2 animatedDrawable23 = this.z;
        if (animatedDrawable23 != null) {
            animatedDrawable23.stop();
        }
        AnimatedDrawable2 animatedDrawable24 = this.C;
        if (animatedDrawable24 != null) {
            animatedDrawable24.stop();
        }
        AnimatedDrawable2 animatedDrawable25 = this.B;
        if (animatedDrawable25 != null) {
            animatedDrawable25.stop();
        }
    }

    @Override // X.AbstractC1649500suv
    public void setComboCount(int i) {
        this.D = i;
    }

    @Override // X.AbstractC1649500suv
    public void setIsGroupSend(boolean z) {
        ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.i;
        if (comboProgressAnimationViewNew != null) {
            comboProgressAnimationViewNew.setGroupSend(z);
        }
    }

    @Override // X.AbstractC1649500suv
    public void setIsSeriesSend(boolean z) {
        ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.i;
        if (comboProgressAnimationViewNew != null) {
            comboProgressAnimationViewNew.setSeriesSend(z);
        }
    }

    @Override // X.AbstractC1649500suv, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.new67.rareshopcombo.GiftRareShopComboView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_newcombo_rareshopcombo_GiftRareShopComboView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final AnimatorSet LJII(final View view) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_X, 0.8f, 1.0f).setDuration(1000L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.SCALE_Y, 0.8f, 1.0f).setDuration(1000L);
        TimonTransmit.android_animation_Animator_addListener(duration2, new AnimatorListenerAdapter() { // from class: X.0zTu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                view.setVisibility(0);
                AnimatedDrawable2 animatedDrawable2 = this.z;
                if (animatedDrawable2 != null) {
                    if (animatedDrawable2.isRunning()) {
                        animatedDrawable2.stop();
                    }
                    animatedDrawable2.start();
                }
                GiftRareShopComboView giftRareShopComboView = this;
                HSImageView hSImageView = giftRareShopComboView.l;
                if (hSImageView != null) {
                    hSImageView.setVisibility(giftRareShopComboView.getVisibility());
                }
                AnimatedDrawable2 animatedDrawable22 = giftRareShopComboView.C;
                if (animatedDrawable22 != null) {
                    if (animatedDrawable22.isRunning()) {
                        animatedDrawable22.stop();
                    }
                    animatedDrawable22.start();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(duration2, "apply(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f));
        animatorSet.playTogether(duration, duration2);
        return animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftRareShopComboView(Context mContext, AttributeSet attributeSet) {
        super(mContext, attributeSet, 0);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.r = new ArrayList();
        this.E = C1638080scV.LIZ();
        this.F = new C788630Upu();
        this.H = true;
        GiftRareShopComboHeatHelper giftRareShopComboHeatHelper = new GiftRareShopComboHeatHelper(this.E);
        this.I = giftRareShopComboHeatHelper;
        this.f6473J = true;
        AObjectS174S0100000_37 aObjectS174S0100000_37 = new AObjectS174S0100000_37(this, 4);
        this.M = aObjectS174S0100000_37;
        AObjectS174S0100000_37 aObjectS174S0100000_372 = new AObjectS174S0100000_37(this, 3);
        this.N = aObjectS174S0100000_372;
        FrameLayout.inflate(mContext, R.layout.__res_0x7f0d3810, this);
        this.j = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d8u);
        ComboProgressAnimationViewNew comboProgressAnimationViewNew = (ComboProgressAnimationViewNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9e);
        comboProgressAnimationViewNew.setComboButtonStyle(1);
        this.i = comboProgressAnimationViewNew;
        this.k = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.bl0);
        this.l = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.blf);
        GiftRareShopComboWaveView giftRareShopComboWaveView = (GiftRareShopComboWaveView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._49l_res_0x7f0aca48);
        if (giftRareShopComboWaveView != null) {
            C1650210sw4 c1650210sw4 = C1650210sw4.LIZ;
            c1650210sw4.getClass();
            if (!((C1901910zU2) C1650210sw4.LIZJ.getValue(c1650210sw4, C1650210sw4.LIZIZ[0])).LIZ()) {
                giftRareShopComboWaveView.a = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086856);
            }
        } else {
            giftRareShopComboWaveView = null;
        }
        this.f6474m = giftRareShopComboWaveView;
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p0d);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d8v);
        this.n = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d8x);
        this.o = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d8w);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d9p);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.p16);
        this.b = this.c;
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9g);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9h);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9i);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e9j);
        this.E = C1638080scV.LIZ();
        HSImageView hSImageView = this.j;
        if (hSImageView != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_base_gift_big_combo_arrow_effect.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zU0
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        this.LIZ.s = animatedDrawable2;
                    }
                }
            });
            hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
        HSImageView hSImageView2 = this.n;
        if (hSImageView2 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_gift_rare_shop_combo_wave_anim.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zTv
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        GiftRareShopComboView giftRareShopComboView = this.LIZ;
                        if (giftRareShopComboView.L) {
                            animatedDrawable2.start();
                        }
                        giftRareShopComboView.y = animatedDrawable2;
                    }
                }
            });
            hSImageView2.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build());
        }
        HSImageView hSImageView3 = this.o;
        if (hSImageView3 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder3 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_gift_rare_shop_combo_count_down_wave_anim.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zTs
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        GiftRareShopComboView giftRareShopComboView = this.LIZ;
                        animatedDrawable2.setAnimationBackend(new C1892920zFX(animatedDrawable2.getAnimationBackend()));
                        giftRareShopComboView.z = animatedDrawable2;
                    }
                }
            });
            hSImageView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder3.build());
        }
        HSImageView hSImageView4 = this.k;
        if (hSImageView4 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder4 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder4.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_gift_rare_shop_combo_background_wave_anim.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder4.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zTr
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        GiftRareShopComboView giftRareShopComboView = this.LIZ;
                        animatedDrawable2.setAnimationBackend(new C1892920zFX(animatedDrawable2.getAnimationBackend()));
                        giftRareShopComboView.B = animatedDrawable2;
                    }
                }
            });
            hSImageView4.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder4.build());
        }
        HSImageView hSImageView5 = this.l;
        if (hSImageView5 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder5 = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder5.setUri("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_gift_rare_shop_combo_background_count_down_anim.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder5.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0zTt
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    AnimatedDrawable2 animatedDrawable2;
                    if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                        GiftRareShopComboView giftRareShopComboView = this.LIZ;
                        animatedDrawable2.setAnimationBackend(new C1892920zFX(animatedDrawable2.getAnimationBackend()));
                        giftRareShopComboView.C = animatedDrawable2;
                    }
                }
            });
            hSImageView5.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder5.build());
        }
        giftRareShopComboHeatHelper.LIZLLL.observeForever(aObjectS174S0100000_37);
        giftRareShopComboHeatHelper.LJ.observeForever(aObjectS174S0100000_372);
    }

    @Override // X.AbstractC1649500suv
    public final void LJ(IGift iGift, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo) {
        ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.i;
        if (comboProgressAnimationViewNew != null) {
            comboProgressAnimationViewNew.setGift(iGift);
            comboProgressAnimationViewNew.setBuffInfo(iGiftBuffInfo);
            comboProgressAnimationViewNew.setDiyInfo(dIYGiftCardInfo);
        }
    }

    @Override // X.AbstractC1649500suv
    public final void LIZIZ(int i, int i2, Runnable runnable) {
        boolean zBooleanValue;
        AnimatorSet duration;
        AnimatorSet duration2;
        AnimatorSet duration3;
        AnimatorSet duration4;
        EXGaugeLevel eXGaugeLevel;
        boolean z;
        int i3 = this.D;
        if (i3 != 0) {
            C788630Upu c788630Upu = this.F;
            Boolean value = this.I.LIZLLL.getValue();
            if (value != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = false;
            }
            c788630Upu.LIZ(i3, zBooleanValue);
            AnimatorSet animatorSet = this.q;
            if (animatorSet != null) {
                C10951049y.LIZ(animatorSet);
            }
            View view = this.b;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.a;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            this.q = new AnimatorSet();
            View view3 = this.a;
            ObjectAnimator duration5 = null;
            if (view3 != null) {
                duration = C15OF.LIZJ(view3, view3.getScaleX(), 0.8f).setDuration(100L);
            } else {
                duration = null;
            }
            View view4 = this.b;
            if (view4 != null) {
                duration2 = C15OF.LIZJ(view4, view4.getScaleX(), 0.8f).setDuration(100L);
            } else {
                duration2 = null;
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(duration, duration2);
            View view5 = this.a;
            if (view5 != null) {
                duration3 = C15OF.LIZJ(view5, 0.8f, 1.0f).setDuration(400L);
                duration3.setInterpolator(new PathInterpolator(0.32f, 1.64f, 0.6f, 1.0f));
            } else {
                duration3 = null;
            }
            View view6 = this.b;
            if (view6 != null) {
                duration4 = C15OF.LIZJ(view6, 0.8f, 1.0f).setDuration(400L);
                duration4.setInterpolator(new PathInterpolator(0.32f, 1.64f, 0.6f, 1.0f));
            } else {
                duration4 = null;
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            ValueAnimator duration6 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.E);
            Intrinsics.checkNotNullExpressionValue(duration6, "setDuration(...)");
            animatorSet3.playTogether(duration3, duration4, duration6);
            AnimatorSet animatorSet4 = this.q;
            if (animatorSet4 != null) {
                animatorSet4.playSequentially(animatorSet2, animatorSet3);
            }
            AnimatorSet animatorSet5 = this.q;
            if (animatorSet5 != null) {
                final RunnableC1649540suz runnableC1649540suz = (RunnableC1649540suz) runnable;
                TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.0ZRZ
                    public DelegateAnimatorListener _d_p;
                    public Long a;
                    public Long b;
                    public boolean c;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.c = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a = Long.valueOf(System.currentTimeMillis());
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        long jLongValue;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        if (this.c) {
                            return;
                        }
                        Runnable runnable2 = runnableC1649540suz;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                        this.setVisibility(8);
                        this.b = Long.valueOf(System.currentTimeMillis());
                        this.c = false;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("show time:");
                        Long l = this.b;
                        long jLongValue2 = 0;
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Long l2 = this.a;
                        if (l2 != null) {
                            jLongValue2 = l2.longValue();
                        }
                        sb.append(jLongValue - jLongValue2);
                        sb.append("ms");
                        C21223317um.LIZLLL("GiftRareShopComboView", StringBuilderCache.release(sb));
                    }
                });
            }
            AnimatorSet animatorSet6 = this.q;
            if (animatorSet6 != null) {
                animatorSet6.start();
            }
            if (this.f6473J) {
                this.f6473J = false;
                AnimatedDrawable2 animatedDrawable2 = this.y;
                if (animatedDrawable2 != null) {
                    animatedDrawable2.start();
                } else {
                    this.L = true;
                }
                this.K = Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS921S0100000_37(this, 59), 16));
            } else {
                this.L = false;
                AnimatedDrawable2 animatedDrawable22 = this.y;
                if (animatedDrawable22 != null) {
                    AnimationBackend animationBackend = animatedDrawable22.getAnimationBackend();
                    if (animationBackend == null || animationBackend.getLoopCount() != 1) {
                        animatedDrawable22.setAnimationBackend(new C1892920zFX(animatedDrawable22.getAnimationBackend()));
                        animatedDrawable22.stop();
                    }
                    if (!animatedDrawable22.isRunning()) {
                        animatedDrawable22.start();
                    }
                }
            }
            if (this.D > 0) {
                EXGaugeLevel eXGaugeLevel2 = this.F.LIZJ;
                EXGaugeLevel eXGaugeLevel3 = EXGaugeLevel.HEATED;
                if (eXGaugeLevel2 == eXGaugeLevel3) {
                    Animator animator = this.w;
                    if (animator != null) {
                        C10951049y.LIZ(animator);
                    }
                    Animator animator2 = this.v;
                    if (animator2 == null || !animator2.isRunning()) {
                        Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08684f);
                        Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086850);
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.G, 1.0f);
                        valueAnimatorOfFloat.setDuration((long) ((1.0f - this.G) * Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS173S0300000_37(this, drawableLJIIJJI2, drawableLJIIJJI, 1));
                        this.v = valueAnimatorOfFloat;
                        valueAnimatorOfFloat.start();
                    }
                }
                if (this.H) {
                    AnimatedDrawable2 animatedDrawable23 = this.s;
                    if ((animatedDrawable23 == null || !animatedDrawable23.isRunning()) && this.F.LIZJ == EXGaugeLevel.OVERHEATED) {
                        HSImageView hSImageView = this.j;
                        if (hSImageView != null) {
                            hSImageView.setVisibility(0);
                        }
                        AnimatedDrawable2 animatedDrawable24 = this.s;
                        if (animatedDrawable24 != null) {
                            FrescoHackExtKt.setDropFramesFrameScheduler(animatedDrawable24);
                        }
                        AnimatedDrawable2 animatedDrawable25 = this.s;
                        if (animatedDrawable25 != null) {
                            animatedDrawable25.start();
                        }
                        Animator animator3 = this.f6475t;
                        if (animator3 != null) {
                            C10951049y.LIZ(animator3);
                        }
                        HSImageView hSImageView2 = this.j;
                        if (hSImageView2 != null) {
                            duration5 = ObjectAnimator.ofFloat(hSImageView2, (Property<HSImageView, Float>) View.ALPHA, 0.0f, 1.0f).setDuration(250L);
                        }
                        this.f6475t = duration5;
                        if (duration5 != null) {
                            duration5.start();
                        }
                    }
                    if (getParent() != null) {
                        int[] iArr = {0, 0};
                        View view7 = this.p;
                        if (view7 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view7, iArr);
                        }
                        PointF pointF = new PointF(iArr[0] + UtilityKotlinExtentionsKt.LJIIIZ(35.0f), iArr[1] + UtilityKotlinExtentionsKt.LJIIIZ(8.5f));
                        PointF pointF2 = new PointF(pointF.x - UtilityKotlinExtentionsKt.LJIIIZ(33.0f), pointF.y - UtilityKotlinExtentionsKt.LJIIIZ(113.0f));
                        ViewParent parent = getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C1902010zUC c1902010zUC = new C1902010zUC(pointF, pointF2, (ViewGroup) parent, context, 1);
                        ((ArrayList) this.r).add(c1902010zUC);
                        if (this.F.LIZJ == EXGaugeLevel.OVERHEATED) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c1902010zUC.LIZ(z, true);
                    }
                }
                AnimatedDrawable2 animatedDrawable26 = this.B;
                if (animatedDrawable26 != null && !animatedDrawable26.isRunning()) {
                    animatedDrawable26.start();
                }
                final GiftRareShopComboWaveView giftRareShopComboWaveView = this.f6474m;
                if (giftRareShopComboWaveView != null && ((eXGaugeLevel = this.F.LIZJ) == eXGaugeLevel3 || eXGaugeLevel == EXGaugeLevel.OVERHEATED)) {
                    C1650210sw4 c1650210sw4 = C1650210sw4.LIZ;
                    c1650210sw4.getClass();
                    if (((C1901910zU2) C1650210sw4.LIZJ.getValue(c1650210sw4, C1650210sw4.LIZIZ[0])).LIZ() && giftRareShopComboWaveView.a == null) {
                        giftRareShopComboWaveView.a = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086856);
                    }
                    final View view8 = new View(giftRareShopComboWaveView.getContext());
                    view8.setBackground(giftRareShopComboWaveView.a);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(128.0f), C1621630sBy.LIZJ(128.0f));
                    layoutParams.gravity = 17;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view8, layoutParams);
                    view8.setAlpha(1.0f);
                    view8.setScaleX(0.88f);
                    view8.setScaleY(0.88f);
                    giftRareShopComboWaveView.addView(view8);
                    ViewPropertyAnimator listener = view8.animate().alpha(0.0f).scaleX(1.3f).scaleY(1.3f).setDuration(1030L).setListener(new C040M() { // from class: X.040N
                        public DelegateAnimatorListener _d_p;

                        @Override // X.C040M, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(giftRareShopComboWaveView, view8);
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(listener, "setListener(...)");
                    listener.start();
                }
                ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.i;
                if (comboProgressAnimationViewNew != null) {
                    comboProgressAnimationViewNew.setVisibility(0);
                }
                ComboProgressAnimationViewNew comboProgressAnimationViewNew2 = this.i;
                if (comboProgressAnimationViewNew2 != null) {
                    comboProgressAnimationViewNew2.LIZLLL(this.D, i2);
                }
                ComboProgressAnimationViewNew comboProgressAnimationViewNew3 = this.i;
                if (comboProgressAnimationViewNew3 != null) {
                    comboProgressAnimationViewNew3.LJ();
                }
                final GiftRareShopComboHeatHelper giftRareShopComboHeatHelper = this.I;
                AnimatorSet animatorSet7 = giftRareShopComboHeatHelper.LIZJ;
                if (animatorSet7 != null) {
                    C10951049y.LIZ(animatorSet7);
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat2.setDuration(250L);
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS221S0100000_37(giftRareShopComboHeatHelper, 4));
                Ref.FloatRef floatRef = new Ref.FloatRef();
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat3.setDuration(giftRareShopComboHeatHelper.LIZ);
                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS173S0300000_37(floatRef, giftRareShopComboHeatHelper, valueAnimatorOfFloat3, 0));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.0zTx
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        GiftRareShopComboHeatHelper giftRareShopComboHeatHelper2 = giftRareShopComboHeatHelper;
                        Animator animator4 = giftRareShopComboHeatHelper2.LIZIZ;
                        if (animator4 != null) {
                            C10951049y.LIZ(animator4);
                        }
                        giftRareShopComboHeatHelper2.LIZLLL.setValue(Boolean.FALSE);
                    }
                });
                AnimatorSet animatorSet8 = new AnimatorSet();
                giftRareShopComboHeatHelper.LIZJ = animatorSet8;
                animatorSet8.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                AnimatorSet animatorSet9 = giftRareShopComboHeatHelper.LIZJ;
                if (animatorSet9 != null) {
                    animatorSet9.start();
                }
                EXGaugeLevel eXGaugeLevel4 = this.F.LIZJ;
                if (eXGaugeLevel4 == eXGaugeLevel3 || eXGaugeLevel4 == EXGaugeLevel.OVERHEATED) {
                    final GiftRareShopComboHeatHelper giftRareShopComboHeatHelper2 = this.I;
                    Animator animator4 = giftRareShopComboHeatHelper2.LIZIZ;
                    if (animator4 != null && animator4.isRunning()) {
                        return;
                    }
                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat4.setDuration(2500L);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new BaseAnimatorListener() { // from class: X.0zTy
                        public DelegateAnimatorListener _d_p;

                        @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            giftRareShopComboHeatHelper2.LIZLLL.setValue(Boolean.TRUE);
                        }
                    });
                    giftRareShopComboHeatHelper2.LIZIZ = valueAnimatorOfFloat4;
                    valueAnimatorOfFloat4.start();
                }
            }
        }
    }
}
