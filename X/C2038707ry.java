package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2038707ry {
    @JvmStatic
    public static C884870Ygk LIZ(Fragment fragment) {
        if (fragment != null && fragment.getActivity() != null && !fragment.isDetached()) {
            FragmentActivity activity = fragment.getActivity();
            if (activity != null && activity.isFinishing()) {
                return null;
            }
            return (C884870Ygk) ViewModelProviders.of(fragment).get(C884870Ygk.class);
        }
        return null;
    }
}
