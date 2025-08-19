package X;

import com.bytedance.android.ec.core.bullet.views.BulletUIContainerDialogFragment;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qIS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548770qIS {
    public static BulletUIContainerDialogFragment LIZ(String containerID) {
        Object next;
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Iterator<T> it = BulletUIContainerDialogFragment.dialogsStack.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((BulletUIContainerDialogFragment) next).containerID(), containerID)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (BulletUIContainerDialogFragment) next;
    }
}
