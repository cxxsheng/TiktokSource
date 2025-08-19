package com.bytedance.android.live.profit.player;

import X.C0XNL;
import X.C1295704vQ;
import X.C1486800ogV;
import X.C1604830rks;
import X.C1604850rku;
import X.C2354331Gz6;
import X.InterfaceC1605650rmC;
import X.InterfaceC955150ar0;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EnterEffectProfilePreviewView extends FrameLayout implements InterfaceC955150ar0 {
    public final C1604850rku a;
    public final CompositeDisposable b;
    public InterfaceC1605650rmC c;
    public final Lazy d;

    @Override // X.InterfaceC955150ar0
    public final View LIZJ() {
        return this;
    }

    @Override // X.InterfaceC955150ar0
    public C1604850rku getPreviewData() {
        return this.a;
    }

    public final IAssetsManager getAssetManager() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAssetsManager) value;
    }

    @Override // X.InterfaceC955150ar0
    public final void LIZ() {
        InterfaceC1605650rmC interfaceC1605650rmC = this.c;
        if (interfaceC1605650rmC != null) {
            ((C2354331Gz6) interfaceC1605650rmC).LIZIZ(this);
        }
        InterfaceC1605650rmC interfaceC1605650rmC2 = this.c;
        if (interfaceC1605650rmC2 != null) {
            ((C2354331Gz6) interfaceC1605650rmC2).LIZLLL();
        }
    }

    @Override // X.InterfaceC955150ar0
    public final void LIZIZ() {
        C2354331Gz6 c2354331Gz6LIZJ = ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).giftPlayControllerManager().LIZJ(C1295704vQ.LIZIZ(getContext()));
        this.c = c2354331Gz6LIZJ;
        c2354331Gz6LIZJ.LJIIIIZZ = false;
        ALogger.w("EnterEffectProfilePreview", "waiting for asset sync");
        RxUtilKt.LIZIZ(C1604830rks.LIZ(getAssetManager()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 60), 47), new AConsumerS119S0100000_32((Function1) AFLambdaS369S0000000_15.get$arr$(86), 47)), this.b);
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.pl.EnterEffectProfilePreviewView", "com_bytedance_android_live_profit_player_EnterEffectProfilePreviewView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterEffectProfilePreviewView(Context context, C1604850rku previewData) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(previewData, "previewData");
        this.a = previewData;
        this.b = new CompositeDisposable();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(22));
    }
}
