package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.dpf.FrameworkPerflockBoosterImpl;
import com.ss.android.ugc.aweme.dpf.IFrameworkPerflockBooster;
import com.ss.android.ugc.aweme.dpf.ScenarioAndActionContext;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j0O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268490j0O {
    public static final C1268490j0O LIZ = new C1268490j0O();
    public static final ScenarioAndActionContext LIZIZ = new ScenarioAndActionContext();
    public static final C1268360j0B LIZJ = new Object() { // from class: X.0j0B
        public static final /* synthetic */ int LIZ = 0;
    };
    public static final HashMap<String, AbstractC1268480j0N> LIZLLL = new HashMap<>();
    public static final HashMap<String, AbstractC1268240izz> LJ = new HashMap<>();

    public static AbstractC1268480j0N LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return LIZLLL.get(name);
    }

    public static void LIZ(int i) {
        IFrameworkPerflockBooster iFrameworkPerflockBoosterLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFrameworkPerflockBooster.class, false);
        if (serviceFromMap != null) {
            iFrameworkPerflockBoosterLIZIZ = (IFrameworkPerflockBooster) serviceFromMap;
        } else {
            iFrameworkPerflockBoosterLIZIZ = FrameworkPerflockBoosterImpl.LIZIZ();
        }
        iFrameworkPerflockBoosterLIZIZ.LIZ(i);
    }

    public final void onEvent(String scenarioName, int i, String scenarioTrigger, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(scenarioName, "scenarioName");
        Intrinsics.checkNotNullParameter(scenarioTrigger, "scenarioTrigger");
        C843303Bc.LIZ.onEvent(scenarioName, i, scenarioTrigger, map);
    }
}
