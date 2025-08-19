package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08GA, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08GA {
    public static C1023480cdD LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || !(!activity.isDestroyed())) {
            activity = null;
        }
        if (!fragment.isAdded() || fragment.isDetached() || activity == null) {
            return null;
        }
        return (C1023480cdD) ViewModelProviders.of(fragment).get(C1023480cdD.class);
    }
}
