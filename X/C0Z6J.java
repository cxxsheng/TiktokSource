package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z6J, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z6J {
    @JvmStatic
    public static C0Z90 LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C0Z90) ViewModelProviders.of(activity).get(C0Z90.class);
    }
}
