package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174990gZa {
    @JvmStatic
    public static C1175100gZl LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (C1175100gZl) ViewModelProviders.of(fragment).get(C1175100gZl.class);
        }
        return null;
    }
}
