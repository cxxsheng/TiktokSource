package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.dynamicstrategy.impl.express.exception.SimpleExpressException;
import com.bytedance.android.livesdk.log.MiddlewareLiveTraceLogger;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s9O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1620030s9O {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        ALogger.i("DynamicStrategy", info);
    }

    public static void LJI(String str, Map map) {
        MiddlewareLiveTraceLogger.inst().LJIIJJI(str, map);
    }

    public static void LJII(Map map, Throwable th) {
        MiddlewareLiveTraceLogger.inst().LJI("DynamicStrategy_error", map);
        if (th != null) {
            MiddlewareLiveTraceLogger.inst().getClass();
            AbstractC212611182c.LJFF("DynamicStrategy_error", th);
        }
    }

    public static void LIZIZ(String strategy, String info) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(info, "info");
        LJII(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "ast_strategy_parse_error"), TuplesKt.to("strategy", strategy), TuplesKt.to("info", info)), null);
    }

    public static void LJFF(String strategy, String expression, SimpleExpressException simpleExpressException) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(expression, "expression");
        LJII(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "expression_execute_error"), TuplesKt.to("strategy", strategy), TuplesKt.to("expression", expression)), simpleExpressException);
    }

    public static void LIZJ(C1620460sA5 factor, Object oldState, Object newState) {
        Intrinsics.checkNotNullParameter(factor, "factor");
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (C1619280s8B.LIZ.getValue().LIZLLL()) {
            LJI("DynamicStrategy_feature_change", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("name", factor.LIZ), TuplesKt.to("old_state", oldState), TuplesKt.to("new_state", newState), TuplesKt.to("type", "feature")));
        }
    }

    public static void LIZLLL(C1620000s9L scene, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (C1619280s8B.LIZ.getValue().LIZLLL()) {
            LJI("DynamicStrategy_feature_change", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("name", scene.LIZIZ()), TuplesKt.to("old_state", Boolean.valueOf(z)), TuplesKt.to("new_state", Boolean.valueOf(z2)), TuplesKt.to("type", Scene.SCENE_SERVICE)));
        }
    }

    public static void LJIIIIZZ(int i, String version, String info, Throwable th) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(info, "info");
        LJII(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", "strategy_fetch_error"), TuplesKt.to("request_scene", Integer.valueOf(i)), TuplesKt.to("version", version), TuplesKt.to("info", info)), th);
    }

    public static void LJ(InterfaceC1620450sA4 strategy, C1594080rTX c1594080rTX, C1594080rTX newResult, Map featureMap) {
        Object objLIZJ;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(newResult, "newResult");
        Intrinsics.checkNotNullParameter(featureMap, "featureMap");
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("name", strategy.LIZLLL());
        pairArr[1] = TuplesKt.to("type", strategy.LJ());
        if (c1594080rTX == null || (objLIZJ = c1594080rTX.LIZJ()) == null) {
            objLIZJ = "null";
        }
        pairArr[2] = TuplesKt.to("old_result", objLIZJ);
        pairArr[3] = TuplesKt.to("new_result", newResult.LIZJ());
        pairArr[4] = TuplesKt.to("is_default", Boolean.valueOf(newResult.LIZIZ));
        pairArr[5] = TuplesKt.to("feature_state", featureMap);
        LJI("DynamicStrategy_strategy_decide", MapsKt__MapsKt.mutableMapOf(pairArr));
    }
}
