package X;

import android.view.ViewGroup;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant_base.ad_coins_task.AdCoinsTaskApplog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fSQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132110fSQ extends AbsBlockComponent<C1132120fSR> implements InterfaceC1132170fSW {
    public C1132190fSY c;
    public boolean d;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "ad_feed_vv_highlight";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.LOADING_ICON;
    }

    @Override // X.InterfaceC1132170fSW
    public final boolean LLIIIJ() {
        return this.d;
    }

    @Override // X.InterfaceC1132170fSW
    public final void LLD() {
        LottieAnimationView lottieAnimationView;
        C1132190fSY c1132190fSY = this.c;
        if (c1132190fSY != null && Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE)) {
            if (this.d) {
                AdCoinsTaskApplog.LIZ(AdCoinsTaskApplog.BarType.CAPSULE);
            }
            this.d = false;
            C1132120fSR c1132120fSRLLLLL = LLLLL(false);
            if (c1132120fSRLLLLL != null && (lottieAnimationView = c1132120fSRLLLLL.c) != null) {
                lottieAnimationView.cancelAnimation();
                lottieAnimationView.setVisibility(8);
            }
            InterfaceC1132430fSw interfaceC1132430fSw = (InterfaceC1132430fSw) GoldPendantService.INSTANCE.query(InterfaceC1132430fSw.class);
            if (interfaceC1132430fSw != null) {
                interfaceC1132430fSw.LLIIIL(1.0f);
            }
        }
    }

    @Override // X.InterfaceC1132170fSW
    public final void LLJJLIIIJLLLLLLLZ() {
        float fFloatValue;
        C778710UZu c778710UZuLIZ;
        Float fLIZ;
        LottieAnimationView lottieAnimationView;
        C1132190fSY c1132190fSY = this.c;
        if (c1132190fSY != null && Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE)) {
            this.d = true;
            C1132120fSR c1132120fSRLLLLL = LLLLL(true);
            if (c1132120fSRLLLLL != null && (lottieAnimationView = c1132120fSRLLLLL.c) != null) {
                lottieAnimationView.setAnimation("ad_coins_ad_vv_highlight.json");
                lottieAnimationView.setImageAssetsFolder("ad_coins_ad_vv_highlight");
                lottieAnimationView.setRepeatCount(-1);
                lottieAnimationView.setRepeatMode(1);
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.playAnimation();
            }
            C1132190fSY c1132190fSY2 = this.c;
            if (c1132190fSY2 != null && (c778710UZuLIZ = c1132190fSY2.LIZ()) != null && (fLIZ = c778710UZuLIZ.LIZ()) != null) {
                fFloatValue = fLIZ.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            InterfaceC1132430fSw interfaceC1132430fSw = (InterfaceC1132430fSw) GoldPendantService.INSTANCE.query(InterfaceC1132430fSw.class);
            if (interfaceC1132430fSw != null) {
                interfaceC1132430fSw.LLIIIL(fFloatValue);
            }
            AdCoinsTaskApplog.LIZ(AdCoinsTaskApplog.BarType.SPEED);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132110fSQ(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // X.InterfaceC1127290fKe
    public final void LIZLLL(C1132320fSl c1132320fSl) {
        C1132190fSY c1132190fSYLIZ;
        if (c1132320fSl != null) {
            c1132190fSYLIZ = c1132320fSl.LIZ();
        } else {
            c1132190fSYLIZ = null;
        }
        this.c = c1132190fSYLIZ;
        if (c1132190fSYLIZ == null || !Intrinsics.areEqual(c1132190fSYLIZ.LJ(), Boolean.TRUE)) {
            LLD();
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        C1132190fSY c1132190fSYLIZ;
        if (c1133650fUu != null) {
            c1132190fSYLIZ = c1133650fUu.LIZ();
        } else {
            c1132190fSYLIZ = null;
        }
        this.c = c1132190fSYLIZ;
        if (c1132190fSYLIZ == null || !Intrinsics.areEqual(c1132190fSYLIZ.LJ(), Boolean.TRUE)) {
            LLD();
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LJLLJ(C1133640fUt c1133640fUt) {
        C1132190fSY c1132190fSYLIZ;
        C1134430fWA.LIZ.getClass();
        if (!C1134430fWA.LJIILLIIL.get()) {
            if (c1133640fUt != null) {
                c1132190fSYLIZ = c1133640fUt.LIZ();
            } else {
                c1132190fSYLIZ = null;
            }
            this.c = c1132190fSYLIZ;
            if (c1132190fSYLIZ == null || !Intrinsics.areEqual(c1132190fSYLIZ.LJ(), Boolean.TRUE)) {
                LLD();
            }
        }
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return new C1132120fSR(pendant, bContext);
    }
}
