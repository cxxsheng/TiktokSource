package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052270dNe {
    @JvmStatic
    public static C1052330dNk LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1052330dNk) ViewModelProviders.of(activity).get(C1052330dNk.class);
    }
}
