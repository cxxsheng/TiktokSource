package X;

import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053470dPa extends AbstractC1038750d1q<C1038870d22, C1038920d27<C1038870d22>> {
    public final C1055690dTA LJ;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new C1038920d27(C1038870d22.LIZ);
    }

    public C1053470dPa(C1055690dTA inputContext) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LJ = inputContext;
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel stateViewModel) {
        C1038920d27 viewModel = (C1038920d27) stateViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new C1064070dgg(this.LJ, viewModel);
    }
}
