package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d2Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1039200d2Z extends AbstractC1038750d1q<C1038870d22, C1044490dB6> {
    public final Fragment LJ;
    public final FragmentActivity LJFF;

    @Override // X.AbstractC1038750d1q
    public final StateViewModel LJ() {
        return new C1044490dB6(this.LJFF, this.LJ);
    }

    @Override // X.AbstractC1038750d1q
    public final UIModule LIZLLL(StateViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        return new C1038650d1g(viewModel);
    }

    public C1039200d2Z(FragmentActivity activity, Fragment fragment) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJ = fragment;
        this.LJFF = activity;
    }
}
