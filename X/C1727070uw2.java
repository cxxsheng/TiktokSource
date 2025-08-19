package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uw2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727070uw2 {
    @JvmStatic
    public static void LIZ(Fragment fragment, String key, Object instance) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(instance, "instance");
        if (fragment.getActivity() != null) {
            ((C1727080uw3) ViewModelProviders.of(fragment).get(C1727080uw3.class)).al1(key, instance);
        }
    }
}
