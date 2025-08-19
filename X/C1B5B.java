package X;

import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B5B, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B5B {
    public static final <A extends QStateViewModel<B>, B extends InterfaceC374080Eep> B LIZ(QStateViewModel<B> qStateViewModel) {
        Intrinsics.checkNotNullParameter(qStateViewModel, "<this>");
        return (B) qStateViewModel.al1();
    }

    public static final void LIZIZ(QStateViewModel viewModel1, Function1 block) {
        Intrinsics.checkNotNullParameter(viewModel1, "viewModel1");
        Intrinsics.checkNotNullParameter(block, "block");
        block.invoke(viewModel1.al1());
    }
}
