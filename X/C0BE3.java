package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0BE3, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BE3 {
    public static C1036530cyG LIZ(Fragment fragment) {
        if (fragment == null || fragment.getActivity() == null) {
            return null;
        }
        return (C1036530cyG) ViewModelProviders.of(fragment).get(C1036530cyG.class);
    }
}
