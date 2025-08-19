package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1037980d0b {
    @JvmStatic
    public static C1043750d9u LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C1043750d9u) ViewModelProviders.of(fragment).get(C1043750d9u.class);
    }

    @JvmStatic
    public static C1043750d9u LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1043750d9u) ViewModelProviders.of(activity).get(C1043750d9u.class);
    }
}
