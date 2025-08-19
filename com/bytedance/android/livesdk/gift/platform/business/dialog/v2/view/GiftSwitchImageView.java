package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view;

import X.C0XNL;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1621630sBy;
import X.C1639310seU;
import X.C1641050shI;
import X.C1641980sin;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1649330sue;
import X.C20936016pX;
import X.C21198317qk;
import X.InterfaceC1162204Zt;
import X.InterfaceC20867216eR;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS119S0100000_32;
import Y.AUListenerS190S0100000_2;
import Y.AUListenerS216S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class GiftSwitchImageView extends ConstraintLayout {
    public Map<Integer, View> a;
    public long b;
    public String c;
    public String d;
    public AnimatorSet e;
    public AnimatorSet f;
    public final AnimatorSet g;
    public Disposable h;
    public Disposable i;
    public float j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f6463m;
    public int n;

    public final int getCurrentSwitchType() {
        return this.n;
    }

    public final int getDuration() {
        return this.f6463m;
    }

    public final boolean I1() {
        if ((this.n & 2) == 2 && !C1641980sin.LJII()) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        AnimatorSet animatorSet = this.e;
        if (animatorSet != null) {
            E1(animatorSet);
        }
        AnimatorSet animatorSet2 = this.f;
        if (animatorSet2 != null) {
            E1(animatorSet2);
        }
        AnimatorSet animatorSet3 = this.g;
        if (animatorSet3 != null) {
            E1(animatorSet3);
        }
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.i;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        super.onDetachedFromWindow();
    }

    private final int getState() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl12;
        GiftContext giftContextLIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl12;
        int i = this.n;
        if (i != 1) {
            if (i != 2) {
                GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ2 != null && (interfaceC1162204ZtHl12 = giftContextLIZIZ2.hl1()) != null && !interfaceC1162204ZtHl12.getValue().booleanValue() && (giftContextLIZIZ = C1644670sn8.LIZIZ()) != null && (interfaceC1162204ZtGl12 = giftContextLIZIZ.gl1()) != null && !interfaceC1162204ZtGl12.getValue().booleanValue()) {
                    return 1;
                }
                return 0;
            }
            GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ3 != null && (interfaceC1162204ZtHl1 = giftContextLIZIZ3.hl1()) != null && !interfaceC1162204ZtHl1.getValue().booleanValue()) {
                return 1;
            }
            return 0;
        }
        GiftContext giftContextLIZIZ4 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ4 != null && (interfaceC1162204ZtGl1 = giftContextLIZIZ4.gl1()) != null && !interfaceC1162204ZtGl1.getValue().booleanValue()) {
            return 1;
        }
        return 0;
    }

    public final void P1() {
        if (this.k || this.n == 0) {
            return;
        }
        this.k = true;
        this.j = getX();
        if (C1639310seU.LIZ(this.n)) {
            this.l = false;
            L1();
        } else {
            this.l = true;
            L1();
            int i = this.n;
            if (i != 1) {
                if (i == 2) {
                    C1649330sue.LJIJ.setValue(null, C1649330sue.LIZ[17], Boolean.TRUE);
                }
            } else {
                C1649330sue.LJIIZILJ.setValue(null, C1649330sue.LIZ[16], Boolean.TRUE);
            }
        }
        if (this.f6463m != 0) {
            Disposable disposable = this.h;
            if (disposable != null) {
                disposable.dispose();
            }
            this.h = Observable.timer(this.f6463m - 550, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS886S0100000_2(this, 126), 188), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(122), 188));
        }
    }

    public final void L1() {
        String str;
        long j = this.b;
        if (j != 0) {
            int i = this.n;
            C1148580fsz c1148580fsz = new C1148580fsz();
            C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
            c1148680ft9.LIZ("gift_id", String.valueOf(j));
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "";
                    } else {
                        str = "dual_mode";
                    }
                } else {
                    str = "vibration";
                }
            } else {
                str = "sound";
            }
            c1148680ft9.LIZ("mode_type", str);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.LIVE_SHARE_LOG);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_gift_mode_button_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "scaleX", 0.5f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        objectAnimatorOfFloat.setDuration(150L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "scaleY", 0.5f, 1.0f);
        objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        objectAnimatorOfFloat2.setDuration(150L);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS190S0100000_2(this, 9));
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, valueAnimatorOfFloat);
        this.e = animatorSet;
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.GiftSwitchImageView$showSwitch$2
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GiftSwitchImageView giftSwitchImageView = this.a;
                if (giftSwitchImageView.l) {
                    giftSwitchImageView.i = Observable.timer(PageSessionHandleDelay.DEFAULT, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this.a, 295), 188), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(BuildConfig.VERSION_CODE), 188));
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                GiftSwitchImageView giftSwitchImageView = this.a;
                if (giftSwitchImageView.l) {
                    giftSwitchImageView.D1(R.id.zo9).setVisibility(0);
                    this.a.D1(R.id.zo9).setAlpha(1.0f);
                    ((ImageView) this.a.D1(R.id.zn1)).setVisibility(8);
                    this.a.getLayoutParams().width = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc2);
                } else {
                    giftSwitchImageView.D1(R.id.zo9).setVisibility(8);
                    ((ImageView) this.a.D1(R.id.zn1)).setVisibility(0);
                    this.a.getLayoutParams().width = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1);
                }
                this.a.setAlpha(1.0f);
                this.a.requestLayout();
            }
        });
        AnimatorSet animatorSet2 = this.e;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    public final void setCurrentSwitchType(int i) {
        this.n = i;
    }

    public final void setDuration(int i) {
        this.f6463m = i;
    }

    public final void setPlaying(boolean z) {
        this.k = z;
    }

    public static void E1(AnimatorSet animatorSet) {
        animatorSet.cancel();
        ArrayList<Animator> childAnimations = animatorSet.getChildAnimations();
        if (childAnimations != null) {
            Iterator<Animator> it = childAnimations.iterator();
            while (it.hasNext()) {
                Animator next = it.next();
                if (next instanceof ValueAnimator) {
                    ((ValueAnimator) next).removeAllUpdateListeners();
                }
                next.removeAllListeners();
            }
        }
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v2.v.GiftSwitchImageView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v2_view_GiftSwitchImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void H1(HSImageView hSImageView) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl13;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl13;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl14;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl14;
        if (hSImageView == null) {
            return;
        }
        if (getState() == 0) {
            long j = this.b;
            if (j != 0) {
                C1645650soi.LJJII(this.n, j, "close");
            }
            ImageLoader.LJ(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1), hSImageView, this.d);
            int i = this.n;
            if (i == 3) {
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1162204ZtGl14 = giftContextLIZIZ.gl1()) != null) {
                    interfaceC1162204ZtGl14.setValue(Boolean.FALSE);
                }
                GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ2 != null && (interfaceC1162204ZtHl14 = giftContextLIZIZ2.hl1()) != null) {
                    interfaceC1162204ZtHl14.setValue(Boolean.FALSE);
                }
                C21198317qk.LIZ(R.string.__res_0x7f11991f, 0);
                return;
            }
            if ((i & 1) == 1) {
                GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ3 != null && (interfaceC1162204ZtGl13 = giftContextLIZIZ3.gl1()) != null) {
                    interfaceC1162204ZtGl13.setValue(Boolean.FALSE);
                }
                C21198317qk.LIZ(R.string.__res_0x7f11991d, 0);
            }
            if (I1()) {
                GiftContext giftContextLIZIZ4 = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ4 != null && (interfaceC1162204ZtHl13 = giftContextLIZIZ4.hl1()) != null) {
                    interfaceC1162204ZtHl13.setValue(Boolean.FALSE);
                }
                C21198317qk.LIZ(R.string.__res_0x7f11997e, 0);
                return;
            }
            return;
        }
        long j2 = this.b;
        if (j2 != 0) {
            C1645650soi.LJJII(this.n, j2, "open");
        }
        ImageLoader.LJ(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1), hSImageView, this.c);
        int i2 = this.n;
        if (i2 == 3) {
            GiftContext giftContextLIZIZ5 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ5 != null && (interfaceC1162204ZtGl12 = giftContextLIZIZ5.gl1()) != null) {
                interfaceC1162204ZtGl12.setValue(Boolean.TRUE);
            }
            GiftContext giftContextLIZIZ6 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ6 != null && (interfaceC1162204ZtHl12 = giftContextLIZIZ6.hl1()) != null) {
                interfaceC1162204ZtHl12.setValue(Boolean.TRUE);
            }
            C21198317qk.LIZ(R.string.__res_0x7f119920, 0);
            return;
        }
        if ((i2 & 1) == 1) {
            GiftContext giftContextLIZIZ7 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ7 != null && (interfaceC1162204ZtGl1 = giftContextLIZIZ7.gl1()) != null) {
                interfaceC1162204ZtGl1.setValue(Boolean.TRUE);
            }
            C21198317qk.LIZ(R.string.__res_0x7f11991e, 0);
        }
        if (I1()) {
            GiftContext giftContextLIZIZ8 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ8 != null && (interfaceC1162204ZtHl1 = giftContextLIZIZ8.hl1()) != null) {
                interfaceC1162204ZtHl1.setValue(Boolean.TRUE);
            }
            C21198317qk.LIZ(R.string.__res_0x7f11997f, 0);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftSwitchImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftSwitchImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3821, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(D1(R.id.zn1), new ACListenerS40S0100000_2(this, 704));
        this.c = "";
        this.d = "";
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(D1(R.id.zo9), "translationX", 0, C1641050shI.LIZIZ(10));
        objectAnimatorOfInt.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        objectAnimatorOfInt.setDuration(100L);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(getWidth(), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1));
        valueAnimatorOfInt.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f));
        valueAnimatorOfInt.addUpdateListener(new AUListenerS216S0100000_32(this, 5));
        valueAnimatorOfInt.setDuration(100L);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(100L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS216S0100000_32(this, 6));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setStartDelay(100L);
        valueAnimatorOfFloat2.setDuration(100L);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS216S0100000_32(this, 7));
        animatorSet.playTogether(objectAnimatorOfInt, valueAnimatorOfInt, valueAnimatorOfFloat, valueAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0seT
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.D1(R.id.zo9).setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ((ImageView) this.a.D1(R.id.zn1)).setVisibility(0);
                this.a.D1(R.id.zn1).setAlpha(0.0f);
            }
        });
        this.g = animatorSet;
        this.l = true;
        this.n = 1;
    }

    public final void Q1(int i, long j, String str, String str2) {
        boolean z;
        if (str == null) {
            str = "";
        }
        this.c = str;
        if (str2 == null) {
            str2 = "";
        }
        this.d = str2;
        this.n = i;
        this.b = j;
        if ((i & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((TextView) D1(R.id.zo9)).setText(getContext().getString(R.string.__res_0x7f11991c));
        } else if (I1()) {
            ((TextView) D1(R.id.zo9)).setText(getContext().getString(R.string.__res_0x7f11997d));
        }
        if ((this.n & 1) != 1 && !I1()) {
            this.n = 0;
        }
        if (C1639310seU.LIZ(i)) {
            this.l = false;
            D1(R.id.zo9).setVisibility(8);
        } else {
            this.l = true;
            D1(R.id.zo9).setVisibility(0);
        }
        if (getState() == 1) {
            ImageLoader.LJ(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1), (HSImageView) D1(R.id.zn1), this.d);
        } else {
            ImageLoader.LJ(C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070bc1), (HSImageView) D1(R.id.zn1), this.c);
        }
    }
}
