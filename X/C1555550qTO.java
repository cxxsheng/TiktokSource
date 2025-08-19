package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qTO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555550qTO {
    public static final boolean LIZ(AbstractC1506330pC0 abstractC1506330pC0) {
        Intrinsics.checkNotNullParameter(abstractC1506330pC0, "<this>");
        C1567870qnG c1567870qnG = (C1567870qnG) abstractC1506330pC0.getContextProviderFactory().provideInstance(C1567870qnG.class);
        if (c1567870qnG == null || !c1567870qnG.LIZ()) {
            return false;
        }
        return true;
    }

    public static final <T extends ViewModel> T LIZIZ(AbstractC1506330pC0 abstractC1506330pC0, Class<T> modelClass) {
        Fragment fragmentLIZLLL;
        ViewModelProvider viewModelProviderLIZ;
        Intrinsics.checkNotNullParameter(abstractC1506330pC0, "<this>");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        C1569040qp9 c1569040qp9 = (C1569040qp9) abstractC1506330pC0.getContextProviderFactory().provideInstance(C1569040qp9.class);
        if (c1569040qp9 == null || (fragmentLIZLLL = c1569040qp9.LIZLLL()) == null || (viewModelProviderLIZ = C951690alQ.LIZ(fragmentLIZLLL, null, true)) == null) {
            return null;
        }
        return (T) viewModelProviderLIZ.get(modelClass);
    }
}
