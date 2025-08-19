package X;

import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0j0L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268460j0L extends AbstractC1268410j0G {
    public final List<Runnable> LIZ = new ArrayList();

    public final void LIZIZ(Runnable runnable) {
        ((ArrayList) this.LIZ).add(runnable);
    }

    @Override // X.AbstractC1268410j0G
    public final int LIZ(ScenarioAndActionContext scenarioAndActionContext) {
        if (!((ArrayList) this.LIZ).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            ((ArrayList) this.LIZ).clear();
            return 0;
        }
        return 0;
    }
}
