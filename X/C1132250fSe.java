package X;

import Y.AContinuationS188S0300000_25;
import android.view.ViewGroup;
import bolts.Task;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132250fSe extends AbsBlockComponent<C1136730fZs> implements InterfaceC1131940fS9 {
    public Function0<Unit> c;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "ad_coins_task_guide";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.MAIN_BODY;
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJJIL() {
        Function0<Unit> function0 = this.c;
        if (function0 != null) {
            function0.invoke();
            this.c = null;
        }
    }

    @Override // X.InterfaceC1131940fS9
    public final void LJLIL() {
        LottieAnimationView lottieAnimationView;
        LottieAnimationView lottieAnimationView2;
        C1136730fZs c1136730fZsLLLLL = LLLLL(false);
        if (c1136730fZsLLLLL != null && (lottieAnimationView = c1136730fZsLLLLL.d) != null && lottieAnimationView.isAnimating() && (lottieAnimationView2 = c1136730fZsLLLLL.d) != null) {
            lottieAnimationView2.cancelAnimation();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132250fSe(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    @Override // X.InterfaceC1127290fKe
    public final void LIZLLL(C1132320fSl c1132320fSl) {
        C1132190fSY c1132190fSYLIZ;
        C1132990fTq c1132990fTqLIZIZ = null;
        if (c1132320fSl != null) {
            c1132190fSYLIZ = c1132320fSl.LIZ();
            c1132990fTqLIZIZ = c1132320fSl.LIZIZ();
        } else {
            c1132190fSYLIZ = null;
        }
        LLLLLL(c1132990fTqLIZIZ, c1132190fSYLIZ);
    }

    @Override // X.AbstractC1133610fUq
    public final void LJLLJ(C1133640fUt c1133640fUt) {
        C1132190fSY c1132190fSYLIZ;
        C1134430fWA.LIZ.getClass();
        if (!C1134430fWA.LJIILLIIL.get()) {
            C1132990fTq c1132990fTqLJIILIIL = null;
            if (c1133640fUt != null) {
                c1132190fSYLIZ = c1133640fUt.LIZ();
                c1132990fTqLJIILIIL = c1133640fUt.LJIILIIL();
            } else {
                c1132190fSYLIZ = null;
            }
            LLLLLL(c1132990fTqLJIILIIL, c1132190fSYLIZ);
        }
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJIII(C1133650fUu c1133650fUu) {
        C1132190fSY c1132190fSYLIZ;
        if (c1133650fUu != null && (c1132190fSYLIZ = c1133650fUu.LIZ()) != null && Intrinsics.areEqual(c1132190fSYLIZ.LJ(), Boolean.TRUE) && Intrinsics.areEqual(c1132190fSYLIZ.LIZLLL(), Boolean.TRUE)) {
            Task.delay(1000L).continueWith(new AContinuationS188S0300000_25(this, c1132190fSYLIZ, c1133650fUu, 0), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return new C1136730fZs(pendant, bContext);
    }

    public final void LLLLLL(C1132990fTq c1132990fTq, C1132190fSY c1132190fSY) {
        if (c1132190fSY != null && Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE) && Intrinsics.areEqual(c1132190fSY.LIZLLL(), Boolean.TRUE)) {
            IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
            if (iVideoPendantLIZIZ != null) {
                iVideoPendantLIZIZ.tryHideArrowAndShowPendant();
            }
            ALambdaS550S0200000_25 aLambdaS550S0200000_25 = new ALambdaS550S0200000_25(this, c1132990fTq, 87);
            C1136730fZs c1136730fZsLLLLL = LLLLL(true);
            if (c1136730fZsLLLLL == null) {
                aLambdaS550S0200000_25.invoke();
            } else {
                Task.delay(1000L).continueWith(new AContinuationS188S0300000_25(this, c1136730fZsLLLLL, aLambdaS550S0200000_25, 1), Task.UI_THREAD_EXECUTOR);
            }
        }
    }
}
