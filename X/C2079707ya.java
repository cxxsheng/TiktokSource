package X;

import com.bytedance.android.ec.store.utils.taskmanager.TaskPriority;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.07ya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2079707ya {
    public final Map<Integer, List<Function0<Unit>>> LIZ = new LinkedHashMap();
    public TaskPriority LIZIZ = TaskPriority.RIGHT_NOW;

    public final void LIZ() {
        TaskPriority taskPriority = this.LIZIZ;
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            if (((Number) entry.getKey()).intValue() <= taskPriority.getValue()) {
                Iterator it = ((Iterable) entry.getValue()).iterator();
                while (it.hasNext()) {
                    ((Function0) it.next()).invoke();
                }
                ((List) entry.getValue()).clear();
            }
        }
    }
}
