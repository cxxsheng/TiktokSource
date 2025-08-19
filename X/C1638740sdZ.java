package X;

import Y.AConsumerS119S0100000_32;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0sdZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1638740sdZ implements InterfaceC1637740sbx {
    public final /* synthetic */ C1638730sdY LIZ;

    @Override // X.InterfaceC1637740sbx
    public final void LIZIZ() {
        Disposable disposable = this.LIZ.LJIILJJIL;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LIZ.LJIILL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LIZ.LIZJ = false;
    }

    @Override // X.InterfaceC1637740sbx
    public final void LIZ() {
        if (((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getGiftTraySwitch() && ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getNeedShowGiftEffectSwitch()) {
            this.LIZ.getClass();
            if (C1644670sn8.LIZIZ() != null) {
                this.LIZ.LJIL = C1638690sdU.LIZ().LJIILIIL();
                C1638730sdY c1638730sdY = this.LIZ;
                if (c1638730sdY.LJIL == c1638730sdY.LJFF) {
                    Disposable disposable = c1638730sdY.LJIILJJIL;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.LIZ.LJIILJJIL = Observable.timer(1000L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32(this, 441));
                    return;
                }
            }
            if (!this.LIZ.LIZIZ() && C1644670sn8.LIZIZ() != null) {
                Disposable disposable2 = this.LIZ.LJIILL;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                C1638730sdY c1638730sdY2 = this.LIZ;
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                c1638730sdY2.LJIILL = ((InterfaceC1616790s4A) giftContextLIZIZ.u1.LIZ(giftContextLIZIZ, GiftContext.p2[67])).onEvent().subscribe(new AConsumerS119S0100000_32(this, 442));
            }
        }
    }

    @Override // X.InterfaceC1637740sbx
    public final void onExit() {
        C1638730sdY c1638730sdY = this.LIZ;
        AbstractC1638090scW abstractC1638090scW = c1638730sdY.LJ;
        if (abstractC1638090scW != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1638730sdY.LIZLLL, abstractC1638090scW);
            this.LIZ.LJ.LJIIIZ();
            C1638730sdY c1638730sdY2 = this.LIZ;
            c1638730sdY2.LJ = null;
            NormalGiftMessage normalGiftMessage = c1638730sdY2.LIZ;
            if (normalGiftMessage.f6519m > 1) {
                IGiftMessage iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
                long totalMoney = this.LIZ.LIZ.getTotalMoney();
                long totalCount = this.LIZ.LIZ.getTotalCount();
                NormalGiftMessage normalGiftMessage2 = this.LIZ.LIZ;
                C1645650soi.LJJIJIIJIL(iGiftMessageLJIILLIIL, totalMoney, totalCount, normalGiftMessage2.h, normalGiftMessage2, true);
            }
        }
        Disposable disposable = this.LIZ.LJIILJJIL;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LIZ.LJIILL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        boolean z = false;
        if (this.LIZ.LJIJJLI || C1644670sn8.LIZIZ() != null) {
            this.LIZ.LJIL = C1638690sdU.LIZ().LJIILIIL();
            C1638730sdY c1638730sdY3 = this.LIZ;
            if (c1638730sdY3.LJIL == c1638730sdY3.LJFF) {
                c1638730sdY3.LIZJ = false;
                c1638730sdY3.LIZIZ = true;
                InterfaceC1637940scH interfaceC1637940scH = c1638730sdY3.LJIIIZ;
                if (interfaceC1637940scH != null) {
                    interfaceC1637940scH.LIZ(c1638730sdY3.LIZ);
                    return;
                }
                return;
            }
        }
        C1638730sdY c1638730sdY4 = this.LIZ;
        NormalGiftMessage normalGiftMessage3 = c1638730sdY4.LIZ;
        if (normalGiftMessage3 != null && normalGiftMessage3.n > 0) {
            normalGiftMessage3.LJFF();
            C1638730sdY c1638730sdY5 = this.LIZ;
            if (C1637980scL.LIZJ() || this.LIZ.LIZLLL().booleanValue()) {
                z = true;
            }
            c1638730sdY5.LJI(z);
            return;
        }
        c1638730sdY4.LIZJ = false;
        c1638730sdY4.LIZIZ = true;
        InterfaceC1637940scH interfaceC1637940scH2 = c1638730sdY4.LJIIIZ;
        if (interfaceC1637940scH2 != null) {
            interfaceC1637940scH2.LIZ(normalGiftMessage3);
        }
        C1638730sdY c1638730sdY6 = this.LIZ;
        if (c1638730sdY6.LJIJ) {
            NormalGiftMessage normalGiftMessage4 = c1638730sdY6.LIZ;
            if (normalGiftMessage4 != null && normalGiftMessage4.v) {
                C1638020scP.LIZJ(normalGiftMessage4, c1638730sdY6.LJIILLIIL);
            } else {
                C1638020scP.LIZIZ(normalGiftMessage4, c1638730sdY6.LJIILLIIL);
            }
        }
    }

    public C1638740sdZ(C1638730sdY c1638730sdY) {
        this.LIZ = c1638730sdY;
    }
}
