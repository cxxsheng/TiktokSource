package com.bytedance.android.livesdk.gift.vs.tray.view;

import X.C1637760sbz;
import X.C1638100scX;
import X.C1638530sdE;
import X.InterfaceC1635130sXk;
import X.InterfaceC1637740sbx;
import X.InterfaceC1637790sc2;
import X.InterfaceC1637940scH;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class VSGiftTrayAnimationView$normalGiftAnimationCallback$1 implements InterfaceC1635130sXk {
    public final /* synthetic */ C1637760sbz LIZ;

    @Override // X.InterfaceC1635130sXk
    public final void LIZIZ() {
        InterfaceC1637740sbx interfaceC1637740sbx = this.LIZ.i;
        if (interfaceC1637740sbx != null) {
            interfaceC1637740sbx.onExit();
        }
    }

    @Override // X.InterfaceC1635130sXk
    public final void LIZJ() {
        InterfaceC1637940scH interfaceC1637940scH = this.LIZ.j;
        if (interfaceC1637940scH != null) {
            interfaceC1637940scH.onPlay();
        }
    }

    @Override // X.InterfaceC1635130sXk
    public final void LJ() {
        InterfaceC1637940scH interfaceC1637940scH = this.LIZ.j;
        if (interfaceC1637940scH != null) {
            interfaceC1637940scH.onPlay();
        }
    }

    @Override // X.InterfaceC1635130sXk
    public final void LIZ() {
        C1637760sbz c1637760sbz = this.LIZ;
        if (!(c1637760sbz.d instanceof C1638530sdE) && c1637760sbz.c && c1637760sbz.getComboBody() != null) {
            this.LIZ.getComboBody().setVisibility(0);
            C1637760sbz c1637760sbz2 = this.LIZ;
            c1637760sbz2.b = c1637760sbz2.h.LIZ(c1637760sbz2.getComboBody(), this);
            this.LIZ.getClass();
            Animator animator = this.LIZ.b;
            if (animator != null) {
                animator.start();
                return;
            }
            return;
        }
        LIZLLL();
    }

    @Override // X.InterfaceC1635130sXk
    public final void LIZLLL() {
        int i;
        long j;
        Disposable disposable = this.LIZ.e;
        if (disposable != null) {
            disposable.dispose();
        }
        C1637760sbz c1637760sbz = this.LIZ;
        if (!(c1637760sbz.d instanceof C1638530sdE)) {
            c1637760sbz.e = Observable.timer(c1637760sbz.a, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 458), 252));
        }
        C1637760sbz c1637760sbz2 = this.LIZ;
        NormalGiftMessage normalGiftMessage = c1637760sbz2.d;
        if (normalGiftMessage != null) {
            i = normalGiftMessage.g;
        } else {
            i = 0;
        }
        long j2 = i;
        if (normalGiftMessage != null) {
            j = normalGiftMessage.k;
        } else {
            j = 0;
        }
        long j3 = j2 * j;
        InterfaceC1637790sc2 interfaceC1637790sc2 = c1637760sbz2.g;
        if (interfaceC1637790sc2 instanceof C1638100scX) {
            interfaceC1637790sc2.getClass();
            if (C1638100scX.LJIIL(j3) >= 2) {
                this.LIZ.getGiftIconAnimationView().LIZIZ();
            }
        }
        this.LIZ.getClass();
        InterfaceC1637740sbx interfaceC1637740sbx = this.LIZ.i;
        if (interfaceC1637740sbx != null) {
            interfaceC1637740sbx.LIZ();
        }
    }

    public VSGiftTrayAnimationView$normalGiftAnimationCallback$1(C1637760sbz c1637760sbz) {
        this.LIZ = c1637760sbz;
    }
}
