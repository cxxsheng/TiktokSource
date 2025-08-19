package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0kyT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344180kyT {
    public static C19VF LIZ(Fragment fragment) {
        if (fragment == null || fragment.getActivity() == null) {
            return null;
        }
        return (C19VF) ViewModelProviders.of(fragment).get(C19VF.class);
    }
}
