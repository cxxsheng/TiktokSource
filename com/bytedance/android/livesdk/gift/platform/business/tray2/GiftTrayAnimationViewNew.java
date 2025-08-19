package com.bytedance.android.livesdk.gift.platform.business.tray2;

import X.AbstractC1638210sci;
import X.C0XNL;
import X.C1486680ogJ;
import X.C15979067i;
import X.C1621630sBy;
import X.C1635880sYx;
import X.C1635890sYy;
import X.C1638690sdU;
import X.C1638710sdW;
import X.C1638730sdY;
import X.C1638750sda;
import X.C1638760sdb;
import X.C1638780sdd;
import X.C1639090se8;
import X.C1639130seC;
import X.C1643510slG;
import X.C1644670sn8;
import X.InterfaceC1162204Zt;
import X.InterfaceC15980067j;
import X.InterfaceC1637790sc2;
import X.InterfaceC1637940scH;
import X.InterfaceC1638400sd1;
import X.InterfaceC1638510sdC;
import X.InterfaceC1638790sde;
import X.InterfaceC674670QRq;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.effectDialog.GiftTrayDialog;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.tray2.GiftTrayAnimationViewNew;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes27.dex */
public final class GiftTrayAnimationViewNew extends AbstractC1638210sci implements InterfaceC1638510sdC {
    public final String d;
    public final InterfaceC1637790sc2 e;
    public boolean f;
    public IBaseUser g;
    public InterfaceC1638790sde h;
    public GiftTrayDialog i;
    public final C1638730sdY j;
    public final C1638730sdY k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6533m;
    public boolean n;
    public final C1638750sda o;
    public final C1638760sdb p;
    public InterfaceC674670QRq q;
    public InterfaceC674670QRq r;
    public final CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6534t;

    public final String getGTAG() {
        return this.d;
    }

    @Override // X.AbstractC1638210sci
    public InterfaceC1638790sde getOnGiftTrayIdleStateListener() {
        return this.h;
    }

    @Override // X.AbstractC1638210sci
    public final void LIZLLL() {
        this.j.LJII();
    }

    @Override // X.AbstractC1638210sci
    public final boolean LJ() {
        if (this.j.LIZIZ && this.k.LIZIZ) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1638210sci
    public final void LIZIZ() {
        C1639130seC.LIZ(getContext());
        this.j.getClass();
        this.k.getClass();
    }

    @Override // X.AbstractC1638210sci
    public final void LJIIIIZZ() {
        C1638730sdY c1638730sdY = this.j;
        c1638730sdY.LJIIIZ = this.o;
        c1638730sdY.LJIIJ = this.q;
        getDataCenter();
        if (!C1638710sdW.LIZ()) {
            C1638730sdY c1638730sdY2 = this.k;
            c1638730sdY2.LJIIIZ = this.p;
            c1638730sdY2.LJIIJ = this.r;
        }
    }

    @Override // X.AbstractC1638210sci
    public final void LIZJ() {
        C1638690sdU.LIZ().LIZJ();
        this.j.LJII();
        this.k.LJII();
        if (AbstractC1638210sci.LJFF()) {
            Disposable disposable = this.l;
            if (disposable != null) {
                disposable.dispose();
            }
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1638400sd1 interfaceC1638400sd1 = (InterfaceC1638400sd1) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1638400sd1.class);
            if (interfaceC1638400sd1 != null) {
                interfaceC1638400sd1.US(0.0f);
            }
        }
    }

