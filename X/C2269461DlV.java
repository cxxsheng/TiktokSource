package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DlV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269461DlV {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static ViewModel LIZ(FragmentActivity activity, Class modelClass) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        boolean z = activity instanceof InterfaceC2269471DlW;
        if (z) {
            ((InterfaceC2269471DlW) activity).L3();
        }
        ViewModel viewModel = ViewModelProviders.of(activity).get((Class<ViewModel>) modelClass);
        if (z) {
            ((InterfaceC2269471DlW) activity).x0();
        }
        return viewModel;
    }
}
