package com.bytedance.android.livesdk.gift.platform.business.tray2;

import X.AbstractC1638210sci;
import X.C0XNL;
import X.C1486800ogV;
import X.C15979067i;
import X.C1609250rs0;
import X.C1621630sBy;
import X.C1635880sYx;
import X.C1635890sYy;
import X.C1638080scV;
import X.C1638530sdE;
import X.C1638690sdU;
import X.C1638730sdY;
import X.C1638770sdc;
import X.C1638780sdd;
import X.C1638910sdq;
import X.C1639090se8;
import X.C1639130seC;
import X.C1644670sn8;
import X.C1646420spx;
import X.C658270Pl8;
import X.C959740ayP;
import X.InterfaceC1162204Zt;
import X.InterfaceC15980067j;
import X.InterfaceC1636030sZC;
import X.InterfaceC1637790sc2;
import X.InterfaceC1637940scH;
import X.InterfaceC1638510sdC;
import X.InterfaceC1638790sde;
import X.InterfaceC1639040se3;
import X.InterfaceC1642330sjM;
import X.InterfaceC674670QRq;
import Y.AConsumerS119S0100000_32;
import Y.AUListenerS192S0100000_4;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.tray2.MatchRoomGiftTrayAnimationView;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.revenue.room.RevPadOrientation;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MatchRoomGiftTrayAnimationView extends AbstractC1638210sci implements InterfaceC1638510sdC {
    public final String d;
    public final InterfaceC1637790sc2 e;
    public InterfaceC674670QRq f;
    public final CompositeDisposable g;
    public ViewGroup.MarginLayoutParams h;
    public ValueAnimator i;
    public IBaseUser j;
    public InterfaceC1638790sde k;
    public final C1638730sdY l;

    /* renamed from: m, reason: collision with root package name */
    public final C1638770sdc f6536m;

    @Override // X.AbstractC1638210sci
    public InterfaceC1638790sde getOnGiftTrayIdleStateListener() {
        return this.k;
    }

    @Override // X.AbstractC1638210sci
    public final boolean LJ() {
        return this.l.LIZIZ;
    }

    public final int getGiftToHotMsgTrayMargin() {
        return C1621630sBy.LIZJ(16.0f);
    }

    private final InterfaceC1636030sZC getInteractivityService() {
        return (InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class);
    }

    @Override // X.AbstractC1638210sci
    public final void LIZIZ() {
        C1639130seC.LIZ(getContext());
        this.l.getClass();
    }

    @Override // X.AbstractC1638210sci
    public final void LJI() {
        C1638730sdY c1638730sdY = this.l;
        if (!c1638730sdY.LIZIZ) {
            c1638730sdY.LJ.LJI();
        }
    }

    @Override // X.AbstractC1638210sci
    public final void LJII() {
        C1638730sdY c1638730sdY = this.l;
        if (!c1638730sdY.LIZIZ) {
            c1638730sdY.LJ.LJIIJJI();
        }
    }

    @Override // X.AbstractC1638210sci
    public final void LJIIIIZZ() {
        C1638730sdY c1638730sdY = this.l;
        c1638730sdY.LJIIIZ = this.f6536m;
        c1638730sdY.LJIIJ = this.f;
    }

    @Override // X.AbstractC1638210sci
    public final void LIZJ() {
        C1638690sdU.LIZ().LIZJ();
        this.l.LJII();
        LJIIL(0L, true);
    }

    public final void LJIILL() {
        if (this.h == null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            this.h = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = this.h;
        if (marginLayoutParams != null) {
            int gatherHeight = getGatherHeight();
            if (gatherHeight <= 0) {
                gatherHeight = getOriginalTopMargin();
            }
            if (marginLayoutParams.topMargin != gatherHeight) {
                marginLayoutParams.topMargin = gatherHeight;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
            }
        }
    }

    private final int getGatherHeight() {
        int iIntValue;
        C959740ayP value;
        InterfaceC1162204Zt<C959740ayP> interfaceC1162204ZtQL;
        C959740ayP value2;
        C959740ayP value3;
        InterfaceC1162204Zt<C959740ayP> interfaceC1162204ZtQL2 = getInteractivityService().qL();
        if (interfaceC1162204ZtQL2 != null && (value = interfaceC1162204ZtQL2.getValue()) != null && value.LIZIZ && (interfaceC1162204ZtQL = getInteractivityService().qL()) != null && (value2 = interfaceC1162204ZtQL.getValue()) != null && value2.LIZ > 0) {
            InterfaceC1162204Zt<C959740ayP> interfaceC1162204ZtQL3 = getInteractivityService().qL();
            if (interfaceC1162204ZtQL3 == null || (value3 = interfaceC1162204ZtQL3.getValue()) == null) {
                return 0;
            }
            return value3.LIZ;
        }
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtB20 = getInteractivityService().B20();
        if (interfaceC1162204ZtB20 == null || (iIntValue = interfaceC1162204ZtB20.getValue().intValue()) <= 0) {
            return 0;
        }
        return iIntValue + getGiftToHotMsgTrayMargin();
    }

    public final int getOriginalTopMargin() {
        RevPadOrientation revPadOrientationK5;
        if (PadConfigUtils.LIZ()) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null) {
                revPadOrientationK5 = interfaceC1642330sjM.k5();
            } else {
                revPadOrientationK5 = null;
            }
            if (revPadOrientationK5 == RevPadOrientation.LANDSCAPE) {
                Object parent = getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                return ((((View) parent).getHeight() - getPublicScreenHeight()) - getPublicScreenMarginBottom()) - getHeight();
            }
            return 0;
        }
        return C1621630sBy.LIZJ(8.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        LJIIL(0L, true);
        C1639090se8.LJ.LIZIZ.LJ();
        C1638690sdU.LIZ().LIZJ();
        GiftTrayMessageManager giftTrayMessageManagerLIZ = C1638690sdU.LIZ();
        giftTrayMessageManagerLIZ.k = null;
        giftTrayMessageManagerLIZ.LIZJ();
        C1638730sdY c1638730sdY = this.l;
        if (c1638730sdY.LJIIIZ != null) {
            c1638730sdY.LJIIIZ = null;
        }
        if (c1638730sdY.LJIIJ != null) {
            c1638730sdY.LJIIJ = null;
        }
        c1638730sdY.LJII();
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.i;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.g.clear();
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162204ZtBl1 = giftContextLIZIZ.bl1()) != null) {
            interfaceC1162204ZtBl1.setValue(Boolean.FALSE);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        float f;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        Observable<Integer> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        Observable<C959740ayP> observableOnValueChanged4;
        Disposable disposableSubscribe4;
        super.onAttachedToWindow();
        InterfaceC1162204Zt<C959740ayP> interfaceC1162204ZtQL = getInteractivityService().qL();
        if (interfaceC1162204ZtQL != null && (observableOnValueChanged4 = interfaceC1162204ZtQL.onValueChanged()) != null && (disposableSubscribe4 = observableOnValueChanged4.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 409), 221))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.g);
        }
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtB20 = getInteractivityService().B20();
        if (interfaceC1162204ZtB20 != null && (observableOnValueChanged3 = interfaceC1162204ZtB20.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 408), 221))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.g);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (PadConfigUtils.LIZ()) {
            f = 20.0f;
        } else {
            f = 12.0f;
        }
        marginLayoutParams.leftMargin = C1621630sBy.LIZJ(f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, marginLayoutParams);
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162204ZtBl1 = giftContextLIZIZ.Bl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 410), 221))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.g);
        }
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null && (interfaceC1162204ZtCl1 = giftContextLIZIZ2.Cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 411), 221))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.g);
        }
        GiftTrayMessageManager giftTrayMessageManagerLIZ = C1638690sdU.LIZ();
        giftTrayMessageManagerLIZ.getClass();
        giftTrayMessageManagerLIZ.k = this;
        C1638730sdY c1638730sdY = this.l;
        c1638730sdY.LJIIIZ = this.f6536m;
        c1638730sdY.LJIIJ = this.f;
        C1638690sdU.LIZ().i = this.f;
        if (((C1609250rs0) C1646420spx.LJJ.getValue(null, C1646420spx.LIZ[22])).LIZJ()) {
            RxUtilKt.LIZIZ(GiftUtilsKt.LIZ("EVENT_WEB_SHOW", AFLambdaS390S0000000_32.get$arr$(155)), this.g);
            RxUtilKt.LIZIZ(GiftUtilsKt.LIZ("EVENT_WEB_CLOSE", AFLambdaS390S0000000_32.get$arr$(156)), this.g);
        }
    }

    @Override // X.AbstractC1638210sci
    public void setOnGiftTrayIdleStateListener(InterfaceC1638790sde interfaceC1638790sde) {
        this.k = interfaceC1638790sde;
    }

    private final void setAnchor(boolean z) {
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null) {
            giftContextLIZIZ.zl1().getValue().getClass();
        }
    }

    private final void setMAnchor(IBaseUser iBaseUser) {
        this.j = iBaseUser;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null) {
            giftContextLIZIZ.zl1().getValue().LIZ = iBaseUser;
        }
    }

    @Override // X.AbstractC1638210sci
    public final void LJIIJJI(boolean z) {
        if (getChildCount() <= 0) {
            return;
        }
        if (z) {
            LJIIL(0L, false);
        } else {
            LJIIL(0L, true);
        }
    }

    @Override // X.AbstractC1638210sci
    public void setPortrait(boolean z) {
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null) {
            giftContextLIZIZ.zl1().getValue().getClass();
        }
    }

    @Override // X.AbstractC1638210sci, X.C0B0Q, com.bytedance.common.jato.views.JatoOptFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.tra12.MatchRoomGiftTrayAnimationView", "com_bytedance_android_livesdk_gift_platform_business_tray2_MatchRoomGiftTrayAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIILJJIL(int i) {
        if (this.h == null) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            this.h = (ViewGroup.MarginLayoutParams) layoutParams;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = this.h;
        if (marginLayoutParams == null || marginLayoutParams.topMargin == i) {
            return;
        }
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
        }
        ValueAnimator valueAnimator2 = this.i;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(marginLayoutParams.topMargin, i);
        valueAnimatorOfInt.setDuration(100L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 3));
        valueAnimatorOfInt.start();
        this.i = valueAnimatorOfInt;
    }

    @Override // X.InterfaceC1638510sdC
    public final boolean Ba(NormalGiftMessage normalGiftMessage) {
        StringBuilder sb = new StringBuilder();
        if (normalGiftMessage != null) {
            C1639090se8 c1639090se8 = C1639090se8.LJ;
            c1639090se8.LIZIZ.LJFF(Long.valueOf(normalGiftMessage.a), "onConsumeMessage");
            sb.append("audioGiftTray;");
            if (!(normalGiftMessage instanceof C1638530sdE) || C1638080scV.LIZIZ(normalGiftMessage)) {
                if (this.l.LJIIIIZZ(normalGiftMessage)) {
                    C1638690sdU.LIZ().LJIIIIZZ(normalGiftMessage, false);
                    C1638690sdU.LIZ().g = normalGiftMessage;
                    C1638690sdU.LIZ().getClass();
                    GiftTrayMessageManager.LJIIJ(normalGiftMessage);
                    return true;
                }
                sb.append("mTop continue false;");
            }
            C1638730sdY c1638730sdY = this.l;
            if (c1638730sdY.LIZIZ) {
                c1638730sdY.LIZJ();
                C1638690sdU.LIZ().LJIIIIZZ(normalGiftMessage, false);
                C1638690sdU.LIZ().g = normalGiftMessage;
                C1638690sdU.LIZ().getClass();
                GiftTrayMessageManager.LJIIJ(normalGiftMessage);
                this.l.LJFF(normalGiftMessage);
                return true;
            }
            sb.append("mTop idle false ");
            InterfaceC1639040se3 interfaceC1639040se3 = c1639090se8.LIZIZ;
            Long lValueOf = Long.valueOf(normalGiftMessage.a);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(normalGiftMessage.b);
            sb2.append(" not consume this time");
            interfaceC1639040se3.LJFF(lValueOf, StringBuilderCache.release(sb2));
        }
        String str = this.d;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Consume failed ");
        sb3.append(normalGiftMessage);
        sb3.append(' ');
        sb3.append((Object) sb);
        C1638910sdq.LIZJ(str, StringBuilderCache.release(sb3));
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MatchRoomGiftTrayAnimationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1638210sci
    public final void LJIIJ(C1635880sYx topListener, C1635890sYy bottomListener) {
        Intrinsics.checkNotNullParameter(topListener, "topListener");
        Intrinsics.checkNotNullParameter(bottomListener, "bottomListener");
        this.f = topListener;
        this.l.LJIIJ = topListener;
        C1638690sdU.LIZ().i = topListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0scH, X.0sdc] */
    public MatchRoomGiftTrayAnimationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = "MatchRoomGiftTrayAnimationView";
        this.e = C1638780sdd.LIZ();
        this.g = new CompositeDisposable();
        C1638730sdY c1638730sdY = new C1638730sdY(context, this, 2);
        this.l = c1638730sdY;
        ?? r0 = new InterfaceC1637940scH() { // from class: X.0sdc
            @Override // X.InterfaceC1637940scH
            public final void onPlay() {
                this.LIZ.LJIILL();
                MatchRoomGiftTrayAnimationView matchRoomGiftTrayAnimationView = this.LIZ;
                matchRoomGiftTrayAnimationView.getClass();
                C1638690sdU.LIZ().j = matchRoomGiftTrayAnimationView.l.LIZIZ;
                InterfaceC1638790sde onGiftTrayIdleStateListener = this.LIZ.getOnGiftTrayIdleStateListener();
                if (onGiftTrayIdleStateListener != null) {
                    onGiftTrayIdleStateListener.LJ();
                }
                this.LIZ.LJIIL(50L, false);
            }

            @Override // X.InterfaceC1637940scH
            public final void LIZ(NormalGiftMessage normalGiftMessage) {
                InterfaceC1638790sde onGiftTrayIdleStateListener;
                Intrinsics.checkNotNullParameter(normalGiftMessage, "normalGiftMessage");
                InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZIZ;
                Long lValueOf = Long.valueOf(normalGiftMessage.a);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play onFinish ");
                sb.append(normalGiftMessage.b);
                interfaceC1639040se3.LJI(lValueOf, StringBuilderCache.release(sb));
                MatchRoomGiftTrayAnimationView matchRoomGiftTrayAnimationView = this.LIZ;
                matchRoomGiftTrayAnimationView.getClass();
                C1638690sdU.LIZ().j = matchRoomGiftTrayAnimationView.l.LIZIZ;
                this.LIZ.l.LIZJ();
                MatchRoomGiftTrayAnimationView matchRoomGiftTrayAnimationView2 = this.LIZ;
                if (matchRoomGiftTrayAnimationView2.l.LIZIZ && (onGiftTrayIdleStateListener = matchRoomGiftTrayAnimationView2.getOnGiftTrayIdleStateListener()) != null) {
                    onGiftTrayIdleStateListener.onIdle();
                }
                C1638690sdU.LIZ().LJIIIZ(normalGiftMessage);
                C1638690sdU.LIZ().LJIIL();
                this.LIZ.LJIIL(300L, true);
            }
        };
        this.f6536m = r0;
        c1638730sdY.LJIIIZ = r0;
    }

    @Override // X.AbstractC1638210sci
    public final void LJIIIZ(int i, boolean z, boolean z2, IBaseUser iBaseUser) throws Resources.NotFoundException {
        C1638730sdY c1638730sdY = this.l;
        c1638730sdY.LJIIJJI = i;
        c1638730sdY.LJIIZILJ = z;
        c1638730sdY.LJIJI = z2;
        c1638730sdY.LJIIIZ(c1638730sdY.LJIIIIZZ);
        setMAnchor(iBaseUser);
    }
}
