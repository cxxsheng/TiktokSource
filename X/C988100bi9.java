package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bi9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C988100bi9 {
    @JvmStatic
    public static C988110biA LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() != null) {
            return (C988110biA) ViewModelProviders.of(fragment).get("nearby_c2_fragment_state_vm", C988110biA.class);
        }
        return null;
    }
}
