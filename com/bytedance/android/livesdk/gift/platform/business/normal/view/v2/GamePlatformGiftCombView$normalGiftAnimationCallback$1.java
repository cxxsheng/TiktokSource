package com.bytedance.android.livesdk.gift.platform.business.normal.view.v2;

import X.C1638080scV;
import X.C1638100scX;
import X.C1638530sdE;
import X.C1638690sdU;
import X.InterfaceC1635130sXk;
import X.InterfaceC1637740sbx;
import X.InterfaceC1637790sc2;
import X.InterfaceC1637940scH;
import X.RunnableC1637720sbv;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class GamePlatformGiftCombView$normalGiftAnimationCallback$1 implements InterfaceC1635130sXk {
    public final /* synthetic */ GamePlatformGiftCombView LIZ;

    @Override // X.InterfaceC1635130sXk
    public final void LIZIZ() {
        InterfaceC1637740sbx interfaceC1637740sbx = this.LIZ.l;
        if (interfaceC1637740sbx != null) {
            interfaceC1637740sbx.onExit();
        }
    }

    @Override // X.InterfaceC1635130sXk
    public final void LIZJ() {
        InterfaceC1637940scH interfaceC1637940scH = this.LIZ.f6521m;
        if (interfaceC1637940scH != null) {
            interfaceC1637940scH.onPlay();
        }
    }

    @Override // X.InterfaceC1635130sXk
    public final void LJ() {
        InterfaceC1637940scH interfaceC1637940scH = this.LIZ.f6521m;
        if (interfaceC1637940scH != null) {
            interfaceC1637940scH.onPlay();
        }
    }

    public final void LJFF() {
        if (C1638690sdU.LIZ().l) {
            this.LIZ.i = true;
            ALogger.d("PauseAnim", "GamePlatformGiftCombView isExitAnimationDelay=true");
        } else {
            GamePlatformGiftCombView gamePlatformGiftCombView = this.LIZ;
            gamePlatformGiftCombView.getClass();
            TimonTransmit.android_view_View_post(gamePlatformGiftCombView, new RunnableC1637720sbv(gamePlatformGiftCombView));
        }
    }

    @Override // X.InterfaceC1635130sXk
    public final void LIZ() {
        if (C1638080scV.LIZIZ(this.LIZ.e) || !(this.LIZ.e instanceof C1638530sdE)) {
            GamePlatformGiftCombView gamePlatformGiftCombView = this.LIZ;
            if (gamePlatformGiftCombView.d && gamePlatformGiftCombView.LJIILJJIL(R.id.d8y) != null) {
                this.LIZ.LJIILJJIL(R.id.d8y).setVisibility(0);
                GamePlatformGiftCombView gamePlatformGiftCombView2 = this.LIZ;
                gamePlatformGiftCombView2.c = gamePlatformGiftCombView2.k.LIZ(gamePlatformGiftCombView2.LJIILJJIL(R.id.d8y), this);
                GamePlatformGiftCombView gamePlatformGiftCombView3 = this.LIZ;
                gamePlatformGiftCombView3.h = true;
                Animator animator = gamePlatformGiftCombView3.c;
                if (animator != null) {
                    animator.start();
                    return;
                }
                return;
            }
        }
        LIZLLL();
    }

    @Override // X.InterfaceC1635130sXk
    public final void LIZLLL() {
        int i;
        long j;
        GiftIconMaskView giftIconMaskView;
        Disposable disposable = this.LIZ.f;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.LIZ.getAutoExit()) {
            GamePlatformGiftCombView gamePlatformGiftCombView = this.LIZ;
            gamePlatformGiftCombView.f = Observable.timer(gamePlatformGiftCombView.b, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 388), 211));
        }
        GamePlatformGiftCombView gamePlatformGiftCombView2 = this.LIZ;
        NormalGiftMessage normalGiftMessage = gamePlatformGiftCombView2.e;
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
        InterfaceC1637790sc2 interfaceC1637790sc2 = gamePlatformGiftCombView2.j;
        if (interfaceC1637790sc2 instanceof C1638100scX) {
            interfaceC1637790sc2.getClass();
            if (C1638100scX.LJIIL(j3) >= 2 && (giftIconMaskView = (GiftIconMaskView) this.LIZ.LJIILJJIL(R.id.j0h)) != null) {
                giftIconMaskView.LIZIZ();
            }
        }
        GamePlatformGiftCombView gamePlatformGiftCombView3 = this.LIZ;
        gamePlatformGiftCombView3.h = false;
        InterfaceC1637740sbx interfaceC1637740sbx = gamePlatformGiftCombView3.l;
        if (interfaceC1637740sbx != null) {
            interfaceC1637740sbx.LIZ();
        }
    }

    public GamePlatformGiftCombView$normalGiftAnimationCallback$1(GamePlatformGiftCombView gamePlatformGiftCombView) {
        this.LIZ = gamePlatformGiftCombView;
    }
}