    @Override // X.AbstractC1638210sci
    public final void LJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseAnimation mTopController=");
        sb.append(this.j.LIZIZ);
        sb.append(", mBottomController=");
        sb.append(this.k.LIZIZ);
        ALogger.e("PauseAnim", StringBuilderCache.release(sb));
        C1638730sdY c1638730sdY = this.j;
        if (!c1638730sdY.LIZIZ) {
            c1638730sdY.LJ.LJI();
        }
        C1638730sdY c1638730sdY2 = this.k;
        if (!c1638730sdY2.LIZIZ) {
            c1638730sdY2.LJ.LJI();
        }
    }

    public final float LJIILL() {
        DataCenter dataCenter;
        Integer num;
        if (((Boolean) C1643510slG.LJIIL.getValue(null, C1643510slG.LIZ[11])).booleanValue() && (dataCenter = getDataCenter()) != null && (num = (Integer) dataCenter.get("cast_game_panel_height_change", (String) 0)) != null && num.intValue() > 0) {
            return 32.0f;
        }
        return 55.0f;
    }

    public final void LJIILLIIL() {
        boolean z;
        GiftTrayMessageManager giftTrayMessageManagerLIZ = C1638690sdU.LIZ();
        getDataCenter();
        if (C1638710sdW.LIZ()) {
            z = this.j.LIZIZ;
        } else if (!this.j.LIZIZ && !this.k.LIZIZ) {
            z = false;
        } else {
            z = true;
        }
        giftTrayMessageManagerLIZ.j = z;
    }

    @Override // X.AbstractC1638210sci
    public final void LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resumeAnimation mTopController=");
        sb.append(this.j.LIZIZ);
        sb.append(", mBottomController=");
        sb.append(this.k.LIZIZ);
        ALogger.i("PauseAnim", StringBuilderCache.release(sb));
        C1638730sdY c1638730sdY = this.j;
        if (!c1638730sdY.LIZIZ) {
            c1638730sdY.LJ.LJIIJJI();
        } else {
            C1638690sdU.LIZ().LJIIL();
        }
        C1638730sdY c1638730sdY2 = this.k;
        if (!c1638730sdY2.LIZIZ) {
            c1638730sdY2.LJ.LJIIJJI();
        } else {
            C1638690sdU.LIZ().LJIIL();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        super.onAttachedToWindow();
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162204ZtBl1 = giftContextLIZIZ.Bl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtBl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 405), 220))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.s);
        }
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null && (interfaceC1162204ZtCl1 = giftContextLIZIZ2.Cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 406), 220))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.s);
        }
        GiftTrayMessageManager giftTrayMessageManagerLIZ = C1638690sdU.LIZ();
        giftTrayMessageManagerLIZ.getClass();
        giftTrayMessageManagerLIZ.k = this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C1639090se8.LJ.LIZIZ.LJ();
        C1638690sdU.LIZ().LIZJ();
        GiftTrayMessageManager giftTrayMessageManagerLIZ = C1638690sdU.LIZ();
        giftTrayMessageManagerLIZ.k = null;
        giftTrayMessageManagerLIZ.LIZJ();
        C1638730sdY c1638730sdY = this.j;
        if (c1638730sdY.LJIIIZ != null) {
            c1638730sdY.LJIIIZ = null;
        }
        if (c1638730sdY.LJIIJ != null) {
            c1638730sdY.LJIIJ = null;
        }
        c1638730sdY.LJII();
        C1638730sdY c1638730sdY2 = this.k;
        if (c1638730sdY2.LJIIIZ != null) {
            c1638730sdY2.LJIIIZ = null;
        }
        if (c1638730sdY2.LJIIJ != null) {
            c1638730sdY2.LJIIJ = null;
        }
        c1638730sdY2.LJII();
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        GiftTrayDialog giftTrayDialog = this.i;
        if (giftTrayDialog != null) {
            giftTrayDialog.dismiss();
        }
        this.s.clear();
        super.onDetachedFromWindow();
    }

    public final void LJIILJJIL() {
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = -1.0f;
        if (LJ()) {
            floatRef.element = 0.0f;
        } else if (!this.j.LIZIZ && this.k.LIZIZ && (AbstractC1638210sci.LJFF() || !((Boolean) C1643510slG.LJIIJJI.getValue(null, C1643510slG.LIZ[10])).booleanValue())) {
            floatRef.element = C1621630sBy.LIZJ(LJIILL());
        }
        if (floatRef.element == -1.0f && ((Boolean) C1643510slG.LJIIJJI.getValue(null, C1643510slG.LIZ[10])).booleanValue() && !AbstractC1638210sci.LJFF()) {
            floatRef.element = 0.0f;
        }
        if (floatRef.element >= 0.0f) {
            Disposable disposable = this.l;
            if (disposable != null) {
                disposable.dispose();
            }
            this.l = Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(floatRef, 407), 220), new AConsumerS119S0100000_32((Function1) AFLambdaS383S0000000_25.get$arr$(134), 220));
        }
    }

    @Override // X.AbstractC1638210sci
    public void setAboveDialog(GiftTrayDialog giftTrayDialog) {
        this.i = giftTrayDialog;
    }

    @Override // X.AbstractC1638210sci
    public void setOnGiftTrayIdleStateListener(InterfaceC1638790sde interfaceC1638790sde) {
        this.h = interfaceC1638790sde;
    }

    private final void setAnchor(boolean z) {
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null) {
            giftContextLIZIZ.zl1().getValue().getClass();
        }
    }

    private final void setMAnchor(IBaseUser iBaseUser) {
        this.g = iBaseUser;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null) {
            giftContextLIZIZ.zl1().getValue().LIZ = iBaseUser;
        }
    }

    @Override // X.AbstractC1638210sci
    public void setContainerVisible(boolean z) {
        DataCenter dataCenter;
        if (this.f6534t != z && (dataCenter = getDataCenter()) != null) {
            dataCenter.lambda$put$1("data_gift_tray_visiable", Boolean.valueOf(z));
        }
        this.f6534t = z;
    }

    @Override // X.AbstractC1638210sci
    public void setPortrait(boolean z) {
        this.f = z;
        boolean z2 = !z;
        this.j.LJIJ = z2;
        this.k.LJIJ = z2;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.tra12.GiftTrayAnimationViewNew", "com_bytedance_android_livesdk_gift_platform_business_tray2_GiftTrayAnimationViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.AbstractC1638210sci
    public final void LJIIJJI(boolean z) {
        float f;
        int iLIZJ;
        if (!AbstractC1638210sci.LJFF()) {
            return;
        }
        if (z) {
            if (!this.k.LIZIZ) {
                iLIZJ = C1621630sBy.LIZJ(2 * LJIILL());
            } else {
                if (!this.j.LIZIZ) {
                    iLIZJ = C1621630sBy.LIZJ(LJIILL());
                }
                f = 0.0f;
            }
            f = iLIZJ;
        } else {
            f = 0.0f;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1638400sd1 interfaceC1638400sd1 = (InterfaceC1638400sd1) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1638400sd1.class);
        if (interfaceC1638400sd1 != null) {
            interfaceC1638400sd1.US(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ad  */
    @Override // X.InterfaceC1638510sdC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Ba(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r24) {
        /*
            Method dump skipped, instructions count: 1145
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.tray2.GiftTrayAnimationViewNew.Ba(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftTrayAnimationViewNew(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1638210sci
    public final void LJIIJ(C1635880sYx topListener, C1635890sYy bottomListener) {
        Intrinsics.checkNotNullParameter(topListener, "topListener");
        Intrinsics.checkNotNullParameter(bottomListener, "bottomListener");
        this.q = topListener;
        this.j.LJIIJ = topListener;
        getDataCenter();
        if (!C1638710sdW.LIZ()) {
            this.r = topListener;
            this.k.LJIIJ = topListener;
        }
        C1638690sdU.LIZ().i = topListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0scH, X.0sdb] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0scH, X.0sda] */
    public GiftTrayAnimationViewNew(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = "GiftTrayAnimationViewNew";
        this.e = C1638780sdd.LIZ();
        this.f = true;
        C1638730sdY c1638730sdY = new C1638730sdY(context, this, 2);
        this.j = c1638730sdY;
        C1638730sdY c1638730sdY2 = new C1638730sdY(context, this, 1);
        this.k = c1638730sdY2;
        ?? r2 = new InterfaceC1637940scH() { // from class: X.0sda
            @Override // X.InterfaceC1637940scH
            public final void onPlay() {
                this.LIZ.LJIILLIIL();
                InterfaceC1638790sde onGiftTrayIdleStateListener = this.LIZ.getOnGiftTrayIdleStateListener();
                if (onGiftTrayIdleStateListener != null) {
                    onGiftTrayIdleStateListener.LIZJ();
                }
                InterfaceC1638790sde onGiftTrayIdleStateListener2 = this.LIZ.getOnGiftTrayIdleStateListener();
                if (onGiftTrayIdleStateListener2 != null) {
                    onGiftTrayIdleStateListener2.LJ();
                }
                GiftTrayAnimationViewNew giftTrayAnimationViewNew = this.LIZ;
                if (!giftTrayAnimationViewNew.f6533m) {
                    giftTrayAnimationViewNew.f6533m = AbstractC1638210sci.LJFF();
                }
                GiftTrayAnimationViewNew giftTrayAnimationViewNew2 = this.LIZ;
                if (giftTrayAnimationViewNew2.f6533m && giftTrayAnimationViewNew2.c && giftTrayAnimationViewNew2.k.LIZIZ) {
                    Disposable disposable = giftTrayAnimationViewNew2.l;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    float fLIZJ = C1621630sBy.LIZJ(this.LIZ.LJIILL());
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1638400sd1 interfaceC1638400sd1 = (InterfaceC1638400sd1) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1638400sd1.class);
                    if (interfaceC1638400sd1 != null) {
                        interfaceC1638400sd1.US(fLIZJ);
                    }
                }
            }

            @Override // X.InterfaceC1637940scH
            public final void LIZ(NormalGiftMessage normalGiftMessage) {
                GiftTrayDialog giftTrayDialog;
                InterfaceC1638790sde onGiftTrayIdleStateListener;
                Intrinsics.checkNotNullParameter(normalGiftMessage, "normalGiftMessage");
                InterfaceC1639040se3 interfaceC1639040se3 = C1639090se8.LJ.LIZIZ;
                Long lValueOf = Long.valueOf(normalGiftMessage.a);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play onFinish ");
                sb.append(normalGiftMessage.b);
                interfaceC1639040se3.LJI(lValueOf, StringBuilderCache.release(sb));
                this.LIZ.LJIILLIIL();
                this.LIZ.j.LIZJ();
                InterfaceC1638790sde onGiftTrayIdleStateListener2 = this.LIZ.getOnGiftTrayIdleStateListener();
                if (onGiftTrayIdleStateListener2 != null) {
                    onGiftTrayIdleStateListener2.LIZ();
                }
                if (this.LIZ.LJ() && (onGiftTrayIdleStateListener = this.LIZ.getOnGiftTrayIdleStateListener()) != null) {
                    onGiftTrayIdleStateListener.onIdle();
                }
                C1638690sdU.LIZ().LJIIIZ(normalGiftMessage);
                C1638690sdU.LIZ().LJIIL();
                if (this.LIZ.LJ() && (giftTrayDialog = this.LIZ.i) != null) {
                    giftTrayDialog.dismiss();
                }
                GiftTrayAnimationViewNew giftTrayAnimationViewNew = this.LIZ;
                if (giftTrayAnimationViewNew.f6533m && giftTrayAnimationViewNew.c) {
                    giftTrayAnimationViewNew.f6533m = false;
                    giftTrayAnimationViewNew.LJIILJJIL();
                }
            }
        };
        this.o = r2;
        ?? r1 = new InterfaceC1637940scH() { // from class: X.0sdb
            @Override // X.InterfaceC1637940scH
            public final void onPlay() {
                this.LIZ.LJIILLIIL();
                InterfaceC1638790sde onGiftTrayIdleStateListener = this.LIZ.getOnGiftTrayIdleStateListener();
                if (onGiftTrayIdleStateListener != null) {
                    onGiftTrayIdleStateListener.LIZLLL();
                }
                InterfaceC1638790sde onGiftTrayIdleStateListener2 = this.LIZ.getOnGiftTrayIdleStateListener();
                if (onGiftTrayIdleStateListener2 != null) {
                    onGiftTrayIdleStateListener2.LJ();
                }
                GiftTrayAnimationViewNew giftTrayAnimationViewNew = this.LIZ;
                if (!giftTrayAnimationViewNew.n) {
                    giftTrayAnimationViewNew.n = AbstractC1638210sci.LJFF();
                }
                GiftTrayAnimationViewNew giftTrayAnimationViewNew2 = this.LIZ;
                if (giftTrayAnimationViewNew2.n && giftTrayAnimationViewNew2.c) {
                    Disposable disposable = giftTrayAnimationViewNew2.l;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    float fLIZJ = C1621630sBy.LIZJ(2 * this.LIZ.LJIILL());
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1638400sd1 interfaceC1638400sd1 = (InterfaceC1638400sd1) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1638400sd1.class);
                    if (interfaceC1638400sd1 != null) {
                        interfaceC1638400sd1.US(fLIZJ);
                    }
                }
            }

            @Override // X.InterfaceC1637940scH
            public final void LIZ(NormalGiftMessage normalGiftMessage) {
                GiftTrayDialog giftTrayDialog;
                InterfaceC1638790sde onGiftTrayIdleStateListener;
                Intrinsics.checkNotNullParameter(normalGiftMessage, "normalGiftMessage");
                C1639090se8.LJ.LIZIZ.LJI(Long.valueOf(normalGiftMessage.a), "play onFinish");
                this.LIZ.LJIILLIIL();
                this.LIZ.k.LIZJ();
                InterfaceC1638790sde onGiftTrayIdleStateListener2 = this.LIZ.getOnGiftTrayIdleStateListener();
                if (onGiftTrayIdleStateListener2 != null) {
                    onGiftTrayIdleStateListener2.LIZIZ();
                }
                if (this.LIZ.LJ() && (onGiftTrayIdleStateListener = this.LIZ.getOnGiftTrayIdleStateListener()) != null) {
                    onGiftTrayIdleStateListener.onIdle();
                }
                C1638690sdU.LIZ().LJIIIZ(normalGiftMessage);
                C1638690sdU.LIZ().LJIIL();
                if (this.LIZ.LJ() && (giftTrayDialog = this.LIZ.i) != null) {
                    giftTrayDialog.dismiss();
                }
                GiftTrayAnimationViewNew giftTrayAnimationViewNew = this.LIZ;
                if (giftTrayAnimationViewNew.n && giftTrayAnimationViewNew.c) {
                    giftTrayAnimationViewNew.n = false;
                    giftTrayAnimationViewNew.LJIILJJIL();
                }
            }
        };
        this.p = r1;
        this.s = new CompositeDisposable();
        c1638730sdY.LJIIIZ = r2;
        getDataCenter();
        if (!C1638710sdW.LIZ()) {
            c1638730sdY2.LJIIIZ = r1;
        }
        this.f6534t = true;
    }

    @Override // X.AbstractC1638210sci
    public final void LJIIIZ(int i, boolean z, boolean z2, IBaseUser iBaseUser) throws Resources.NotFoundException {
        C1638730sdY c1638730sdY = this.j;
        c1638730sdY.LJIIJJI = i;
        c1638730sdY.LJIIZILJ = z;
        c1638730sdY.LJIJI = z2;
        c1638730sdY.LJIIIZ(c1638730sdY.LJIIIIZZ);
        C1638730sdY c1638730sdY2 = this.k;
        c1638730sdY2.LJIIJJI = i;
        c1638730sdY2.LJIIZILJ = z;
        c1638730sdY2.LJIJI = z2;
        c1638730sdY2.LJIIIZ(c1638730sdY2.LJIIIIZZ);
        setMAnchor(iBaseUser);
    }
}
