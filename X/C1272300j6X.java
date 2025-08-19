package X;

import android.content.Context;
import com.bytedance.sysoptimizer.allocatorx.HeapGCOptimizerV2;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;

/* renamed from: X.0j6X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272300j6X extends AbstractC1268410j0G {
    public final int LIZ;
    public final int LIZIZ;
    public final Context LIZJ;

    public C1272300j6X(C1272290j6W c1272290j6W) {
        this.LIZ = c1272290j6W.LIZIZ();
        this.LIZIZ = c1272290j6W.LIZ();
    }

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext scenarioAndActionContext) {
        Context contextLIZ = this.LIZJ;
        if (contextLIZ == null && (contextLIZ = scenarioAndActionContext.LIZ()) == null) {
            return -1;
        }
        HeapGCOptimizerV2.schedHeapTaskDaemon(contextLIZ, this.LIZ, this.LIZIZ);
        return 0;
    }

    public C1272300j6X(Context context, int i) {
        this.LIZJ = context;
        this.LIZ = i;
        this.LIZIZ = -1;
    }
}
