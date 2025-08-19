package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ug_common.lottie.RemoteLottieView;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant_base.normalize.block.LongVideoLottieGuideBlock;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fVG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133870fVG extends AbsBlockComponent<LongVideoLottieGuideBlock> implements InterfaceC1133280fUJ {
    public float c;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "long_video_lottie_guide";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.MAIN_BODY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1133870fVG(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.c = 1.0f;
    }

    @Override // X.InterfaceC1133280fUJ
    public final void LJIIJJI(float f) {
        this.c = f;
        List<LongVideoLottieGuideBlock> listLLLLLIL = LLLLLIL();
        if (listLLLLLIL != null) {
            for (LongVideoLottieGuideBlock longVideoLottieGuideBlock : listLLLLLIL) {
                if (f != longVideoLottieGuideBlock.h) {
                    longVideoLottieGuideBlock.h = f;
                    longVideoLottieGuideBlock.LJJLIIJ();
                }
            }
        }
    }

    @Override // X.InterfaceC1133280fUJ
    public final void LJIJJ(C1133220fUD c1133220fUD) {
        if (c1133220fUD != null) {
            LLLLL(true);
            List<LongVideoLottieGuideBlock> listLLLLLIL = LLLLLIL();
            if (listLLLLLIL != null) {
                Iterator<T> it = listLLLLLIL.iterator();
                while (it.hasNext()) {
                    ((LongVideoLottieGuideBlock) it.next()).LJIJJ(c1133220fUD);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        LongVideoLottieGuideBlock longVideoLottieGuideBlock = new LongVideoLottieGuideBlock(pendant, bContext);
        float f = this.c;
        if (f != longVideoLottieGuideBlock.h) {
            longVideoLottieGuideBlock.h = f;
            longVideoLottieGuideBlock.LJJLIIJ();
        }
        return longVideoLottieGuideBlock;
    }

    @Override // X.InterfaceC1133280fUJ
    public final void LJIJ(boolean z, boolean z2) {
        LongVideoLottieGuideBlock longVideoLottieGuideBlockLLLLL = LLLLL(false);
        List<LongVideoLottieGuideBlock> listLLLLLIL = LLLLLIL();
        if (listLLLLLIL != null) {
            for (LongVideoLottieGuideBlock longVideoLottieGuideBlock : listLLLLLIL) {
                Intrinsics.areEqual(longVideoLottieGuideBlock, longVideoLottieGuideBlockLLLLL);
                View view = longVideoLottieGuideBlock.c;
                if (view != null && view.getVisibility() == 0) {
                    View view2 = longVideoLottieGuideBlock.c;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    RemoteLottieView remoteLottieView = longVideoLottieGuideBlock.d;
                    if (remoteLottieView != null) {
                        remoteLottieView.clearAnimation();
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1133280fUJ
    public final void LJIILLIIL(boolean z, C1132930fTk c1132930fTk, C1133020fTt c1133020fTt) {
        LLLLL(true);
        List<LongVideoLottieGuideBlock> listLLLLLIL = LLLLLIL();
        if (listLLLLLIL != null) {
            Iterator<T> it = listLLLLLIL.iterator();
            while (it.hasNext()) {
                ((LongVideoLottieGuideBlock) it.next()).LJIILLIIL(true, c1132930fTk, c1133020fTt);
            }
        }
    }
}
