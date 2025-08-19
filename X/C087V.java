package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.087V, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087V {
    public static C087U LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C087U) ViewModelProviders.of(fragmentActivity).get(C087U.class);
    }
}
