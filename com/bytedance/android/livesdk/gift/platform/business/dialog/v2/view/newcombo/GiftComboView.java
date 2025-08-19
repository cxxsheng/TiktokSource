package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo;

import X.AbstractC1649500suv;
import X.C040M;
import X.C0QF5;
import X.C0XNL;
import X.C10951049y;
import X.C15OF;
import X.C1621630sBy;
import X.C1638080scV;
import X.C1646450sq0;
import X.C1646770sqW;
import X.C1650210sw4;
import X.C1901910zU2;
import X.C1902010zUC;
import X.C788630Upu;
import X.InterfaceC1649560sv1;
import Y.AObjectS174S0100000_37;
import Y.AUListenerS173S0300000_37;
import Y.AUListenerS221S0100000_37;
import Y.AUListenerS229S0200000_37;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.fresco.FrescoHackExtKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.GiftComboProgressBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class GiftComboView extends AbstractC1649500suv implements InterfaceC1649560sv1 {
    public final C788630Upu A;
    public boolean B;
    public final AObjectS174S0100000_37 C;
    public final AObjectS174S0100000_37 D;
    public final boolean a;
    public View b;
    public View c;
    public View d;
    public View e;
    public View f;
    public View g;
    public View h;
    public View i;
    public View j;
    public HSImageView k;
    public AnimatorSet l;

    /* renamed from: m, reason: collision with root package name */
    public ComboProgressAnimationViewNew f6471m;
    public ComboWaveView n;
    public GiftComboProgressBar o;
    public HSImageView p;
    public final List<C1902010zUC> q;
    public Animator r;
    public Animator s;

    /* renamed from: t, reason: collision with root package name */
    public AnimatedDrawable2 f6472t;
    public AnimatorSet u;
    public AnimatorSet v;
    public Animator w;
    public int x;
    public float y;
    public long z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftComboView(Context mContext, AttributeSet attributeSet) {
        this(mContext, attributeSet, 12);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
    }

    @Override // X.AbstractC1649500suv
    public final void LIZ() {
        this.B = false;
    }

    @Override // X.AbstractC1649500suv
    public final void LIZJ() {
        this.B = true;
    }

    @Override // X.AbstractC1649500suv
    public void setCountDownTime(long j) {
    }

    @Override // X.AbstractC1649500suv
    public void setGiftType(String str) {
    }

    @Override // X.InterfaceC1649560sv1
    public EXGaugeLevel getCurrentEXGaugeLevel() {
        return this.A.LIZJ;
    }

    private final long getCountDownTime() {
        if (this.a) {
            return C1638080scV.LIZ();
        }
        KProperty<Object>[] kPropertyArr = C1638080scV.LIZ;
        return C0QF5.LIZIZ().getSmallGiftComboDuration() * 1000;
    }

    @Override // X.AbstractC1649500suv
    public final void LJFF() {
        View view = this.d;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.c = this.e;
    }

    @Override // X.AbstractC1649500suv
    public final void LJI() {
        View view = this.d;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        this.c = this.d;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        NextLiveData<Boolean> showCountDown;
        NextLiveData<Boolean> nextLiveData;
        super.onDetachedFromWindow();
        GiftComboProgressBar giftComboProgressBar = this.o;
        if (giftComboProgressBar != null && (nextLiveData = giftComboProgressBar.w) != null) {
            nextLiveData.removeObserver(this.C);
        }
        GiftComboProgressBar giftComboProgressBar2 = this.o;
        if (giftComboProgressBar2 != null && (showCountDown = giftComboProgressBar2.getShowCountDown()) != null) {
            showCountDown.removeObserver(this.D);
        }
    }

    @Override // X.AbstractC1649500suv
    public final void LIZLLL() {
        ArrayList<Animator> childAnimations;
        AnimatorSet animatorSet = this.l;
        if (animatorSet != null) {
            C10951049y.LIZ(animatorSet);
        }
        Animator animator = this.r;
        if (animator != null) {
            C10951049y.LIZ(animator);
        }
        Animator animator2 = this.s;
        if (animator2 != null) {
            C10951049y.LIZ(animator2);
        }
        AnimatorSet animatorSet2 = this.u;
        if (animatorSet2 != null) {
            C10951049y.LIZ(animatorSet2);
        }
        AnimatorSet animatorSet3 = this.v;
        if (animatorSet3 != null) {
            C10951049y.LIZ(animatorSet3);
        }
        Animator animator3 = this.w;
        if (animator3 != null) {
            C10951049y.LIZ(animator3);
        }
        ComboWaveView comboWaveView = this.n;
        if (comboWaveView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(comboWaveView);
        }
        GiftComboProgressBar giftComboProgressBar = this.o;
        if (giftComboProgressBar != null) {
            AnimatorSet animatorSet4 = giftComboProgressBar.h;
            if (animatorSet4 != null) {
                C10951049y.LIZ(animatorSet4);
            }
            AnimatorSet animatorSet5 = giftComboProgressBar.h;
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
            Animator animator4 = giftComboProgressBar.q;
            if (animator4 != null) {
                C10951049y.LIZ(animator4);
            }
            Animator animator5 = giftComboProgressBar.s;
            if (animator5 != null) {
                C10951049y.LIZ(animator5);
            }
            giftComboProgressBar.h = null;
            giftComboProgressBar.q = null;
            giftComboProgressBar.s = null;
            giftComboProgressBar.g = 0.0f;
            giftComboProgressBar.r = 0.0f;
            giftComboProgressBar.v = 0.0f;
        }
        ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.f6471m;
        if (comboProgressAnimationViewNew != null) {
            comboProgressAnimationViewNew.LJFF();
        }
        AnimatedDrawable2 animatedDrawable2 = this.f6472t;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        Iterator<C1902010zUC> it2 = this.q.iterator();
        while (it2.hasNext()) {
            it2.next().LIZIZ(true);
        }
        HSImageView hSImageView = this.p;
        if (hSImageView != null) {
            hSImageView.setVisibility(4);
        }
        HSImageView hSImageView2 = this.k;
        if (hSImageView2 != null) {
            hSImageView2.setVisibility(4);
        }
        HSImageView hSImageView3 = this.k;
        if (hSImageView3 != null) {
            hSImageView3.setAlpha(0.0f);
        }
        this.x = 0;
        this.y = 0.0f;
        View view = this.c;
        if (view != null) {
            view.setScaleX(1.0f);
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setScaleY(1.0f);
        }
        View view3 = this.c;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        View view4 = this.c;
        if (view4 != null) {
            view4.setTranslationY(0.0f);
        }
    }

    public final void LJIIIIZZ() {
        float fLIZJ;
        if (getParent() == null) {
            return;
        }
        int[] iArr = {0, 0};
        View view = this.j;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        boolean z = true;
        if (this.a) {
            PointF pointF = new PointF(iArr[0] + UtilityKotlinExtentionsKt.LJIIIZ(25.5f), iArr[1] + UtilityKotlinExtentionsKt.LJIIIZ(8.5f));
            PointF pointF2 = new PointF(pointF.x - UtilityKotlinExtentionsKt.LJIIIZ(33.0f), pointF.y - UtilityKotlinExtentionsKt.LJIIIZ(113.0f));
            ViewParent parent = getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1902010zUC c1902010zUC = new C1902010zUC(pointF, pointF2, (ViewGroup) parent, context);
            ((ArrayList) this.q).add(c1902010zUC);
            if (this.A.LIZJ != EXGaugeLevel.OVERHEATED) {
                z = false;
            }
            c1902010zUC.LIZ(z, this.a);
            return;
        }
        if (C1646770sqW.LIZJ()) {
            fLIZJ = C1646450sq0.LJIILL().LIZJ();
        } else {
            fLIZJ = 1.0f;
        }
        PointF pointF3 = new PointF((iArr[0] / fLIZJ) + UtilityKotlinExtentionsKt.LJIIIZ(25.5f), (iArr[1] / fLIZJ) + UtilityKotlinExtentionsKt.LJIIIZ(6.5f));
        PointF pointF4 = new PointF(pointF3.x, pointF3.y - UtilityKotlinExtentionsKt.LJIIIZ(85.0f));
        ViewParent parent2 = getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C1902010zUC c1902010zUC2 = new C1902010zUC(pointF3, pointF4, (ViewGroup) parent2, context2);
        ((ArrayList) this.q).add(c1902010zUC2);
        if (this.A.LIZJ != EXGaugeLevel.OVERHEATED) {
            z = false;
        }
        c1902010zUC2.LIZ(z, this.a);
    }

    @Override // X.AbstractC1649500suv
    public void setComboCount(int i) {
        this.x = i;
    }

    @Override // X.AbstractC1649500suv
    public void setIsGroupSend(boolean z) {
        ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.f6471m;
        if (comboProgressAnimationViewNew != null) {
            comboProgressAnimationViewNew.setGroupSend(z);
        }
    }

    @Override // X.AbstractC1649500suv
    public void setIsSeriesSend(boolean z) {
        ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.f6471m;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.new67.GiftComboView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_newcombo_GiftComboView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final AnimatorSet LJII(final View view) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "scaleX", 0.8f, 1.0f).setDuration(1000L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "scaleY", 0.8f, 1.0f).setDuration(1000L);
        TimonTransmit.android_animation_Animator_addListener(duration2, new AnimatorListenerAdapter() { // from class: X.03ar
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
            }
        });
        Intrinsics.checkNotNullExpressionValue(duration2, "apply(...)");
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new PathInterpolator(0.32f, 0.94f, 0.6f, 1.0f));
        animatorSet.playTogether(duration, duration2);
        return animatorSet;
    }

    @Override // X.AbstractC1649500suv
    public final void LJ(IGift iGift, IGiftBuffInfo iGiftBuffInfo, DIYGiftCardInfo dIYGiftCardInfo) {
        ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.f6471m;
        if (comboProgressAnimationViewNew != null) {
            comboProgressAnimationViewNew.setGift(iGift);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public GiftComboView(android.content.Context r9, android.util.AttributeSet r10, int r11) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.GiftComboView.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    @Override // X.AbstractC1649500suv
    public final void LIZIZ(int i, int i2, final Runnable runnable) {
        boolean zAreEqual;
        AnimatorSet duration;
        AnimatorSet duration2;
        AnimatorSet duration3;
        AnimatorSet duration4;
        GiftComboProgressBar giftComboProgressBar;
        boolean z;
        Drawable drawable;
        NextLiveData<Boolean> nextLiveData;
        int i3 = this.x;
        if (i3 == 0) {
            return;
        }
        C788630Upu c788630Upu = this.A;
        GiftComboProgressBar giftComboProgressBar2 = this.o;
        if (giftComboProgressBar2 != null && (nextLiveData = giftComboProgressBar2.w) != null) {
            zAreEqual = Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        c788630Upu.LIZ(i3, zAreEqual);
        AnimatorSet animatorSet = this.l;
        if (animatorSet != null) {
            C10951049y.LIZ(animatorSet);
        }
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.b;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.l = new AnimatorSet();
        View view3 = this.b;
        ObjectAnimator duration5 = null;
        if (view3 != null) {
            duration = C15OF.LIZJ(view3, view3.getScaleX(), 0.8f).setDuration(100L);
        } else {
            duration = null;
        }
        View view4 = this.c;
        if (view4 != null) {
            duration2 = C15OF.LIZJ(view4, view4.getScaleX(), 0.8f).setDuration(100L);
        } else {
            duration2 = null;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(duration, duration2);
        View view5 = this.b;
        if (view5 != null) {
            duration3 = C15OF.LIZJ(view5, 0.8f, 1.0f).setDuration(400L);
            duration3.setInterpolator(new PathInterpolator(0.32f, 1.64f, 0.6f, 1.0f));
        } else {
            duration3 = null;
        }
        View view6 = this.c;
        if (view6 != null) {
            duration4 = C15OF.LIZJ(view6, 0.8f, 1.0f).setDuration(400L);
            duration4.setInterpolator(new PathInterpolator(0.32f, 1.64f, 0.6f, 1.0f));
        } else {
            duration4 = null;
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator duration6 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(this.z);
        Intrinsics.checkNotNullExpressionValue(duration6, "setDuration(...)");
        animatorSet3.playTogether(duration3, duration4, duration6);
        AnimatorSet animatorSet4 = this.l;
        if (animatorSet4 != null) {
            animatorSet4.playSequentially(animatorSet2, animatorSet3);
        }
        AnimatorSet animatorSet5 = this.l;
        if (animatorSet5 != null) {
            TimonTransmit.android_animation_Animator_addListener(animatorSet5, new Animator.AnimatorListener() { // from class: X.0ZRY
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
                    Runnable runnable2 = runnable;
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
                    C21223317um.LIZLLL("GiftComboViewOpt", StringBuilderCache.release(sb));
                }
            });
        }
        AnimatorSet animatorSet6 = this.l;
        if (animatorSet6 != null) {
            animatorSet6.start();
        }
        if (this.x > 0) {
            EXGaugeLevel eXGaugeLevel = this.A.LIZJ;
            EXGaugeLevel eXGaugeLevel2 = EXGaugeLevel.HEATED;
            if (eXGaugeLevel == eXGaugeLevel2) {
                Animator animator = this.s;
                if (animator != null) {
                    C10951049y.LIZ(animator);
                }
                Animator animator2 = this.r;
                if (animator2 == null || !animator2.isRunning()) {
                    Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08601e);
                    Drawable drawableLJIIJJI2 = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08682d);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.y, 1.0f);
                    valueAnimatorOfFloat.setDuration((long) ((1.0f - this.y) * Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS173S0300000_37(this, drawableLJIIJJI2, drawableLJIIJJI, 2));
                    this.r = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.start();
                }
            }
            if (this.B) {
                AnimatedDrawable2 animatedDrawable2 = this.f6472t;
                if ((animatedDrawable2 == null || !animatedDrawable2.isRunning()) && this.A.LIZJ == EXGaugeLevel.OVERHEATED) {
                    HSImageView hSImageView = this.p;
                    if (hSImageView != null) {
                        hSImageView.setVisibility(0);
                    }
                    AnimatedDrawable2 animatedDrawable22 = this.f6472t;
                    if (animatedDrawable22 != null) {
                        FrescoHackExtKt.setDropFramesFrameScheduler(animatedDrawable22);
                    }
                    AnimatedDrawable2 animatedDrawable23 = this.f6472t;
                    if (animatedDrawable23 != null) {
                        animatedDrawable23.start();
                    }
                    Animator animator3 = this.w;
                    if (animator3 != null) {
                        C10951049y.LIZ(animator3);
                    }
                    HSImageView hSImageView2 = this.p;
                    if (hSImageView2 != null) {
                        duration5 = ObjectAnimator.ofFloat(hSImageView2, "alpha", 0.0f, 1.0f).setDuration(250L);
                    }
                    this.w = duration5;
                    if (duration5 != null) {
                        duration5.start();
                    }
                }
                if (this.a) {
                    LJIIIIZZ();
                } else {
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0zUA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LJIIIIZZ();
                        }
                    });
                }
            }
            final ComboWaveView comboWaveView = this.n;
            if (comboWaveView != null) {
                EXGaugeLevel eXGaugeLevel3 = this.A.LIZJ;
                if (eXGaugeLevel3 != eXGaugeLevel2 && eXGaugeLevel3 != EXGaugeLevel.OVERHEATED) {
                    z = false;
                } else {
                    z = true;
                }
                C1650210sw4 c1650210sw4 = C1650210sw4.LIZ;
                c1650210sw4.getClass();
                if (((C1901910zU2) C1650210sw4.LIZJ.getValue(c1650210sw4, C1650210sw4.LIZIZ[0])).LIZ() && (comboWaveView.a == null || comboWaveView.b == null)) {
                    comboWaveView.LIZ();
                }
                if (z) {
                    drawable = comboWaveView.a;
                } else {
                    drawable = comboWaveView.b;
                }
                final View view7 = new View(comboWaveView.getContext());
                view7.setBackground(drawable);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(128.0f), C1621630sBy.LIZJ(128.0f));
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams);
                view7.setAlpha(1.0f);
                view7.setScaleX(0.88f);
                view7.setScaleY(0.88f);
                comboWaveView.addView(view7);
                ViewPropertyAnimator listener = view7.animate().alpha(0.0f).scaleX(1.3f).scaleY(1.3f).setDuration(1030L).setListener(new C040M() { // from class: X.04G5
                    public DelegateAnimatorListener _d_p;

                    @Override // X.C040M, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(comboWaveView, view7);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listener, "setListener(...)");
                listener.start();
            }
            final GiftComboProgressBar giftComboProgressBar3 = this.o;
            if (giftComboProgressBar3 != null) {
                float f = giftComboProgressBar3.g;
                AnimatorSet animatorSet7 = giftComboProgressBar3.h;
                if (animatorSet7 != null) {
                    C10951049y.LIZ(animatorSet7);
                }
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f, 0.0f);
                valueAnimatorOfFloat2.setDuration(250L);
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS221S0100000_37(giftComboProgressBar3, 3));
                ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat3.setDuration(giftComboProgressBar3.i);
                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS229S0200000_37(giftComboProgressBar3, valueAnimatorOfFloat3, 1));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.0zU6
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        final GiftComboProgressBar giftComboProgressBar4 = giftComboProgressBar3;
                        Animator animator4 = giftComboProgressBar4.q;
                        if (animator4 != null) {
                            C10951049y.LIZ(animator4);
                        }
                        Animator animator5 = giftComboProgressBar4.s;
                        if (animator5 != null && animator5.isRunning()) {
                            return;
                        }
                        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(giftComboProgressBar4.r, 0.0f);
                        valueAnimatorOfFloat4.setDuration(1300L);
                        valueAnimatorOfFloat4.setStartDelay(0L);
                        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS221S0100000_37(giftComboProgressBar4, 1));
                        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.0zU7
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                                super.onAnimationEnd(animation2);
                                giftComboProgressBar4.v = 0.0f;
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation2) {
                                Intrinsics.checkNotNullParameter(animation2, "animation");
                                super.onAnimationStart(animation2);
                                giftComboProgressBar4.w.setValue(Boolean.FALSE);
                            }
                        });
                        giftComboProgressBar4.s = valueAnimatorOfFloat4;
                        valueAnimatorOfFloat4.start();
                    }
                });
                AnimatorSet animatorSet8 = new AnimatorSet();
                giftComboProgressBar3.h = animatorSet8;
                animatorSet8.playSequentially(valueAnimatorOfFloat2, valueAnimatorOfFloat3);
                AnimatorSet animatorSet9 = giftComboProgressBar3.h;
                if (animatorSet9 != null) {
                    animatorSet9.start();
                }
            }
            EXGaugeLevel eXGaugeLevel4 = this.A.LIZJ;
            if ((eXGaugeLevel4 == eXGaugeLevel2 || eXGaugeLevel4 == EXGaugeLevel.OVERHEATED) && (giftComboProgressBar = this.o) != null) {
                Animator animator4 = giftComboProgressBar.s;
                if (animator4 != null) {
                    C10951049y.LIZ(animator4);
                }
                Animator animator5 = giftComboProgressBar.q;
                if (animator5 == null || !animator5.isRunning()) {
                    giftComboProgressBar.r = 0.0f;
                    ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(giftComboProgressBar.v, 1.0f);
                    valueAnimatorOfFloat4.setDuration(2500L);
                    valueAnimatorOfFloat4.addUpdateListener(new AUListenerS221S0100000_37(giftComboProgressBar, 2));
                    giftComboProgressBar.q = valueAnimatorOfFloat4;
                    valueAnimatorOfFloat4.start();
                }
            }
            ComboProgressAnimationViewNew comboProgressAnimationViewNew = this.f6471m;
            if (comboProgressAnimationViewNew != null) {
                comboProgressAnimationViewNew.setVisibility(0);
            }
            if (this.a) {
                ComboProgressAnimationViewNew comboProgressAnimationViewNew2 = this.f6471m;
                if (comboProgressAnimationViewNew2 != null) {
                    comboProgressAnimationViewNew2.LIZLLL(this.x, i2);
                }
            } else {
                ComboProgressAnimationViewNew comboProgressAnimationViewNew3 = this.f6471m;
                if (comboProgressAnimationViewNew3 != null) {
                    comboProgressAnimationViewNew3.LIZLLL(this.x, 0);
                }
            }
            ComboProgressAnimationViewNew comboProgressAnimationViewNew4 = this.f6471m;
            if (comboProgressAnimationViewNew4 != null) {
                comboProgressAnimationViewNew4.LJ();
            }
        }
    }
}
