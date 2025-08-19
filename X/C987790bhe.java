package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bhe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987790bhe {
    @JvmStatic
    public static C988560bit LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() != null) {
            return (C988560bit) ViewModelProviders.of(fragment).get("nearby_session_vm", C988560bit.class);
        }
        return null;
    }
}
