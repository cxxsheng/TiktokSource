package X;

import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YVE, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YVE {
    public static final LinkedList<WeakReference<Fragment>> LIZ = new LinkedList<>();

    @JvmStatic
    public static final void LIZ(Fragment fragment) {
        Fragment fragment2;
        Fragment fragment3;
        WeakReference<Fragment> weakReference;
        if (fragment == null) {
            return;
        }
        LinkedList<WeakReference<Fragment>> linkedList = LIZ;
        WeakReference<Fragment> weakReferencePeekLast = linkedList.peekLast();
        if (weakReferencePeekLast != null) {
            fragment2 = weakReferencePeekLast.get();
        } else {
            fragment2 = null;
        }
        if (Intrinsics.areEqual(fragment2, fragment)) {
            linkedList.pollLast();
            return;
        }
        int size = linkedList.size();
        for (int i = 0; i < size; i++) {
            LinkedList<WeakReference<Fragment>> linkedList2 = LIZ;
            if (linkedList2 != null && (weakReference = linkedList2.get(i)) != null) {
                fragment3 = weakReference.get();
            } else {
                fragment3 = null;
            }
            if (Intrinsics.areEqual(fragment, fragment3)) {
                if (linkedList2 == null) {
                    return;
                }
                linkedList2.remove(i);
                return;
            }
        }
    }
}
