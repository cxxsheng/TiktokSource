package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0jtb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302720jtb {
    public static C1302730jtc LIZ(Fragment fragment) {
        if (fragment == null || fragment.getActivity() == null || !fragment.isAdded()) {
            return null;
        }
        return (C1302730jtc) ViewModelProviders.of(fragment).get(C1302730jtc.class);
    }
}
