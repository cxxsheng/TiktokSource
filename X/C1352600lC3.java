package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lC3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352600lC3 {
    public static C1354560lFD LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C1354560lFD) ViewModelProviders.of(fragment).get(C1354560lFD.class);
    }

    public static C1354560lFD LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1354560lFD) ViewModelProviders.of(activity).get(C1354560lFD.class);
    }
}
