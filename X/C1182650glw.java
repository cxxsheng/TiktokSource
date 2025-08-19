package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0glw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182650glw {
    @JvmStatic
    public static C1188020gub LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (C1188020gub) ViewModelProviders.of(fragment).get(C1188020gub.class);
        }
        return null;
    }
}
