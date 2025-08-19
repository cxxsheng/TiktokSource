package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;

/* renamed from: X.1BnH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219601BnH {
    public static final FragmentManager LIZ(Fragment fragment) {
        FragmentManager childFragmentManager;
        Fragment parentFragment = fragment.getParentFragment();
        if (parentFragment == null || (childFragmentManager = parentFragment.getChildFragmentManager()) == null) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null) {
                return activity.getSupportFragmentManager();
            }
            return null;
        }
        return childFragmentManager;
    }
}
