package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qj0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565230qj0 {
    public static C1565240qj1 LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(activity, null, true);
        if (viewModelProviderLIZIZ == null) {
            return null;
        }
        return (C1565240qj1) viewModelProviderLIZIZ.get(C1565240qj1.class);
    }
}
