package com.bytedance.android.anniex.scene.connect;

import X.C785530Uku;
import X.C790040UsB;
import X.C790090UsG;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class SceneConnectCenter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(6));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(7));

    public static Keva LIZ() {
        return (Keva) LIZ.getValue();
    }

    public static void LIZJ(String errorMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_next_sqlite_error", null, null, null, null, Boolean.FALSE, null, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("error_msg", errorMsg);
            jSONObject.put("version", "4");
            reportInfo.setCategory(jSONObject);
            iMonitorReportService.report(reportInfo);
        }
    }

    public static void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2) {
        C790090UsG.LIZ("PredictManager", new ALambdaS526S0200000_1(jSONObject, jSONObject2, 0));
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_annie_next_predict_stats", null, null, null, null, Boolean.FALSE, null, null);
            reportInfo.setCategory(jSONObject);
            reportInfo.setMetrics(jSONObject2);
            iMonitorReportService.report(reportInfo);
        }
    }

    public static void LJ(C790040UsB currentScene, C785530Uku sceneQueryInfo) {
        Intrinsics.checkNotNullParameter(currentScene, "currentScene");
        Intrinsics.checkNotNullParameter(sceneQueryInfo, "sceneQueryInfo");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String base64Input = currentScene.LIZ;
        Intrinsics.checkNotNullParameter(base64Input, "base64Input");
        linkedHashMap.put("path_name", base64Input);
        linkedHashMap.put("next", sceneQueryInfo.LIZJ.toString());
        linkedHashMap.put("attach_scene", currentScene.LJ);
        String str = currentScene.LJI;
        if (str != null) {
            linkedHashMap.put("client_component", str);
        }
        JSONObject jSONObject = currentScene.LJIIIIZZ;
        if (jSONObject != null) {
            linkedHashMap.put("bcm_chain", jSONObject);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("pv", Integer.valueOf(sceneQueryInfo.LIZ));
        linkedHashMap2.put("avg_duration", Double.valueOf(sceneQueryInfo.LIZIZ));
        Integer num = currentScene.LJII;
        if (num != null) {
            linkedHashMap2.put("view_count", Integer.valueOf(num.intValue()));
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_annie_next_scene_feature", null, null, null, null, Boolean.FALSE, null, null);
            reportInfo.setCategory(new JSONObject(linkedHashMap));
            reportInfo.setMetrics(new JSONObject(linkedHashMap2));
            iMonitorReportService.report(reportInfo);
        }
    }

    public static void LJFF(C790040UsB currentScene, C785530Uku sceneQueryInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(currentScene, "currentScene");
        Intrinsics.checkNotNullParameter(sceneQueryInfo, "sceneQueryInfo");
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(currentScene.LJ)) {
            List<Map.Entry> listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(sceneQueryInfo.LIZJ.entrySet(), new Comparator() { // from class: X.02BO
                @Override // java.util.Comparator
                public final int compare(T t2, T t3) {
                    return ComparisonsKt__ComparisonsKt.compareValues((Double) ((Pair) ((Map.Entry) t3).getValue()).getSecond(), (Double) ((Pair) ((Map.Entry) t2).getValue()).getSecond());
                }
            }), 3);
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listTake, 10)), 16));
            for (Map.Entry entry : listTake) {
                Pair pair = TuplesKt.to(entry.getKey(), entry.getValue());
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            String base64Input = currentScene.LIZ;
            Intrinsics.checkNotNullParameter(base64Input, "base64Input");
            linkedHashMap2.put("path_name", base64Input);
            linkedHashMap2.put("pv", Integer.valueOf(sceneQueryInfo.LIZ));
            JSONArray jSONArray = new JSONArray();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                Object key = entry2.getKey();
                Pair pair2 = (Pair) entry2.getValue();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pathname", key);
                jSONObject.put("pv", ((Number) pair2.getFirst()).intValue());
                jSONObject.put("clickRate", ((Number) pair2.getSecond()).doubleValue());
                jSONArray.put(jSONObject);
            }
            linkedHashMap2.put("next", jSONArray);
            linkedHashMap2.put("attach_scene", currentScene.LJ);
            Integer num = currentScene.LJII;
            if (num != null) {
                linkedHashMap2.put("view_count", Integer.valueOf(num.intValue()));
            }
            String str = currentScene.LJI;
            if (str != null) {
                linkedHashMap2.put("client_component", str);
            }
            JSONObject jSONObject2 = currentScene.LJIIIIZZ;
            if (jSONObject2 != null) {
                linkedHashMap2.put("bcm_chain", jSONObject2);
            }
            linkedHashMap2.put("attach_scene", currentScene.LJ);
            linkedHashMap2.put("avg_duration", Double.valueOf(sceneQueryInfo.LIZIZ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("anniex_next_scene_features_");
            sb.append(currentScene.LJ);
            final String strRelease = StringBuilderCache.release(sb);
            Event event = new Event(strRelease, System.currentTimeMillis(), null);
            event.setMapParams(linkedHashMap2);
            EventCenter.enqueueEvent(event);
            C790090UsG.LIZ("AnnieXSceneManager", new Function0<String>() { // from class: com.bytedance.android.anniex.scene.connect.SceneConnectCenter$sendSceneFeatureEvent$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("发送Worker监听事件 ");
                    sb2.append(strRelease);
                    sb2.append(" category: ");
                    sb2.append(linkedHashMap2);
                    return StringBuilderCache.release(sb2);
                }
            });
        }
    }

    public static void LJI(C790040UsB fromScene, C790040UsB toScene, C785530Uku sceneQueryInfo) {
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(fromScene, "fromScene");
        Intrinsics.checkNotNullParameter(toScene, "toScene");
        Intrinsics.checkNotNullParameter(sceneQueryInfo, "sceneQueryInfo");
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        String base64Input = fromScene.LIZ;
        Intrinsics.checkNotNullParameter(base64Input, "base64Input");
        linkedHashMap.put("pre_pathname", base64Input);
        String base64Input2 = toScene.LIZ;
        Intrinsics.checkNotNullParameter(base64Input2, "base64Input");
        linkedHashMap.put("pathname", base64Input2);
        linkedHashMap.put("next_prob", sceneQueryInfo.LIZJ.toString());
        linkedHashMap.put("pre_attach_scene", fromScene.LJ);
        linkedHashMap.put("attach_scene", toScene.LJ);
        String str = toScene.LJI;
        if (str != null) {
            linkedHashMap.put("client_component", str);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("pv", Integer.valueOf(sceneQueryInfo.LIZ));
        linkedHashMap2.put("avg_duration", Double.valueOf(sceneQueryInfo.LIZIZ));
        Pair<Integer, Double> pair = sceneQueryInfo.LIZJ.get(toScene.LIZ);
        if (pair != null) {
            dDoubleValue = pair.getSecond().doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        linkedHashMap2.put("clickRate", Double.valueOf(dDoubleValue));
        Integer num = toScene.LJII;
        if (num != null) {
            linkedHashMap2.put("view_count", Integer.valueOf(num.intValue()));
        }
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_annie_next_scene_goto_feature", null, null, null, null, Boolean.FALSE, null, null);
            reportInfo.setCategory(new JSONObject(linkedHashMap));
            reportInfo.setMetrics(new JSONObject(linkedHashMap2));
            iMonitorReportService.report(reportInfo);
        }
        C790090UsG.LIZ("AnnieXSceneManager", new Function0<String>() { // from class: com.bytedance.android.anniex.scene.connect.SceneConnectCenter$sendSceneGotoFeature$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("发送跳转埋点ALog annie_next_scene_goto_feature category: ");
                sb.append(linkedHashMap);
                return StringBuilderCache.release(sb);
            }
        });
    }

    public static void LIZLLL(final int i, final int i2, final int i3, final int i4) throws JSONException {
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            ReportInfo reportInfo = new ReportInfo("bdx_monitor_next_sqlite_status", null, null, null, null, Boolean.FALSE, null, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scene_table_size", i);
            jSONObject.put("trans_table_size", i2);
            jSONObject.put("url_record_table_size", i3);
            jSONObject.put("db_file_size", i4);
            reportInfo.setMetrics(jSONObject);
            iMonitorReportService.report(reportInfo);
        }
        C790090UsG.LIZ("AnnieXSceneManager", new Function0<String>() { // from class: com.bytedance.android.anniex.scene.connect.SceneConnectCenter$reportSqliteStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("数据库异常监控埋点上报 scene_table_size：");
                sb.append(i);
                sb.append(", trans_table_size: ");
                sb.append(i2);
                sb.append(", urlRecordsSize: ");
                sb.append(i3);
                sb.append(", db_file_size: ");
                sb.append(i4);
                return StringBuilderCache.release(sb);
            }
        });
    }
}
