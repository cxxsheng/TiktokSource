package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dHV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1048460dHV extends AbstractC1048450dHU<C1038870d22, C1038920d27<C1038870d22>> {
    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new C1038920d27(C1038870d22.LIZ);
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new C1039080d2N(C1038870d22.LIZ, viewModel);
    }
}
