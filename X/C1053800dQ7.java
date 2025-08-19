package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dQ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053800dQ7 {
    @JvmStatic
    public static C1053820dQ9 LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1053820dQ9) ViewModelProviders.of(activity).get(C1053820dQ9.class);
    }
}
