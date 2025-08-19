package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131810fRw extends AbsBlockComponent<C1131840fRz> implements InterfaceC1131920fS7 {
    public boolean c;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "progress_component";
    }

    @Override // X.InterfaceC1131920fS7
    public final boolean LJJJJLI() {
        return this.c;
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.MAIN_BODY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1131810fRw(C1126400fJD ctx) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.c = true;
    }

    @Override // X.InterfaceC1131920fS7
    public final void updateProgress(float f) {
        int i;
        C1131840fRz c1131840fRzLLLLL = LLLLL(true);
        if (c1131840fRzLLLLL != null) {
            boolean z = this.c;
            View view = c1131840fRzLLLLL.c;
            if (view != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
            }
        }
    }

    @Override // X.InterfaceC1131920fS7
    public final void LLLLIL(boolean z) {
        int i;
        this.c = z;
        LLLLL(true);
        List<C1131840fRz> listLLLLLIL = LLLLLIL();
        if (listLLLLLIL != null) {
            Iterator<T> it = listLLLLLIL.iterator();
            while (it.hasNext()) {
                View view = ((C1131840fRz) it.next()).c;
                if (view != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 8;
                    }
                    view.setVisibility(i);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return new C1131840fRz(pendant, bContext);
    }
}
