package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302850jto {
    public static View LIZ(FragmentActivity activity) {
        Object next;
        Intrinsics.checkNotNullParameter(activity, "activity");
        List<Fragment> fragments = activity.getSupportFragmentManager().getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        Iterator<T> it = fragments.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!Intrinsics.areEqual(((Fragment) next).getTag(), "multi_screen_dialog")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Fragment fragment = (Fragment) next;
        if (fragment == null) {
            return null;
        }
        return fragment.getView();
    }
}
