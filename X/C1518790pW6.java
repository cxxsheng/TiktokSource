package X;

import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.JavaOnlyMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pW6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1518790pW6 {
    public final C1518800pW7 LIZ;

    public C1518790pW6(C1518800pW7 airSolutionContext) {
        Intrinsics.checkNotNullParameter(airSolutionContext, "airSolutionContext");
        this.LIZ = airSolutionContext;
    }

    public final void LIZ(C1518780pW5 actionDispatcher, C0CYS expression, Map<String, ? extends Object> map) {
        String strLIZIZ;
        Map<String, ? extends Object> map2;
        Intrinsics.checkNotNullParameter(actionDispatcher, "actionDispatcher");
        Intrinsics.checkNotNullParameter(expression, "expression");
        if (Intrinsics.areEqual(expression.LIZ(), "c") && (strLIZIZ = expression.LIZIZ()) != null) {
            JavaOnlyMap realArguments = new JavaOnlyMap();
            Object objLIZJ = expression.LIZJ();
            if ((objLIZJ instanceof Map) && (map2 = (Map) objLIZJ) != null) {
                realArguments = this.LIZ.LIZLLL.LIZJ(map2, map);
            }
            if (Intrinsics.areEqual("setData", strLIZIZ)) {
                C1518800pW7 airSolutionContext = this.LIZ;
                actionDispatcher.getClass();
                Intrinsics.checkNotNullParameter(airSolutionContext, "airSolutionContext");
                Intrinsics.checkNotNullParameter(realArguments, "realArguments");
                HybridLogger hybridLogger = HybridLogger.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateData: annieXLynxView: data: ");
                sb.append(realArguments);
                String strRelease = StringBuilderCache.release(sb);
                hybridLogger.getClass();
                HybridLogger.LIZIZ("AirSolution_ActionDispatcher", strRelease, null, null);
                airSolutionContext.LIZJ.LIZ.putAll(realArguments);
                actionDispatcher.LIZ.updateData(realArguments);
                return;
            }
            actionDispatcher.LIZIZ(strLIZIZ, realArguments, this.LIZ);
        }
    }
}
