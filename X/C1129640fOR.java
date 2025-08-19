package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fOR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1129640fOR extends AbsBlockComponent<AbstractC1130440fPj> implements InterfaceC1131950fSA {
    public final long c;
    public C1132320fSl d;
    public boolean e;
    public C1132190fSY f;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "ad_coins_task_manager";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return null;
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.NONE;
    }

    @Override // X.InterfaceC1131950fSA
    public final long LJZL() {
        return this.c;
    }

    @Override // X.AbstractC1133610fUq
    public final void LLJJJIL() {
        LLILZLL();
    }

    @Override // X.InterfaceC1131950fSA
    public final boolean LLF() {
        C1132190fSY c1132190fSY = this.f;
        if (c1132190fSY != null) {
            return Intrinsics.areEqual(c1132190fSY.LJ(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.InterfaceC1131950fSA
    public final void LLILZLL() {
        InterfaceC1126510fJO interfaceC1126510fJOLLIFFJFJJ;
        View view;
        if (this.e && (interfaceC1126510fJOLLIFFJFJJ = LLIFFJFJJ(ActivityStack.getTopActivity())) != null && (view = interfaceC1126510fJOLLIFFJFJJ.getView()) != null && view.getVisibility() == 0 && !(interfaceC1126510fJOLLIFFJFJJ.getView().getContext() instanceof InterfaceC1135470fXq) && !(interfaceC1126510fJOLLIFFJFJJ.getView().getContext() instanceof InterfaceC1129310fNu)) {
            this.e = false;
            List<InterfaceC1125270fHO> listLIZLLL = this.a.LIZLLL();
            if (listLIZLLL != null) {
                for (InterfaceC1125270fHO interfaceC1125270fHO : listLIZLLL) {
                    if ((interfaceC1125270fHO instanceof InterfaceC1127290fKe) && !Intrinsics.areEqual(interfaceC1125270fHO, this)) {
                        ((InterfaceC1127290fKe) interfaceC1125270fHO).LIZLLL(this.d);
                    }
                }
            }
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
        this.f = c1132190fSYLIZ;
    }

    @Override // X.InterfaceC1127290fKe
    public final void LIZLLL(C1132320fSl c1132320fSl) {
        C1132190fSY c1132190fSYLIZ;
        this.d = c1132320fSl;
        if (c1132320fSl != null) {
            c1132190fSYLIZ = c1132320fSl.LIZ();
        } else {
            c1132190fSYLIZ = null;
        }
        this.f = c1132190fSYLIZ;
        this.e = true;
        LLILZLL();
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
            this.f = c1132190fSYLIZ;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1129640fOR(C1126400fJD ctx) {
        IVideoPendant iVideoPendantLIZIZ;
        C1129430fO6 pendantPipelineConfig;
        InterfaceC1129440fO7 interfaceC1129440fO7;
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.c = C1114080ezL.LIZ();
        InterfaceC1102320egN interfaceC1102320egN = new InterfaceC1102320egN() { // from class: X.0fOS
            @Override // X.InterfaceC1102320egN
            public final void fX0() {
            }

            @Override // X.InterfaceC1102320egN
            public final void uT() {
            }

            @Override // X.InterfaceC1102320egN
            public final void onProgressUpdate(float f) {
                this.a.LLILZLL();
            }
        };
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null && (pendantPipelineConfig = iVideoPendantLIZIZ.getPendantPipelineConfig()) != null && (interfaceC1129440fO7 = pendantPipelineConfig.LIZJ) != null) {
            interfaceC1129440fO7.LJIILJJIL(interfaceC1102320egN);
        }
    }
}
