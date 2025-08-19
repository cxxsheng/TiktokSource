package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.dito.core.DitoFragment;

/* renamed from: X.16Tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20821716Tc {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(DitoFragment ditoFragment) {
        FragmentActivity activity;
        if (ditoFragment != null) {
            if (ditoFragment.isDetached() || ditoFragment.isRemoving() || ((activity = ditoFragment.getActivity()) != null && activity.isDestroyed())) {
                return true;
            }
            FragmentActivity activity2 = ditoFragment.getActivity();
            if (activity2 != null && activity2.isFinishing()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
