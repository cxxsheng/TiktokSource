package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782110UfO {
    @JvmStatic
    public static C782150UfS LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C782150UfS) ViewModelProviders.of(activity).get(C782150UfS.class);
    }
}
