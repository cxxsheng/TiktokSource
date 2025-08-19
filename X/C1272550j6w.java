package X;

import android.content.Context;
import com.bytedance.sysoptimizer.allocatorx.HeapGCOptimizerV2;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;

/* renamed from: X.0j6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272550j6w extends AbstractC1268410j0G {
    public final Context LIZ;
    public volatile int LIZIZ;
    public volatile int LIZJ;
    public volatile int LIZLLL;

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext scenarioAndActionContext) {
        Context context = this.LIZ;
        if (context != null) {
            HeapGCOptimizerV2.optimize(context, this.LIZIZ, this.LIZJ, this.LIZLLL);
            return 0;
        }
        return 0;
    }

    public C1272550j6w(Context context, int i, int i2, int i3) {
        this.LIZ = context;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
    }
}
