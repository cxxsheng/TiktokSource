package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05lY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1489305lY {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(FragmentManager fragmentManager) {
        List<Fragment> fragments = fragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        if (!(fragments instanceof Collection) || !fragments.isEmpty()) {
            for (Fragment fragment : fragments) {
                if (!(fragment instanceof DialogFragment) || !fragment.isVisible()) {
                    FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                    if (LIZ(childFragmentManager)) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }
}
