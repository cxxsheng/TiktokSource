package X;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842540Wuf {
    public static final FragmentActivity LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            return LIZ(baseContext);
        }
        return null;
    }

    public static final FragmentActivity LIZIZ(Fragment fragment) {
        if (fragment == null || fragment.getActivity() == null || fragment.isRemoving() || fragment.isDetached() || !fragment.isAdded()) {
            return null;
        }
        return fragment.getActivity();
    }

    public static final Fragment LIZJ(Class fragmentClass, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(fragmentClass, "fragmentClass");
        if (!fragment.isAdded()) {
            return null;
        }
        List<Fragment> fragments = fragment.getChildFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        if (fragments.isEmpty()) {
            return null;
        }
        for (Fragment fragment2 : fragments) {
            if (fragmentClass.isInstance(fragment2)) {
                if (fragment2 == null) {
                    return null;
                }
                return fragment2;
            }
            Intrinsics.checkNotNull(fragment2);
            Fragment fragmentLIZJ = LIZJ(fragmentClass, fragment2);
            if (fragmentLIZJ != null && (Intrinsics.areEqual(fragmentLIZJ.getClass(), fragmentClass) || fragmentClass.isAssignableFrom(fragmentLIZJ.getClass()))) {
                return fragmentLIZJ;
            }
        }
        return null;
    }
}
