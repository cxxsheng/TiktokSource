package X;

import android.app.Application;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.jato.boost.sched.PriorityManagerV2;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.sysoptimizer.perflock.TaskScheduler;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jCN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275920jCN extends AbstractC1268410j0G {
    public final List<C1275930jCO> LIZ;

    public C1275920jCN(String threadConfig) {
        Intrinsics.checkNotNullParameter(threadConfig, "threadConfig");
        List<C1275930jCO> listLIZ = C1275950jCQ.LIZ(threadConfig);
        this.LIZ = listLIZ == null ? CollectionsKt__CollectionsKt.emptyList() : listLIZ;
    }

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext actionContext) {
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        int rThreadTid = PriorityManagerV2.getRThreadTid();
        Application application = ApplicationHolder.getApplication();
        if (application == null) {
            return -1;
        }
        for (C1275930jCO c1275930jCO : this.LIZ) {
            if (Intrinsics.areEqual(c1275930jCO.LIZ, "RenderThread")) {
                if (rThreadTid != -1) {
                    JatoXL.addThreadPrioProtect(rThreadTid, c1275930jCO.LIZIZ, c1275930jCO.LIZJ);
                }
            } else {
                int threadTid = TaskScheduler.getThreadTid(application, c1275930jCO.LIZ, true);
                if (threadTid > 0) {
                    JatoXL.addThreadPrioProtect(threadTid, c1275930jCO.LIZIZ, c1275930jCO.LIZJ);
                }
            }
        }
        return 0;
    }
}
