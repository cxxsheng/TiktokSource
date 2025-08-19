package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AuB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281680AuB {
    public static List LIZ(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        List<Fragment> fragments = fragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        if (fragments.isEmpty()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int size = fragments.size() - 1;
        if (size < 0) {
            return arrayList;
        }
        while (true) {
            int i = size - 1;
            Fragment fragment = fragments.get(size);
            if (fragment != null) {
                arrayList.add(fragment);
            }
            if (i < 0) {
                return arrayList;
            }
            size = i;
        }
    }
}
