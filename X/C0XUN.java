package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUN, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUN {
    @JvmStatic
    public static C0XYV LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C0XYV) ViewModelProviders.of(activity).get(C0XYV.class);
    }
}
