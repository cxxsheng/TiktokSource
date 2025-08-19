package X;

import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979130bTg {
    public final C979110bTe LIZ;

    public C979130bTg(C979110bTe taskQueue) {
        Intrinsics.checkNotNullParameter(taskQueue, "taskQueue");
        this.LIZ = taskQueue;
    }

    public static boolean LIZIZ(InterfaceC979120bTf task, C979280bTv c979280bTv) {
        String str;
        Intrinsics.checkNotNullParameter(task, "task");
        if (c979280bTv != null) {
            str = c979280bTv.LIZ;
        } else {
            str = null;
        }
        List<String> listLJII = task.LJII();
        if (listLJII == null || listLJII.isEmpty() || Intrinsics.areEqual(str, "default")) {
            return true;
        }
        List<String> listLJII2 = task.LJII();
        if (listLJII2 == null || !CollectionsKt___CollectionsKt.contains(listLJII2, str)) {
            return false;
        }
        return true;
    }

    public final boolean LIZ(InterfaceC979120bTf<?> task, HashSet<String> taskTypeSet) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskTypeSet, "taskTypeSet");
        if (taskTypeSet.contains(task.taskType())) {
            this.LIZ.LIZIZ(task);
            return false;
        }
        taskTypeSet.add(task.taskType());
        return true;
    }
}
