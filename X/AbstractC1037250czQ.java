package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0czQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1037250czQ extends AbstractC1038750d1q<C1038870d22, C1038850d20> {
    @Override // X.AbstractC1038750d1q
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public C1038850d20 LJ() {
        return new C1038850d20();
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1038850d20 viewModel = (C1038850d20) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new C1037240czP(viewModel);
    }
}
