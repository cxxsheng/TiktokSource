package com.bytedance.android.live.messagewindow.framework.process;

import X.C1621630sBy;
import X.C1623720sFL;
import X.C1623760sFP;
import X.InterfaceC1623670sFG;
import X.InterfaceC1623800sFT;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class MsgWindowPositionAdjuster implements InterfaceC1623670sFG {
    public final View LIZ;
    public final C1623760sFP LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC1623670sFG
    public final void LIZJ() {
        LIZIZ();
        LIZLLL();
        LIZ();
        LJ();
    }

    @Override // X.InterfaceC1623670sFG
    public final void unload() {
        C1623760sFP c1623760sFP = this.LIZIZ;
        c1623760sFP.LIZIZ.clear();
        c1623760sFP.LIZ.clear();
    }

    @Override // X.InterfaceC1623670sFG
    public final void LIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float fLIZIZ = ((InterfaceC1623800sFT) this.LIZJ.getValue()).LIZIZ();
        ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = C1621630sBy.LIZJ(fLIZIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, this.LIZ.getLayoutParams());
    }

    @Override // X.InterfaceC1623670sFG
    public final void LIZIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float fLIZLLL = ((InterfaceC1623800sFT) this.LIZJ.getValue()).LIZLLL();
        ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = C1621630sBy.LIZJ(fLIZLLL);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, this.LIZ.getLayoutParams());
    }

    @Override // X.InterfaceC1623670sFG
    public final void LIZLLL() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float fLIZ = ((InterfaceC1623800sFT) this.LIZJ.getValue()).LIZ();
        ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(fLIZ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, this.LIZ.getLayoutParams());
    }

    @Override // X.InterfaceC1623670sFG
    public final void LJ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float fLIZJ = ((InterfaceC1623800sFT) this.LIZJ.getValue()).LIZJ();
        ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.leftMargin = C1621630sBy.LIZJ(fLIZJ);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, this.LIZ.getLayoutParams());
    }

    @Override // X.InterfaceC1623670sFG
    public final void load() {
        Disposable disposableSubscribe;
        C1623760sFP c1623760sFP = this.LIZIZ;
        c1623760sFP.getClass();
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(C1623720sFL.class);
        if (observableLIZIZ != null && (disposableSubscribe = observableLIZIZ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1623760sFP, 44), 33))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, c1623760sFP.LIZIZ);
        }
    }

    public MsgWindowPositionAdjuster(View cardContainer) {
        Intrinsics.checkNotNullParameter(cardContainer, "cardContainer");
        this.LIZ = cardContainer;
        this.LIZIZ = new C1623760sFP();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 20));
    }
}
