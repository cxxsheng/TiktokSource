package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10GB, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10GB {
    public static final C2018807ol LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        FragmentActivity activity = fragment.getActivity();
        if (activity != null) {
            return LIZIZ(activity);
        }
        return null;
    }

    public static final C2018807ol LIZIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "<this>");
        return (C2018807ol) ViewModelProviders.of(fragmentActivity).get(C2018807ol.class);
    }
}
