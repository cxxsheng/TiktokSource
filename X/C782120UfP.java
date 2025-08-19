package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UfP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782120UfP {
    @JvmStatic
    public static C782130UfQ LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C782130UfQ) ViewModelProviders.of(activity).get(C782130UfQ.class);
    }
}
