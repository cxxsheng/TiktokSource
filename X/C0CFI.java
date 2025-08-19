package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CFI, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CFI {
    public static Fragment LIZ(FragmentActivity fragmentActivity) {
        Object obj = null;
        if (!(fragmentActivity instanceof FragmentActivity)) {
            return null;
        }
        List<Fragment> fragments = fragmentActivity.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Fragment fragment = (Fragment) next;
            if (fragment.isAdded() && fragment.isVisible()) {
                obj = next;
                break;
            }
        }
        return (Fragment) obj;
    }
}
