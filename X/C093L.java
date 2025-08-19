package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.093L, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C093L {
    public static final void LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            C092D.LIZ(activity).getClass();
        }
    }
}
