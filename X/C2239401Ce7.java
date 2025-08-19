package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.im.sdk.components.common.priority.PriorityVisibleWrapper;

/* renamed from: X.1Ce7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2239401Ce7 {
    public static PriorityVisibleWrapper.WrapperPoolViewModel LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            Activity activityLJ = C1740710vI2.LJ();
            if (!(activityLJ instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activityLJ) == null) {
                return null;
            }
        }
        return (PriorityVisibleWrapper.WrapperPoolViewModel) C1754270vdu.LIZIZ().LJJJLZIJ(fragmentActivity, PriorityVisibleWrapper.WrapperPoolViewModel.class);
    }
}
