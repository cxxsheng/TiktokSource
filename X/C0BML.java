package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BML, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BML {
    public static <T extends ViewModel> T LIZ(InterfaceC973680bKt interfaceC973680bKt, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (interfaceC973680bKt.getFragment().getActivity() != null) {
            return (T) ViewModelProviders.of(interfaceC973680bKt.getFragment()).get(clazz);
        }
        return null;
    }
}
