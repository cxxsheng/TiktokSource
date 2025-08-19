package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feature.api.ISmartDataTrackerService;
import com.ss.android.ugc.aweme.feature.api.SmartDataTrackerService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.feature.track.TrackerMonitorData;
import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12yc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19973112yc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String str, SmartInputData smartInputData) {
        if (str != null && smartInputData != null) {
            SmartDataTrackerService.Companion.getClass();
            ISmartDataTrackerService iSmartDataTrackerService = C131S.LIZ;
            if (iSmartDataTrackerService.enable(str)) {
                SmartInputData smartInputData2 = new SmartInputData(0, 1, null);
                smartInputData2.LIZ = smartInputData.LIZ;
                smartInputData2.LIZIZ = smartInputData.LIZIZ;
                smartInputData2.LJII = smartInputData.LJII;
                smartInputData2.LJI = smartInputData.LJI;
                smartInputData2.LJFF = smartInputData.LJFF;
                Map<String, Object> map = smartInputData.LJ;
                if (map != null) {
                    smartInputData2.importantMap().putAll(map);
                }
                Map<String, Object> map2 = smartInputData.LIZLLL;
                if (map2 != null) {
                    smartInputData2.LIZLLL().putAll(map2);
                }
                TriggerEvent.Companion.getClass();
                iSmartDataTrackerService.onScenePredictCheckOrRun(str, smartInputData2, TriggerEvent.TRIGGER_BY_PREDICT_RUN);
            }
        }
    }

    public static void LIZ(final C199849131g compose, TrackerMonitorData trackData, SmartInputData inputData) {
        final TriggerEvent runAfterEvent;
        Object objLIZ;
        JsonElement jsonElement;
        String asString;
        Intrinsics.checkNotNullParameter(compose, "compose");
        Intrinsics.checkNotNullParameter(trackData, "trackData");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        final TriggerConfig realTriggerConfig = compose.LIZIZ.getRealTriggerConfig();
        if (realTriggerConfig == null || (runAfterEvent = realTriggerConfig.getRunAfterEvent()) == null) {
            return;
        }
        Aweme awemeLIZ = C199875132g.LIZ(inputData);
        if ((awemeLIZ == null || (objLIZ = awemeLIZ.getAid()) == null) && (objLIZ = inputData.LIZ("awemeId")) == null) {
            objLIZ = inputData.LIZ("aweme_id");
        }
        final C19948512ue c19948512ue = new C19948512ue();
        final SmartInputData smartInputData = new SmartInputData(0, 1, null);
        Map<String, Object> mapImportantMap = smartInputData.importantMap();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(runAfterEvent.getEvent());
        sb.append('#');
        sb.append(trackData.getKey());
        smartInputData.LIZ = StringBuilderCache.release(sb);
        List<String> fieldList = runAfterEvent.getFieldList();
        if (fieldList != null) {
            for (String str : fieldList) {
                Object objLIZ2 = inputData.LIZ(str);
                if (objLIZ2 != null) {
                    JsonObject fieldNameMap = runAfterEvent.getFieldNameMap();
                    if (fieldNameMap != null && (jsonElement = fieldNameMap.get(str)) != null && (asString = jsonElement.getAsString()) != null) {
                        str = asString;
                    }
                    mapImportantMap.put(str, objLIZ2);
                }
            }
        }
        mapImportantMap.put("_predict_hash_code", Integer.valueOf(trackData.hashCode()));
        if (objLIZ != null) {
            mapImportantMap.put("_predict_aweme_id", objLIZ);
        }
        C20011913Bq.LIZIZ(runAfterEvent.getDelay(), new Runnable() { // from class: X.12ya
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (runAfterEvent.getOnlyRunInFront() && AppMonitor.INSTANCE.isAppBackground()) {
                    return;
                }
                C19960612wb.LIZ(realTriggerConfig, runAfterEvent, c19948512ue, smartInputData);
                SmartDataTrackerService.Companion.getClass();
                C131S.LIZ.onSceneRealCheckAndReport(compose.LIZ, smartInputData, runAfterEvent);
            }
        });
    }
}
