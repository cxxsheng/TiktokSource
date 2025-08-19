package X;

import com.bytedance.sysoptimizer.perflock.TaskScheduler;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import com.ss.android.ugc.aweme.dpf.ThreadPriorityManager;
import com.ss.android.ugc.aweme.dpf.ThreadPriorityManager$threadAdjustLog$1;
import com.ss.android.ugc.aweme.dpf.session.ThreadPrioAdjEnable;
import java.util.List;

/* renamed from: X.0jCP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275940jCP extends AbstractC1268410j0G {
    public final List<C1275930jCO> LIZ;

    public C1275940jCP(List<C1275930jCO> list) {
        this.LIZ = list;
    }

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext scenarioAndActionContext) {
        List<C1275930jCO> list = this.LIZ;
        if (list != null && !list.isEmpty()) {
            if (((Boolean) ThreadPrioAdjEnable.LIZ.getValue()).booleanValue()) {
                ThreadPriorityManager$threadAdjustLog$1 threadPriorityManager$threadAdjustLog$1 = ThreadPriorityManager.LIZ;
                ThreadPriorityManager.LIZIZ(0, this.LIZ);
            } else {
                for (C1275930jCO c1275930jCO : this.LIZ) {
                    TaskScheduler.scheduleTask(c1275930jCO.LIZ, c1275930jCO.LIZIZ, c1275930jCO.LIZJ);
                }
            }
        }
        return 0;
    }
}
