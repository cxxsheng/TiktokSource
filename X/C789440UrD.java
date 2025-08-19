package X;

import android.os.Build;
import com.bytedance.android.anniex.scene.handler.idle.TaskStatus;
import com.bytedance.android.anniex.scene.handler.idle.TaskType;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789440UrD {
    public static final C789440UrD LIZ = new C789440UrD();
    public static final Map<String, Long> LIZIZ = new ConcurrentHashMap();

    static {
        if (Build.VERSION.SDK_INT >= 26) {
            C789530UrM c789530UrM = C789530UrM.LIZ;
            TaskType type = TaskType.NEXT_THRESHOLD_PREDICT;
            InterfaceC789460UrF interfaceC789460UrF = new InterfaceC789460UrF() { // from class: X.0UrC
                @Override // X.InterfaceC789460UrF
                public final void LIZ(TaskType taskType, String taskId, String str, String str2, TaskStatus status) {
                    Intrinsics.checkNotNullParameter(taskType, "taskType");
                    Intrinsics.checkNotNullParameter(taskId, "taskId");
                    Intrinsics.checkNotNullParameter(status, "status");
                    int i = C789450UrE.LIZ[status.ordinal()];
                    if ((i != 1 && i != 2 && i != 3) || str == null) {
                        return;
                    }
                    synchronized (C789440UrD.LIZ) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (Intrinsics.areEqual(str2, "view_pre_create")) {
                            ((ConcurrentHashMap) C789440UrD.LIZIZ).put(str, Long.valueOf(jCurrentTimeMillis));
                        }
                    }
                }
            };
            Intrinsics.checkNotNullParameter(type, "type");
            C789530UrM.LJII.computeIfAbsent(type, new Function() { // from class: X.0IXl
                @Override // java.util.function.Function
                public final Object apply(Object it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return new ArrayList();
                }
            }).add(interfaceC789460UrF);
        }
    }
}
