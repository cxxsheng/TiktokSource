package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V21, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V21 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(BaseAccountFlowFragment fragment, Step targetStep) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(targetStep, "targetStep");
        FragmentManager fragmentManager = fragment.getFragmentManager();
        if (fragmentManager != null && fragmentManager.findFragmentByTag(String.valueOf(targetStep.getValue())) != null) {
            FragmentManager fragmentManager2 = fragment.getFragmentManager();
            if (fragmentManager2 != null) {
                fragmentManager2.popBackStack(String.valueOf(targetStep.getValue()), 0);
                return;
            }
            return;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        activity.onBackPressed();
    }

    public static boolean LIZIZ(BaseAccountFlowFragment fragment, Step targetStep) {
        Fragment fragmentFindFragmentByTag;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(targetStep, "targetStep");
        FragmentManager fragmentManager = fragment.getFragmentManager();
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag(String.valueOf(targetStep.getValue()));
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (fragmentFindFragmentByTag == null) {
            return false;
        }
        FragmentManager fragmentManager2 = fragment.getFragmentManager();
        if (fragmentManager2 != null) {
            fragmentManager2.popBackStack(String.valueOf(targetStep.getValue()), 0);
            return true;
        }
        return true;
    }
}
