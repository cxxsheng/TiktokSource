package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor;

import X.C19713711xs;
import android.os.SystemClock;
import android.view.Choreographer;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.monitor.StrategyMonitor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS77S2100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class StrategyMonitor {
    public static final LRUCache<String, Map<String, C19713711xs>> LIZ = new LRUCache<>(5);

    public static void LJII(Map paramMap) {
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        HostProxy.getHostService().getLogService().logV3("dygame_tech_strategylist_request_start", paramMap);
        C19713711xs c19713711xsLJ = LJ(paramMap);
        if (c19713711xsLJ != null) {
            c19713711xsLJ.LIZIZ = SystemClock.uptimeMillis();
        }
    }

    public static C19713711xs LJ(Map map) {
        String str = (String) map.get("request_scene");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (LJIIL(str)) {
            String str3 = (String) map.get("unified_game_id");
            if (str3 == null) {
                str3 = "";
            }
            String str4 = (String) map.get("tab_id");
            if (str4 != null) {
                str2 = str4;
            }
            return LIZLLL(str3, str, str2);
        }
        return null;
    }

    public static boolean LJIIL(String str) {
        if (!Intrinsics.areEqual(str, StrategyMonitorConstants$EventScene.DETAIL_TAB_LABEL.getScene()) && !Intrinsics.areEqual(str, StrategyMonitorConstants$EventScene.STRATEGY_TAB_DEFAULT.getScene()) && !Intrinsics.areEqual(str, StrategyMonitorConstants$EventScene.STRATEGY_TAB_LABEL.getScene())) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(Map map) {
        Map<String, C19713711xs> mapLIZIZ;
        String str = (String) map.get("request_scene");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (LJIIL(str)) {
            String str3 = (String) map.get("unified_game_id");
            if (str3 == null) {
                str3 = "";
            }
            String str4 = (String) map.get("tab_id");
            if (str4 != null) {
                str2 = str4;
            }
            if (LIZLLL(str3, str, str2) != null && (mapLIZIZ = LIZ.LIZIZ(str3)) != null) {
                mapLIZIZ.remove(LIZJ(str, str2));
            }
        }
    }

    public static String LIZJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static void LJIIJJI(final int i, final Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (i <= 0) {
            action.invoke();
        } else {
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.11xt
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    StrategyMonitor.LJIIJJI(i - 1, action);
                }
            });
        }
    }

    public static C19713711xs LIZLLL(String str, String str2, String str3) {
        Map<String, C19713711xs> mapLIZIZ = LIZ.LIZIZ(str);
        if (mapLIZIZ != null) {
            return mapLIZIZ.get(LIZJ(str2, str3));
        }
        return null;
    }

    public static void LJFF(String gameId, StrategyMonitorConstants$EventScene scene, String label) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(label, "label");
        C19713711xs c19713711xsLIZLLL = LIZLLL(gameId, scene.getScene(), label);
        if (c19713711xsLIZLLL != null) {
            c19713711xsLIZLLL.LIZLLL = SystemClock.uptimeMillis();
        }
    }

    public static void LJIIIZ(String gameId, StrategyMonitorConstants$EventScene scene, String label) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(label, "label");
        String scene2 = scene.getScene();
        LRUCache<String, Map<String, C19713711xs>> lRUCache = LIZ;
        Map<String, C19713711xs> mapLIZIZ = lRUCache.LIZIZ(gameId);
        if (mapLIZIZ == null) {
            mapLIZIZ = new LinkedHashMap<>();
            lRUCache.LIZJ(gameId, mapLIZIZ);
        }
        C19713711xs c19713711xs = new C19713711xs(null);
        mapLIZIZ.put(LIZJ(scene2, label), c19713711xs);
        c19713711xs.LIZ = SystemClock.uptimeMillis();
    }

    public static void LJIIJ(String gameId, StrategyMonitorConstants$EventScene scene, String label) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(label, "label");
        LJIIJJI(1, new ALambdaS77S2100000_39(gameId, scene, label, 3));
        LJIIJJI(3, new ALambdaS77S2100000_39(gameId, scene, label, 4));
    }

    public static Map LIZ(StrategyMonitorConstants$EventScene sceneRequest, String str, String str2, Integer num) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(sceneRequest, "sceneRequest");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_scene", sceneRequest.getScene());
        if (str == null) {
            str = "";
        }
        linkedHashMap.put("unified_game_id", str);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        linkedHashMap.put("feed_scene", String.valueOf(iIntValue));
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("tab_id", str2);
        return linkedHashMap;
    }

    public static void LJIIIIZZ(int i, String logId, long j, Map paramMap) {
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(paramMap);
        linkedHashMap.put("log_id", logId);
        linkedHashMap.put("num", String.valueOf(i));
        linkedHashMap.put("cost_time", String.valueOf(j));
        linkedHashMap.put("error_code", String.valueOf(StrategyMonitorConstants$ErrorCode.SUCC.getErrorCode()));
        HostProxy.getHostService().getLogService().logV3("dygame_tech_strategylist_request_result", linkedHashMap);
        C19713711xs c19713711xsLJ = LJ(paramMap);
        if (c19713711xsLJ != null) {
            if (i > 0) {
                c19713711xsLJ.LIZJ = SystemClock.uptimeMillis();
                c19713711xsLJ.LJI = linkedHashMap;
            } else {
                LIZIZ(paramMap);
            }
        }
    }

    public static void LJI(long j, Integer num, String str, String logId, Map paramMap) {
        int errorCode;
        Intrinsics.checkNotNullParameter(logId, "logId");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(paramMap);
        linkedHashMap.put("log_id", logId);
        if (num != null) {
            errorCode = num.intValue();
        } else {
            errorCode = StrategyMonitorConstants$ErrorCode.UNKNOWN_ERROR.getErrorCode();
        }
        linkedHashMap.put("error_code", String.valueOf(errorCode));
        linkedHashMap.put("fail_msg", String.valueOf(str));
        linkedHashMap.put("cost_time", String.valueOf(j));
        HostProxy.getHostService().getLogService().logV3("dygame_tech_strategylist_request_result", linkedHashMap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("strategy request fail, params :  ");
        sb.append(linkedHashMap);
        GameCPLogger.LIZIZ("StrategyMonitor", StringBuilderCache.release(sb));
        LIZIZ(paramMap);
    }
}
