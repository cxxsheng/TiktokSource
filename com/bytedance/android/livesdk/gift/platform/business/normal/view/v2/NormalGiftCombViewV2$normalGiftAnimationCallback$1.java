package com.bytedance.android.livesdk.gift.platform.business.normal.view.v2;

import X.C1637980scL;
import X.C1638100scX;
import X.C1638690sdU;
import X.InterfaceC1635130sXk;
import X.InterfaceC1637740sbx;
import X.InterfaceC1637790sc2;
import X.InterfaceC1637940scH;
import X.RunnableC1635400sYB;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.TrayPreEffect;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class NormalGiftCombViewV2$normalGiftAnimationCallback$1 implements InterfaceC1635130sXk {
    public final /* synthetic */ NormalGiftCombViewV2 LIZ;

    @Override // X.InterfaceC1635130sXk
    public final void LIZIZ() {
        InterfaceC1637740sbx interfaceC1637740sbx = this.LIZ.p;
        if (interfaceC1637740sbx != null) {
            interfaceC1637740sbx.onExit();
        }
    }

    @Override // X.InterfaceC1635130sXk
    public final void LJ() {
        InterfaceC1637940scH interfaceC1637940scH = this.LIZ.q;
        if (interfaceC1637940scH != null) {
            interfaceC1637940scH.onPlay();
        }
    }

    public final void LJFF() {
        if (C1638690sdU.LIZ().l) {
            this.LIZ.f6524m = true;
            ALogger.d("PauseAnim", "NormalGiftCombViewV2 isExitAnimationDelay=true");
        } else {
            NormalGiftCombViewV2 normalGiftCombViewV2 = this.LIZ;
            normalGiftCombViewV2.getClass();
            TimonTransmit.android_view_View_post(normalGiftCombViewV2, new RunnableC1635400sYB(normalGiftCombViewV2));
        }
    }

    @Override // X.InterfaceC1635130sXk
    public final void LIZJ() {
        Integer numValueOf;
        NormalGiftMessage normalGiftMessage;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        TrayPreEffect trayPreEffect;
        IImageModel preEffectImg;
        NormalGiftCombViewV2 normalGiftCombViewV2;
        NormalGiftMessage normalGiftMessage2;
        IGiftMessage iGiftMessageLJIILLIIL2;
        GiftTrayInfo trayInfo2;
        TrayPreEffect trayPreEffect2;
        InterfaceC1637940scH interfaceC1637940scH = this.LIZ.q;
        if (interfaceC1637940scH != null) {
            interfaceC1637940scH.onPlay();
        }
        NormalGiftMessage normalGiftMessage3 = this.LIZ.h;
        if (normalGiftMessage3 != null && (iGiftMessageLJIILLIIL2 = normalGiftMessage3.LJIILLIIL()) != null && (trayInfo2 = iGiftMessageLJIILLIIL2.getTrayInfo()) != null && (trayPreEffect2 = trayInfo2.getTrayPreEffect()) != null) {
            numValueOf = Integer.valueOf(trayPreEffect2.getPreEffectSource());
        } else {
            numValueOf = null;
        }
        if (C1637980scL.LJFF(numValueOf) && (normalGiftMessage = this.LIZ.h) != null && (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && (trayPreEffect = trayInfo.getTrayPreEffect()) != null && (preEffectImg = trayPreEffect.getPreEffectImg()) != null && preEffectImg.isValid() && (normalGiftMessage2 = (normalGiftCombViewV2 = this.LIZ).h) != null) {
            normalGiftCombViewV2.LJJIIZ(normalGiftMessage2);
        }
    }

    @Override // X.InterfaceC1635130sXk
    public final void LIZLLL() {
        int i;
        long j;
        GiftIconMaskView giftIconMaskView;
        Disposable disposable = this.LIZ.i;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.LIZ.getAutoExit()) {
            NormalGiftCombViewV2 normalGiftCombViewV2 = this.LIZ;
            normalGiftCombViewV2.i = Observable.timer(normalGiftCombViewV2.getDuration(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 390), 212));
        }
        NormalGiftCombViewV2 normalGiftCombViewV22 = this.LIZ;
        NormalGiftMessage normalGiftMessage = normalGiftCombViewV22.h;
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
        InterfaceC1637790sc2 interfaceC1637790sc2 = normalGiftCombViewV22.n;
        if (interfaceC1637790sc2 instanceof C1638100scX) {
            interfaceC1637790sc2.getClass();
            if (C1638100scX.LJIIL(j3) >= 2 && (giftIconMaskView = (GiftIconMaskView) this.LIZ.LJIILJJIL(R.id.j0h)) != null) {
                giftIconMaskView.LIZIZ();
            }
        }
        NormalGiftCombViewV2 normalGiftCombViewV23 = this.LIZ;
        normalGiftCombViewV23.l = false;
        InterfaceC1637740sbx interfaceC1637740sbx = normalGiftCombViewV23.p;
        if (interfaceC1637740sbx != null) {
            interfaceC1637740sbx.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    @Override // X.InterfaceC1635130sXk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2$normalGiftAnimationCallback$1.LIZ():void");
    }

    public NormalGiftCombViewV2$normalGiftAnimationCallback$1(NormalGiftCombViewV2 normalGiftCombViewV2) {
        this.LIZ = normalGiftCombViewV2;
    }
}
