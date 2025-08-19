package X;

import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j0N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1268480j0N implements InterfaceC1268310j06 {
    public final ScenarioAndActionContext LJJJIL() {
        C1268490j0O.LIZ.getClass();
        return C1268490j0O.LIZIZ;
    }

    public final void LJJJI(List<? extends AbstractC1268410j0G> actions) {
        Intrinsics.checkNotNullParameter(actions, "actions");
        C1268490j0O.LIZ.getClass();
        Intrinsics.checkNotNullParameter(this, "scenario");
        C1268490j0O.LIZIZ.LIZIZ().post(new RunnableC1268330j08(this, actions));
    }

    public final void onEvent(String scenarioName, int i, String scenarioTrigger, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(scenarioName, "scenarioName");
        Intrinsics.checkNotNullParameter(scenarioTrigger, "scenarioTrigger");
        C1268490j0O.LIZ.onEvent(scenarioName, i, scenarioTrigger, map);
    }
}
