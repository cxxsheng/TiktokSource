package X;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0hyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1229170hyy {
    public static C1229180hyz LIZ(Activity activity) {
        FragmentActivity fragmentActivity;
        if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
            return null;
        }
        return (C1229180hyz) ViewModelProviders.of(fragmentActivity).get(C1229180hyz.class);
    }

    public static C1229180hyz LIZIZ(Fragment fragment) {
        FragmentActivity activity;
        if (fragment != null && (activity = fragment.getActivity()) != null) {
            return (C1229180hyz) ViewModelProviders.of(activity).get(C1229180hyz.class);
        }
        return null;
    }
}
