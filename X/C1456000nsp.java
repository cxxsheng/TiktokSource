package X;

import com.bytedance.android.live.broadcast.api.stable.TaskLevel;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0nsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1456000nsp {
    public static TaskLevel LIZ(int i) {
        TaskLevel taskLevel = TaskLevel.P0;
        if (i != taskLevel.getLevel()) {
            TaskLevel taskLevel2 = TaskLevel.P1;
            if (i != taskLevel2.getLevel()) {
                TaskLevel taskLevel3 = TaskLevel.P2;
                if (i != taskLevel3.getLevel()) {
                    TaskLevel taskLevel4 = TaskLevel.P3;
                    if (i != taskLevel4.getLevel()) {
                        return TaskLevel.P_UNKNOWN;
                    }
                    return taskLevel4;
                }
                return taskLevel3;
            }
            return taskLevel2;
        }
        return taskLevel;
    }

    public static List LIZIZ(int i) {
        List<TaskLevel> value = TaskLevel.levelAll$delegate.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj : value) {
            if (((TaskLevel) obj).getLevel() >= i) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
