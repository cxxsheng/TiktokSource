package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;

/* renamed from: X.16Td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20821816Td {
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
