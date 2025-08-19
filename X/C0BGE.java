package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.socialnotice.view.fragment.InteractiveNoticePageFragmentPad;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BGE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BGE {
    public static final /* synthetic */ int LIZ = 0;

    public static Fragment LIZIZ(Fragment fragment) {
        if (fragment instanceof InteractiveNoticePageFragmentPad) {
            return fragment;
        }
        List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment2 : fragments) {
            Intrinsics.checkNotNull(fragment2);
            Fragment fragmentLIZIZ = LIZIZ(fragment2);
            if (fragmentLIZIZ != null) {
                return fragmentLIZIZ;
            }
        }
        return null;
    }

    public static ViewModel LIZ(FragmentActivity activity, Class clazz) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        List<Fragment> fragments = activity.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            Intrinsics.checkNotNull(fragment);
            Fragment fragmentLIZIZ = LIZIZ(fragment);
            if (fragmentLIZIZ != null) {
                return ViewModelProviders.of(fragmentLIZIZ).get(clazz);
            }
        }
        return null;
    }
}
