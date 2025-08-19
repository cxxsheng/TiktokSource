package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.impl.crowd_recognition.SmartTypeTop10ReportConfig;
import com.ss.android.ugc.aweme.ml.infra.FeatureCrowdTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import com.ttnet.org.chromium.base.Log;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SetsKt___SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12vG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19952312vG extends C19948612uf implements InterfaceC19936012sd {
    public static LinkedHashMap<String, Integer> d;
    public static LinkedHashMap<String, Integer> e;
    public static LinkedHashMap<String, Integer> f;
    public static final C19952312vG b = new C19952312vG();
    public static boolean c = true;
    public static long g = 5000;

    public static JSONObject LJIIJJI(LinkedHashMap linkedHashMap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            jSONObject.put((String) entry.getKey(), ((Number) entry.getValue()).intValue());
        }
        return jSONObject;
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        FeatureCrowdTypeConfig fTypeCrowdType;
        SmartTypeTop10ReportConfig smartTypeTop10ReportConfig;
        long durationThreshold;
        InputFeaturesConfig features;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null) {
            fTypeCrowdType = features.getFTypeCrowdType();
        } else {
            fTypeCrowdType = null;
        }
        if (C19952512vI.LIZIZ) {
            smartTypeTop10ReportConfig = C19952512vI.LIZ;
        } else {
            C19952512vI.LIZIZ = true;
            smartTypeTop10ReportConfig = (SmartTypeTop10ReportConfig) ABManager.getInstance().getValueSafely(true, "smart_type_top_10_report", 31744, SmartTypeTop10ReportConfig.class, C19952512vI.LIZ);
            C19952512vI.LIZ = smartTypeTop10ReportConfig;
        }
        if (fTypeCrowdType == null && smartTypeTop10ReportConfig == null) {
            return;
        }
        if ((fTypeCrowdType != null && fTypeCrowdType.getEnable()) || (smartTypeTop10ReportConfig != null && smartTypeTop10ReportConfig.getEnable())) {
            ConcurrentHashMap<String, Integer> concurrentHashMap = C19954712ve.LIZ;
            if (c) {
                c = false;
                if (fTypeCrowdType != null) {
                    durationThreshold = fTypeCrowdType.getDurationThreshold();
                } else if (smartTypeTop10ReportConfig != null) {
                    durationThreshold = smartTypeTop10ReportConfig.getDurationThreshold();
                } else {
                    durationThreshold = 5000;
                }
                g = durationThreshold;
                C595102Dq.LIZ().LJIIJ(new InterfaceC594602Dl() { // from class: X.12vH
                    public static final Set<String> b = SetsKt__SetsKt.setOf((Object[]) new String[]{"like", "dislike", "follow", "share_video", "favourite_video", "play_time"});
                    public static final Map<String, String> c = MapsKt__MapsKt.mapOf(new Pair("mp_show", "game_show_cnt_foreground"), new Pair("mp_click", "game_click_cnt_foreground"), new Pair("mp_enter", "game_enter_cnt_foreground"), new Pair("prop_detail_page_show", "prop_detail_page_show_cnt"));

                    @Override // X.InterfaceC594602Dl
                    public final Set<String> LIZ() {
                        return SetsKt___SetsKt.plus((Set) b, (Iterable) c.keySet());
                    }

                    @Override // X.InterfaceC594602Dl
                    public final void LIZIZ(String event, C19948512ue params) {
                        String strLIZ;
                        Aweme awemeLJIIJJI;
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(params, "params");
                        if (b.contains(event) && (strLIZ = C19948812uh.LIZ(params)) != null) {
                            AbstractC19939512tC abstractC19939512tCLJ = C19939612tD.LJ(strLIZ);
                            if (abstractC19939512tCLJ != null && (awemeLJIIJJI = abstractC19939512tCLJ.LJIIJJI()) != null) {
                                String strLJIIIZ = params.LJIIIZ("enter_from");
                                if (Intrinsics.areEqual(event, "play_time")) {
                                    long jLJFF = params.LJFF("duration");
                                    C19952312vG.b.getClass();
                                    if (jLJFF > C19952312vG.g) {
                                        C19954712ve.LIZ(awemeLJIIJJI, "all", strLJIIIZ);
                                    }
                                } else if (Intrinsics.areEqual(event, "dislike")) {
                                    C19954712ve.LIZ(awemeLJIIJJI, "negative", strLJIIIZ);
                                } else {
                                    C19954712ve.LIZ(awemeLJIIJJI, "positive", strLJIIIZ);
                                }
                            } else {
                                return;
                            }
                        }
                        String str = c.get(event);
                        if (str != null) {
                            int iHashCode = event.hashCode();
                            if (iHashCode == 123482092 ? event.equals("mp_click") : iHashCode == 125399356 ? event.equals("mp_enter") : iHashCode == 1251382297 && event.equals("mp_show")) {
                                if (Intrinsics.areEqual(params.LJIIIZ("_param_for_special"), "micro_game")) {
                                    C0ISD.LIZIZ.LIZ(str, 1, false);
                                    return;
                                }
                                return;
                            }
                            C0ISD.LIZIZ.LIZ(str, 1, false);
                        }
                    }
                });
                MLCommonService.Companion.getClass();
                IMLCommonService iMLCommonService = C03W1.LIZ;
                iMLCommonService.addCommonEventListener("app_background", this);
                if ((fTypeCrowdType != null && fTypeCrowdType.containSubType("time_type")) || (smartTypeTop10ReportConfig != null && smartTypeTop10ReportConfig.getEnable())) {
                    iMLCommonService.addCommonEventListener("time_series_update", this);
                }
            }
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background") && !AppMonitor.INSTANCE.isAppBackground()) {
            Log.d("ml#crowd_type", "on APP_BACKGROUND.", new Object[0]);
            d = null;
            e = null;
            f = null;
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureCrowdTypeConfig fTypeCrowdType;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeCrowdType = features.getFTypeCrowdType()) == null || !fTypeCrowdType.getEnable()) {
            return;
        }
        int range = fTypeCrowdType.getRange();
        boolean zContainSubType = fTypeCrowdType.containSubType("time_type");
        boolean zContainSubType2 = fTypeCrowdType.containSubType("micro_game");
        LJIIJ(C19954712ve.LIZIZ("all"), "top_10_tag", range, inputData);
        LJIIJ(C19954712ve.LIZIZ("positive"), "top_10_tag_pos", range, inputData);
        LJIIJ(C19954712ve.LIZIZ("negative"), "top_10_tag_neg", range, inputData);
        if (zContainSubType) {
            LinkedHashMap<String, Integer> linkedHashMap = d;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            LJIIJ(linkedHashMap, "ts_top_10_tag", range, inputData);
            LinkedHashMap<String, Integer> linkedHashMap2 = e;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap<>();
            }
            LJIIJ(linkedHashMap2, "ts_top_10_tag_pos", range, inputData);
            LinkedHashMap<String, Integer> linkedHashMap3 = f;
            if (linkedHashMap3 == null) {
                linkedHashMap3 = new LinkedHashMap<>();
            }
            LJIIJ(linkedHashMap3, "ts_top_10_tag_neg", range, inputData);
        }
        if (zContainSubType2) {
            Map<String, Object> mapLIZLLL = inputData.LIZLLL();
            C0ISD c0isd = C0ISD.LIZIZ;
            mapLIZLLL.put("game_show_cnt_foreground", Integer.valueOf(C19948712ug.LJ(c0isd, "game_show_cnt_foreground", 0)));
            mapLIZLLL.put("game_click_cnt_foreground", Integer.valueOf(C19948712ug.LJ(c0isd, "game_click_cnt_foreground", 0)));
            mapLIZLLL.put("game_enter_cnt_foreground", Integer.valueOf(C19948712ug.LJ(c0isd, "game_enter_cnt_foreground", 0)));
        }
    }

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        switch (featureName.hashCode()) {
            case -148311279:
                if (!featureName.equals("time_tag_top_10_neg")) {
                    return null;
                }
                LinkedHashMap<String, Integer> linkedHashMapLIZJ = C19954712ve.LIZJ("negative");
                f = linkedHashMapLIZJ;
                return LJIIJJI(linkedHashMapLIZJ);
            case -148309035:
                if (!featureName.equals("time_tag_top_10_pos")) {
                    return null;
                }
                LinkedHashMap<String, Integer> linkedHashMapLIZJ2 = C19954712ve.LIZJ("positive");
                e = linkedHashMapLIZJ2;
                return LJIIJJI(linkedHashMapLIZJ2);
            case 411109774:
                if (!featureName.equals("tag_top_10")) {
                    return null;
                }
                return C19954712ve.LIZIZ("all");
            case 1268988480:
                if (!featureName.equals("time_tag_top_10")) {
                    return null;
                }
                LinkedHashMap<String, Integer> linkedHashMapLIZJ3 = C19954712ve.LIZJ("all");
                d = linkedHashMapLIZJ3;
                return LJIIJJI(linkedHashMapLIZJ3);
            case 1993501535:
                if (!featureName.equals("tag_top_10_neg")) {
                    return null;
                }
                return C19954712ve.LIZIZ("negative");
            case 1993503779:
                if (!featureName.equals("tag_top_10_pos")) {
                    return null;
                }
                return C19954712ve.LIZIZ("positive");
            case 2112972877:
                if (!featureName.equals("game_enter_cnt_foreground")) {
                    return null;
                }
                return Integer.valueOf(C19948712ug.LJ(C0ISD.LIZIZ, "game_enter_cnt_foreground", 0));
            default:
                return null;
        }
    }

    public static void LJIIJ(LinkedHashMap linkedHashMap, String str, int i, SmartInputData smartInputData) {
        Map<String, Object> mapLIZLLL = smartInputData.LIZLLL();
        int i2 = 0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(i2);
            mapLIZLLL.put(StringBuilderCache.release(sb), key);
            Integer numValueOf = Integer.valueOf(iIntValue);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("_cnt_");
            sb2.append(i2);
            mapLIZLLL.put(StringBuilderCache.release(sb2), numValueOf);
            i2++;
        }
        while (i2 < i) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append('_');
            sb3.append(i2);
            mapLIZLLL.put(StringBuilderCache.release(sb3), "");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append("_cnt_");
            sb4.append(i2);
            mapLIZLLL.put(StringBuilderCache.release(sb4), 0);
            i2++;
        }
    }
}
