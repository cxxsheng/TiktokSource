package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0LYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C549080LYp {
    public static final ViewModelProvider LIZIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null && !fragmentActivity.isDestroyed() && !fragmentActivity.isFinishing()) {
            return ViewModelProviders.of(fragmentActivity);
        }
        return null;
    }

    public static final ViewModelProvider LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isRemoving() && !fragment.isDetached() && fragment.isAdded() && fragment.getActivity() != null) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null && activity.isDestroyed()) {
                return null;
            }
            FragmentActivity activity2 = fragment.getActivity();
            if (activity2 != null && activity2.isFinishing()) {
                return null;
            }
            return ViewModelProviders.of(fragment);
        }
        return null;
    }
}
