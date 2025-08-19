package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782090UfM {
    @JvmStatic
    public static C782360Ufn LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C782360Ufn) ViewModelProviders.of(activity).get(C782360Ufn.class);
    }
}
