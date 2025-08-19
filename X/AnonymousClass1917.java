package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1917, reason: invalid class name */
/* loaded from: classes40.dex */
public final class AnonymousClass1917 {
    public static AnonymousClass1918 LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(activity, null, true);
        if (viewModelProviderLIZIZ == null) {
            return null;
        }
        return (AnonymousClass1918) viewModelProviderLIZIZ.get(AnonymousClass1918.class);
    }
}
