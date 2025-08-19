package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.055O, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C055O {
    public static C055P LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || activity.getApplication() == null) {
            return null;
        }
        return (C055P) ViewModelProviders.of(fragment).get(C055P.class);
    }
}
