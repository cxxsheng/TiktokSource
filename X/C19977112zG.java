package X;

import X.C19938512t2;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.feature.ab.OneSmartDataTrackConfig;
import com.ss.android.ugc.aweme.ml.ab.ClientAISmartServiceGlobalSettings;
import com.ss.android.ugc.aweme.ml.ab.PowerSubScoreConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartPerfLevelConfig;
import com.ss.android.ugc.aweme.ml.ab.SmartVolumeAdjustmentConfig;
import com.ss.android.ugc.aweme.ml.api.IMLCommonService;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.api.SmartCommentPreloadService;
import com.ss.android.ugc.aweme.ml.api.SmartFeedLoadMoreService;
import com.ss.android.ugc.aweme.ml.api.SmartFeedPreloadService;
import com.ss.android.ugc.aweme.ml.api.SmartHARService;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import com.ss.android.ugc.aweme.ml.api.SmartPlaytimePredictService;
import com.ss.android.ugc.aweme.ml.api.SmartProfilePreloadService;
import com.ss.android.ugc.aweme.ml.api.SmartTriggerService;
import com.ss.android.ugc.aweme.ml.api.SmartVirtualPreloadService;
import com.ss.android.ugc.aweme.ml.feature.producer.memory.JavaMemoryLevelSignal;
import com.ss.android.ugc.aweme.ml.impl.BehaviorPredict.SmartBehaviorPredictConfig;
import com.ss.android.ugc.aweme.ml.impl.app_exit.SmartAppExitModelConfig;
import com.ss.android.ugc.aweme.ml.impl.app_exit.SmartAppStartPredictConfig;
import com.ss.android.ugc.aweme.ml.impl.app_exit.SmartAppUseInterestConfig;
import com.ss.android.ugc.aweme.ml.impl.app_exit.SmartSquareExitPredictConfig;
import com.ss.android.ugc.aweme.ml.impl.art_score.SmartArtScoreConfig;
import com.ss.android.ugc.aweme.ml.impl.art_score.SmartArtScoreConfigV2;
import com.ss.android.ugc.aweme.ml.impl.brightness.SmartBrightnessConfig;
import com.ss.android.ugc.aweme.ml.impl.c2_ctr.SmartC2ClickPredictConfig;
import com.ss.android.ugc.aweme.ml.impl.c2_loadmore.SmartC2LoadmoreConfig;
import com.ss.android.ugc.aweme.ml.impl.concentration_score.SmartConcentrationScoreConfig;
import com.ss.android.ugc.aweme.ml.impl.crowd_recognition.SensorConfig;
import com.ss.android.ugc.aweme.ml.impl.crowd_recognition.SmartCrowdRecognitionConfig;
import com.ss.android.ugc.aweme.ml.impl.double_back.SmartBackExitConfig;
import com.ss.android.ugc.aweme.ml.impl.follow_feed.SmartFollowTabPreloadConfig;
import com.ss.android.ugc.aweme.ml.impl.hot_time.SmartPowerDowngradeConfig;
import com.ss.android.ugc.aweme.ml.impl.message.SmartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel;
import com.ss.android.ugc.aweme.ml.impl.model_selection.SmartBlockPredictionConfig;
import com.ss.android.ugc.aweme.ml.impl.model_selection.SmartModelPlaySelectionConfig;
import com.ss.android.ugc.aweme.ml.impl.mtcf.SmartMTCFConfig;
import com.ss.android.ugc.aweme.ml.impl.place_recognition.SmartPlaceRecognitionConfig;
import com.ss.android.ugc.aweme.ml.impl.post_locate.SmartPostLocateMagicNumberPredictConfig;
import com.ss.android.ugc.aweme.ml.impl.post_locate.SmartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel;
import com.ss.android.ugc.aweme.ml.impl.power_strategy.SmartPowerStrategyConfig;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartMyPageReqCntConfig;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartMyTabPreloadConfig;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartProfileBehaviorPredictConfig;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartTabLandingConfig;
import com.ss.android.ugc.aweme.ml.impl.profile.SmartUserPageReqCntConfig;
import com.ss.android.ugc.aweme.ml.impl.related.SmartRelatedBarPreloadConfig;
import com.ss.android.ugc.aweme.ml.impl.related.SmartRelatedPagePreloadConfig;
import com.ss.android.ugc.aweme.ml.impl.related.SmartRelatedRecommendPreloadConfig;
import com.ss.android.ugc.aweme.ml.impl.show_time_strategy.SmartAssistantConfig;
import com.ss.android.ugc.aweme.ml.impl.show_time_strategy.SmartShowTimeStrategyConfig;
import com.ss.android.ugc.aweme.ml.impl.super_resolution.SmartSuperResolutionConfig;
import com.ss.android.ugc.aweme.ml.impl.super_resolution.SmartSuperResolutionV2Config;
import com.ss.android.ugc.aweme.ml.impl.task_page.SmartTaskPagePredictExperiment$SmartTaskPagePredictMLModel;
import com.ss.android.ugc.aweme.ml.impl.task_page.SmartTaskVolumeAdjustmentConfig;
import com.ss.android.ugc.aweme.ml.impl.user_intent.SmartUserIntentPredictConfig;
import com.ss.android.ugc.aweme.ml.impl.xiaoyi_suggestion.SmartXiaoyiCardRankConfig;
import com.ss.android.ugc.aweme.ml.infra.FeatureCombineTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneMonitorConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.android.ugc.aweme.ml.llm.ab.SmartClientLLMConfig;
import com.ss.android.ugc.aweme.ml.llm.service.SmartClientLLMServiceImpl;
import com.ss.android.ugc.aweme.ml.utils.MLPowerSessionInfoUtils;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19977112zG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        boolean z;
        boolean z2;
        boolean zLIZIZ = TeenQualityServiceProxy.INSTANCE.LIZIZ();
        C19946012uF.LIZ(new Runnable() { // from class: X.0tLK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartFeedPreloadService.Companion.getClass();
                C1671170tTs.LIZ.checkAndInit();
            }
        });
        C19946012uF.LIZIZ(new Runnable() { // from class: X.1366
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartFeedLoadMoreService.Companion.getClass();
                C136C.LIZ.getClass();
                C136C.LIZIZ.checkAndInit();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.0drA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartCommentPreloadService.Companion.getClass();
                C1067430dm6.LIZ.checkAndInit();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartHARService.Companion.getClass();
                C135L.LIZ.checkAndInit();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.0hY5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartOHRService smartOHRService = C1212510hY6.LIZ;
                C1212510hY6.LIZIZ.checkAndInit();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.133w
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r6v0, types: [X.1341] */
            /* JADX WARN: Type inference failed for: r9v0, types: [java.util.HashMap, java.util.LinkedHashMap] */
            /* JADX WARN: Type inference failed for: r9v1, types: [java.util.Map] */
            /* JADX WARN: Type inference failed for: r9v2, types: [java.util.Map] */
            @Override // java.lang.Runnable
            public final void run() {
                ?? linkedHashMap;
                C199914133t c199914133t = C199914133t.LIZ;
                if (!C199914133t.LIZIZ) {
                    synchronized (c199914133t) {
                        if (C199914133t.LIZIZ) {
                            return;
                        }
                        C199914133t.LIZIZ = true;
                        SmartPerfLevelConfig smartPerfLevelConfigLIZ = AnonymousClass1342.LIZ();
                        if (smartPerfLevelConfigLIZ != null) {
                            final String scene = smartPerfLevelConfigLIZ.getScene();
                            if (scene == null) {
                                scene = "smart_perf_level_service";
                            }
                            final SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                            if (smartServiceLIZIZ != null) {
                                smartServiceLIZIZ.LJFF(smartPerfLevelConfigLIZ.toSmartServiceConfig(scene));
                                ?? r6 = new C11HC() { // from class: X.1341
                                    @Override // X.C11HC
                                    public final void LIZ(final Map<String, ? extends Object> features, final Function1<? super C134O, Unit> callback) {
                                        Intrinsics.checkNotNullParameter(features, "features");
                                        Intrinsics.checkNotNullParameter(callback, "callback");
                                        SmartService smartService = smartServiceLIZIZ;
                                        SmartInputData smartInputData = new SmartInputData(0, 1, null);
                                        smartInputData.LIZLLL().putAll(features);
                                        final String str = scene;
                                        smartService.runAsync(smartInputData, new SmartService.Callback() { // from class: X.134K
                                            /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
                                            /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
                                            @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                                To view partially-correct add '--show-bad-code' argument
                                            */
                                            public final void onSmartResult(com.ss.ugc.clientai.core.api.SmartOutputData r7) {
                                                /*
                                                    r6 = this;
                                                    if (r7 == 0) goto Ld6
                                                    int r3 = r7.getErrorCode()
                                                    java.lang.Float r0 = r7.getValue()
                                                    if (r0 == 0) goto Ld7
                                                    float r2 = r0.floatValue()
                                                L10:
                                                    kotlin.jvm.functions.Function1<X.134O, kotlin.Unit> r1 = r3
                                                    X.134O r0 = new X.134O
                                                    r0.<init>(r3, r2)
                                                    r1.invoke(r0)
                                                    java.util.Map<java.lang.String, java.lang.Object> r0 = r2
                                                    java.lang.String r4 = "pythia_score_type"
                                                    java.lang.Object r1 = r0.get(r4)
                                                    java.lang.String r0 = "power_score"
                                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                                    r5 = -1082130432(0xffffffffbf800000, float:-1.0)
                                                    if (r0 == 0) goto L7a
                                                    java.lang.String r0 = r1
                                                    X.131T r0 = X.C19951012v3.LIZ(r0)
                                                    if (r0 == 0) goto L73
                                                    X.0cMX r3 = X.AnonymousClass1373.LIZIZ()
                                                    java.util.concurrent.ConcurrentHashMap r2 = r0.LIZLLL()
                                                    if (r3 == 0) goto L77
                                                    r0 = r3
                                                    X.134M r0 = (X.C134M) r0
                                                    float r0 = r0.LIZ
                                                L43:
                                                    java.lang.Float r1 = java.lang.Float.valueOf(r0)
                                                    java.lang.String r0 = "power_instant_value"
                                                    r2.put(r0, r1)
                                                    if (r3 == 0) goto L74
                                                    r0 = r3
                                                    X.134M r0 = (X.C134M) r0
                                                    float r0 = r0.LIZIZ
                                                L53:
                                                    java.lang.Float r1 = java.lang.Float.valueOf(r0)
                                                    java.lang.String r0 = "power_recent_value"
                                                    r2.put(r0, r1)
                                                    if (r3 == 0) goto L62
                                                    X.134M r3 = (X.C134M) r3
                                                    float r5 = r3.LIZJ
                                                L62:
                                                    java.lang.Float r1 = java.lang.Float.valueOf(r5)
                                                    java.lang.String r0 = "power_stable_value"
                                                    r2.put(r0, r1)
                                                    r0 = 0
                                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                                    r2.put(r4, r0)
                                                L73:
                                                    return
                                                L74:
                                                    r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                                                    goto L53
                                                L77:
                                                    r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                                                    goto L43
                                                L7a:
                                                    java.lang.String r0 = "main_score"
                                                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                                                    if (r0 == 0) goto L73
                                                    java.lang.String r0 = r1
                                                    X.131T r1 = X.C19951012v3.LIZ(r0)
                                                    if (r1 == 0) goto L73
                                                    X.0jHR r0 = X.AnonymousClass1373.LIZ()
                                                    if (r0 == 0) goto Ld4
                                                    X.0bhT r0 = (X.C987680bhT) r0
                                                    X.0cMX r3 = r0.LIZ
                                                L94:
                                                    java.util.concurrent.ConcurrentHashMap r2 = r1.LIZLLL()
                                                    if (r3 == 0) goto Ld1
                                                    float r0 = r3.LIZJ()
                                                L9e:
                                                    java.lang.Float r1 = java.lang.Float.valueOf(r0)
                                                    java.lang.String r0 = "main_instant_value"
                                                    r2.put(r0, r1)
                                                    if (r3 == 0) goto Lce
                                                    float r0 = r3.LIZIZ()
                                                Lad:
                                                    java.lang.Float r1 = java.lang.Float.valueOf(r0)
                                                    java.lang.String r0 = "main_recent_value"
                                                    r2.put(r0, r1)
                                                    if (r3 == 0) goto Lbc
                                                    float r5 = r3.LIZ()
                                                Lbc:
                                                    java.lang.Float r1 = java.lang.Float.valueOf(r5)
                                                    java.lang.String r0 = "main_stable_value"
                                                    r2.put(r0, r1)
                                                    r0 = 1
                                                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                                                    r2.put(r4, r0)
                                                    return
                                                Lce:
                                                    r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                                                    goto Lad
                                                Ld1:
                                                    r0 = -1082130432(0xffffffffbf800000, float:-1.0)
                                                    goto L9e
                                                Ld4:
                                                    r3 = 0
                                                    goto L94
                                                Ld6:
                                                    r3 = -1
                                                Ld7:
                                                    r2 = 0
                                                    goto L10
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: X.C134K.onSmartResult(com.ss.ugc.clientai.core.api.SmartOutputData):void");
                                            }
                                        });
                                    }
                                };
                                Map<String, Map<String, Object>> collectors = smartPerfLevelConfigLIZ.getCollectors();
                                if (collectors == null) {
                                    linkedHashMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("boot", null));
                                } else {
                                    linkedHashMap = new LinkedHashMap();
                                    for (Map.Entry<String, Map<String, Object>> entry : collectors.entrySet()) {
                                        String key = entry.getKey();
                                        Map<String, Object> properties = entry.getValue();
                                        Intrinsics.checkNotNullParameter(properties, "properties");
                                        C501140JeH c501140JeH = new C501140JeH();
                                        c501140JeH.LIZ.putAll(properties);
                                        linkedHashMap.put(key, c501140JeH);
                                    }
                                }
                                C199918133x c199918133x = new C199918133x(r6, linkedHashMap);
                                c199918133x.LIZJ = smartPerfLevelConfigLIZ.getMinInterval();
                                c199918133x.LIZLLL = smartPerfLevelConfigLIZ.getTriggerPeriod();
                                Integer recentPoolSize = smartPerfLevelConfigLIZ.getRecentPoolSize();
                                if (recentPoolSize != null) {
                                    c199918133x.LJII = recentPoolSize.intValue();
                                }
                                Integer stableWindowSize = smartPerfLevelConfigLIZ.getStableWindowSize();
                                if (stableWindowSize != null) {
                                    c199918133x.LJIIIIZZ = stableWindowSize.intValue();
                                }
                                Integer recentCalType = smartPerfLevelConfigLIZ.getRecentCalType();
                                if (recentCalType != null) {
                                    c199918133x.LJIIIZ = recentCalType.intValue();
                                }
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                if (smartPerfLevelConfigLIZ.getAllowUpdateSources() != null) {
                                    JsonObject allowUpdateSources = smartPerfLevelConfigLIZ.getAllowUpdateSources();
                                    Intrinsics.checkNotNull(allowUpdateSources);
                                    for (String str : allowUpdateSources.keySet()) {
                                        Intrinsics.checkNotNull(str);
                                        linkedHashSet.add(str);
                                    }
                                }
                                c199918133x.LJI = linkedHashSet;
                                if (smartPerfLevelConfigLIZ.getTriggerEvents() != null && (!r0.isEmpty())) {
                                    List<String> triggerEvents = smartPerfLevelConfigLIZ.getTriggerEvents();
                                    Intrinsics.checkNotNull(triggerEvents);
                                    c199918133x.LJ = (String[]) triggerEvents.toArray(new String[0]);
                                }
                                if (smartPerfLevelConfigLIZ.getConcernedCollectors() != null && (!r0.isEmpty())) {
                                    List<String> concernedCollectors = smartPerfLevelConfigLIZ.getConcernedCollectors();
                                    Intrinsics.checkNotNull(concernedCollectors);
                                    c199918133x.LJFF = (String[]) concernedCollectors.toArray(new String[0]);
                                }
                                AnonymousClass1340 anonymousClass1340 = new AnonymousClass1340(r6);
                                PowerSubScoreConfig powerSubScoreConfig = smartPerfLevelConfigLIZ.getPowerSubScoreConfig();
                                if (powerSubScoreConfig != null) {
                                    anonymousClass1340.LIZIZ = powerSubScoreConfig.getMinInterval();
                                    Integer recentPoolSize2 = powerSubScoreConfig.getRecentPoolSize();
                                    if (recentPoolSize2 != null) {
                                        anonymousClass1340.LJ = recentPoolSize2.intValue();
                                    }
                                    Integer stableWindowSize2 = powerSubScoreConfig.getStableWindowSize();
                                    if (stableWindowSize2 != null) {
                                        anonymousClass1340.LJFF = stableWindowSize2.intValue();
                                    }
                                    Integer recentCalType2 = powerSubScoreConfig.getRecentCalType();
                                    if (recentCalType2 != null) {
                                        anonymousClass1340.LJI = recentCalType2.intValue();
                                    }
                                    if (powerSubScoreConfig.getTriggerEvents() != null && (!r0.isEmpty())) {
                                        List<String> triggerEvents2 = powerSubScoreConfig.getTriggerEvents();
                                        Intrinsics.checkNotNull(triggerEvents2);
                                        anonymousClass1340.LIZJ = (String[]) triggerEvents2.toArray(new String[0]);
                                    }
                                    if (powerSubScoreConfig.getConcernedCollectors() != null && (!r0.isEmpty())) {
                                        List<String> concernedCollectors2 = powerSubScoreConfig.getConcernedCollectors();
                                        Intrinsics.checkNotNull(concernedCollectors2);
                                        anonymousClass1340.LIZLLL = (String[]) concernedCollectors2.toArray(new String[0]);
                                    }
                                    if (!MLPowerSessionInfoUtils.LIZJ) {
                                        MLPowerSessionInfoUtils.LIZJ = true;
                                        MLCommonService.Companion.getClass();
                                        C03W1.LIZ.addCommonEventListener("prf_power_session_report", (C19953512vS) MLPowerSessionInfoUtils.LJ.getValue());
                                    }
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.addCommonEventListener("store_power_session_info_down", new InterfaceC19936012sd() { // from class: X.133v
                                        @Override // X.InterfaceC19936012sd
                                        public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
                                            Intrinsics.checkNotNullParameter(event, "event");
                                            if (c19948512ue != null) {
                                                C199997136y.LIZLLL(new C19958512wG("power_session_report", null));
                                            }
                                        }
                                    });
                                }
                                C199997136y.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), c199918133x, anonymousClass1340);
                                C199997136y.LIZ(new C136P() { // from class: X.12wB
                                    public final List<String> LIZLLL = new ArrayList();

                                    @Override // X.C136P
                                    public final String LIZIZ() {
                                        return "ext";
                                    }

                                    @Override // X.C136P
                                    public final List<String> LIZJ() {
                                        return CollectionsKt__CollectionsJVMKt.listOf("on_predict");
                                    }

                                    @Override // X.C136P
                                    public final void LIZLLL(C501140JeH c501140JeH2) {
                                        String str2;
                                        List listSplit$default;
                                        Object objLIZ = null;
                                        if (c501140JeH2 != null) {
                                            objLIZ = c501140JeH2.LIZ("sub_type");
                                        }
                                        if ((objLIZ instanceof String) && (str2 = (String) objLIZ) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new char[]{'|'}, false, 0, 6, (Object) null)) != null) {
                                            Iterator it = listSplit$default.iterator();
                                            while (it.hasNext()) {
                                                ((ArrayList) this.LIZLLL).add(it.next());
                                            }
                                        }
                                    }

                                    @Override // X.C136P
                                    public final void LJ(C19958512wG event) {
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        if (!((ArrayList) this.LIZLLL).isEmpty()) {
                                            C594802Dn c594802DnLIZ = C595102Dq.LIZ();
                                            Iterator it = ((ArrayList) this.LIZLLL).iterator();
                                            while (it.hasNext()) {
                                                String str2 = (String) it.next();
                                                Object objLJFF = c594802DnLIZ.LJFF(str2, null);
                                                if (objLJFF != null) {
                                                    LJFF(objLJFF, str2);
                                                }
                                            }
                                            LIZ();
                                        }
                                    }
                                });
                                C199997136y.LIZ(new C136P() { // from class: X.12w9
                                    public final List<String> LIZLLL = new ArrayList();

                                    @Override // X.C136P
                                    public final String LIZIZ() {
                                        return "power_session";
                                    }

                                    @Override // X.C136P
                                    public final List<String> LIZJ() {
                                        return CollectionsKt__CollectionsJVMKt.listOf("on_power_score_predict");
                                    }

                                    @Override // X.C136P
                                    public final void LIZLLL(C501140JeH c501140JeH2) {
                                        String str2;
                                        List listSplit$default;
                                        Object objLIZ = null;
                                        if (c501140JeH2 != null) {
                                            objLIZ = c501140JeH2.LIZ("sub_type");
                                        }
                                        if ((objLIZ instanceof String) && (str2 = (String) objLIZ) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new char[]{'|'}, false, 0, 6, (Object) null)) != null) {
                                            Iterator it = listSplit$default.iterator();
                                            while (it.hasNext()) {
                                                ((ArrayList) this.LIZLLL).add(it.next());
                                            }
                                        }
                                    }

                                    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
                                    @Override // X.C136P
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct add '--show-bad-code' argument
                                    */
                                    public final void LJ(X.C19958512wG r6) {
                                        /*
                                            r5 = this;
                                            java.lang.String r0 = "event"
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                            java.util.List<java.lang.String> r0 = r5.LIZLLL
                                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                                            boolean r0 = r0.isEmpty()
                                            if (r0 != 0) goto L92
                                            java.util.List<java.lang.String> r0 = r5.LIZLLL
                                            java.util.ArrayList r0 = (java.util.ArrayList) r0
                                            java.util.Iterator r4 = r0.iterator()
                                        L17:
                                            boolean r0 = r4.hasNext()
                                            if (r0 == 0) goto L8f
                                            java.lang.Object r2 = r4.next()
                                            java.lang.String r2 = (java.lang.String) r2
                                            java.util.HashSet<java.lang.String> r0 = com.ss.android.ugc.aweme.ml.utils.MLPowerSessionInfoUtils.LIZ
                                            java.lang.String r0 = "featureName"
                                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                                            boolean r0 = com.ss.android.ugc.aweme.ml.utils.MLPowerSessionInfoUtils.LIZJ
                                            if (r0 != 0) goto L45
                                            r0 = 1
                                            com.ss.android.ugc.aweme.ml.utils.MLPowerSessionInfoUtils.LIZJ = r0
                                            X.12sU r0 = com.ss.android.ugc.aweme.ml.api.MLCommonService.Companion
                                            r0.getClass()
                                            com.ss.android.ugc.aweme.ml.api.IMLCommonService r3 = X.C03W1.LIZ
                                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ml.utils.MLPowerSessionInfoUtils.LJ
                                            java.lang.Object r1 = r0.getValue()
                                            X.12vS r1 = (X.C19953512vS) r1
                                            java.lang.String r0 = "prf_power_session_report"
                                            r3.addCommonEventListener(r0, r1)
                                        L45:
                                            X.12ue r0 = com.ss.android.ugc.aweme.ml.utils.MLPowerSessionInfoUtils.LIZLLL
                                            if (r0 == 0) goto L69
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                                            java.util.Set r0 = r0.LIZ()
                                            java.util.HashSet r0 = (java.util.HashSet) r0
                                            boolean r0 = r0.contains(r2)
                                            if (r0 == 0) goto L69
                                            X.12ue r0 = com.ss.android.ugc.aweme.ml.utils.MLPowerSessionInfoUtils.LIZLLL
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                                            float r0 = r0.LJ(r2)
                                        L61:
                                            java.lang.Float r0 = java.lang.Float.valueOf(r0)
                                            r5.LJFF(r0, r2)
                                            goto L17
                                        L69:
                                            java.util.HashSet<java.lang.String> r0 = com.ss.android.ugc.aweme.ml.utils.MLPowerSessionInfoUtils.LIZIZ
                                            boolean r1 = r0.contains(r2)
                                            r0 = -1073741824(0xffffffffc0000000, float:-2.0)
                                            if (r1 == 0) goto L78
                                            float r0 = X.C199926134f.LIZ(r2, r0)
                                            goto L61
                                        L78:
                                            X.02Dn r1 = X.C595102Dq.LIZ()
                                            r0 = 0
                                            java.lang.Object r0 = r1.LJFF(r2, r0)
                                            java.lang.Number r0 = X.C620002Nf.LIZJ(r0)
                                            if (r0 == 0) goto L8c
                                            float r0 = r0.floatValue()
                                            goto L61
                                        L8c:
                                            r0 = -1073741824(0xffffffffc0000000, float:-2.0)
                                            goto L61
                                        L8f:
                                            r5.LIZ()
                                        L92:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: X.C19957812w9.LJ(X.12wG):void");
                                    }
                                });
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener("play_first_frame", new InterfaceC19936012sd() { // from class: X.133u
                                    public boolean a = true;

                                    @Override // X.InterfaceC19936012sd
                                    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
                                        Intrinsics.checkNotNullParameter(event, "event");
                                        if (this.a) {
                                            this.a = false;
                                            C199914133t.LJ = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
                                            C199914133t.LIZ();
                                        }
                                        C19958512wG c19958512wG = new C19958512wG("video_play", null);
                                        c19958512wG.LIZ("video_play_quality", Long.valueOf(C19892112lY.LIZ.LIZJ));
                                        C199997136y.LIZLLL(c19958512wG);
                                        AnonymousClass1373.LIZ();
                                    }
                                });
                                C19892212lZ c19892212lZ = C19892112lY.LIZ;
                                c19892212lZ.LIZ = new InterfaceC19513811Gb() { // from class: X.11KW
                                    @Override // X.InterfaceC19513811Gb
                                    public final void report(Map<String, Object> map) {
                                        long jLongValue;
                                        Long l;
                                        Intrinsics.checkNotNull(map);
                                        Object obj = ((HashMap) map).get("cold_start_ms");
                                        if ((obj instanceof Long) && (l = (Long) obj) != null) {
                                            jLongValue = l.longValue();
                                        } else {
                                            jLongValue = 0;
                                        }
                                        C199914133t.LIZJ = jLongValue;
                                        C199914133t.LIZ();
                                    }
                                };
                                C1259950imc c1259950imc = C997103oM.LIZ;
                                long j = c1259950imc.LJIIJJI - c1259950imc.LJIIIIZZ;
                                c19892212lZ.LIZIZ = j;
                                if (j >= 0 && j < 20000 && j > 0) {
                                    C1259950imc.LJIIJJI();
                                    HashMap map = new HashMap();
                                    map.put("cold_start_ms", Long.valueOf(c19892212lZ.LIZIZ));
                                    c19892212lZ.LIZ.report(map);
                                    c19892212lZ.LIZ = null;
                                    c19892212lZ.LIZIZ = -1L;
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZ(new Runnable() { // from class: X.12yM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InputFeaturesConfig features;
                InputFeaturesConfig predict;
                C19971412yL c19971412yL = C19971712yO.LIZ;
                if (!c19971412yL.e) {
                    c19971412yL.e = true;
                    if (!C19971612yN.LIZIZ) {
                        C19971612yN.LIZ = (SmartMTCFConfig) ABManager.getInstance().getValueSafely(true, "smart_multi_task_client_feeds", 31744, SmartMTCFConfig.class, null);
                        C19971612yN.LIZIZ = true;
                    }
                    SmartMTCFConfig smartMTCFConfig = C19971612yN.LIZ;
                    if (smartMTCFConfig != null) {
                        c19971412yL.f = smartMTCFConfig;
                        c19971412yL.f4025m = smartMTCFConfig.runDelay;
                        String scene = smartMTCFConfig.getScene();
                        if (scene == null) {
                            scene = "smart_multi_task_client_feeds";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19971412yL.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartMTCFConfig.toSmartServiceConfig(scene));
                            if (c19971412yL.enable()) {
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("play_stop", c19971412yL);
                                iMLCommonService.addCommonEventListener("play_first_frame", c19971412yL);
                                OneSmartDataTrackConfig track = smartMTCFConfig.getTrack();
                                if ((track == null || (predict = track.getPredict()) == null || predict.getFTypeCombine() == null) && (features = smartMTCFConfig.getFeatures()) != null) {
                                    features.getFTypeCombine();
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartMTCFConfig.nextRealCnt > 0 && smartMTCFConfig.getRealFeatureKeys() != null) {
                                    c19971412yL.h = c131tLIZ;
                                    c131tLIZ.LJIIIIZZ(smartMTCFConfig, c19971412yL);
                                }
                            }
                        }
                    }
                }
            }
        });
        RunnableC19972112yS runnableC19972112yS = new Runnable() { // from class: X.12yS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InputFeaturesConfig features;
                InputFeaturesConfig predict;
                C19972012yR c19972012yR = C19972412yV.LIZ;
                if (!c19972012yR.e) {
                    c19972012yR.e = true;
                    if (!C19972312yU.LIZIZ) {
                        C19972312yU.LIZ = (SmartBlockPredictionConfig) ABManager.getInstance().getValueSafely(true, "smart_block_prediction", 31744, SmartBlockPredictionConfig.class, null);
                        C19972312yU.LIZIZ = true;
                    }
                    SmartBlockPredictionConfig smartBlockPredictionConfig = C19972312yU.LIZ;
                    if (smartBlockPredictionConfig != null) {
                        c19972012yR.f = smartBlockPredictionConfig;
                        c19972012yR.f4026m = smartBlockPredictionConfig.runDelay;
                        String scene = smartBlockPredictionConfig.getScene();
                        if (scene == null) {
                            scene = "smart_block_prediction";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19972012yR.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartBlockPredictionConfig.toSmartServiceConfig(scene));
                            if (c19972012yR.enable()) {
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("play_stop", c19972012yR);
                                iMLCommonService.addCommonEventListener("play_first_frame", c19972012yR);
                                OneSmartDataTrackConfig track = smartBlockPredictionConfig.getTrack();
                                if ((track == null || (predict = track.getPredict()) == null || predict.getFTypeCombine() == null) && (features = smartBlockPredictionConfig.getFeatures()) != null) {
                                    features.getFTypeCombine();
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartBlockPredictionConfig.nextRealCnt > 0 && smartBlockPredictionConfig.getRealFeatureKeys() != null) {
                                    c19972012yR.h = c131tLIZ;
                                    c131tLIZ.LJIIIIZZ(smartBlockPredictionConfig, c19972012yR);
                                }
                            }
                        }
                    }
                }
            }
        };
        boolean z3 = false;
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_block_prediction")) {
            z = false;
        } else {
            z = true;
        }
        C19946012uF.LIZIZ(runnableC19972112yS, z);
        C131J c131j = new Runnable() { // from class: X.131J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z4;
                C131I c131i = C130R.LIZ;
                if (!c131i.e) {
                    c131i.e = true;
                    if (!C131O.LIZIZ) {
                        C131O.LIZ = (SmartFollowTabPreloadConfig) ABManager.getInstance().getValueSafely(true, "smart_follow_tab_preload", 31744, SmartFollowTabPreloadConfig.class, null);
                        C131O.LIZIZ = true;
                    }
                    SmartFollowTabPreloadConfig smartFollowTabPreloadConfig = C131O.LIZ;
                    if (smartFollowTabPreloadConfig != null) {
                        c131i.f = smartFollowTabPreloadConfig;
                        c131i.n = smartFollowTabPreloadConfig.getPreloadEnvDelay();
                        if (!c131i.f4038m) {
                            smartFollowTabPreloadConfig.setPreloadEnvDelay(-1);
                        }
                        String scene = smartFollowTabPreloadConfig.getScene();
                        if (scene == null) {
                            scene = "smart_follow_tab_preload";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c131i.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartFollowTabPreloadConfig.toSmartServiceConfig(scene));
                            if (c131i.enable()) {
                                c131i.i = smartFollowTabPreloadConfig.threshold;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(scene);
                                sb.append("_last_run_ms");
                                String strRelease = StringBuilderCache.release(sb);
                                c131i.o = strRelease;
                                c131i.k = C199926134f.LJ(strRelease, 0L);
                                c131i.j = smartFollowTabPreloadConfig.getRealWaitTimeMs();
                                if (smartFollowTabPreloadConfig.getTrack() != null) {
                                    z4 = true;
                                } else {
                                    z4 = false;
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null) {
                                    c131i.h = c131tLIZ;
                                    SmartSceneMonitorConfig monitor = smartFollowTabPreloadConfig.getMonitor();
                                    if (monitor != null) {
                                        monitor.setNeedSave(true);
                                    }
                                    if (smartFollowTabPreloadConfig.nextRealCnt == 0) {
                                        smartFollowTabPreloadConfig.nextRealCnt = 1;
                                    }
                                    c131tLIZ.LJIIIIZZ(smartFollowTabPreloadConfig, c131i);
                                } else {
                                    if (z4) {
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("lastRunTimeMs:");
                                    sb2.append(c131i.k);
                                    StringBuilderCache.release(sb2);
                                }
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("enter_follow_tab", c131i);
                                iMLCommonService.addCommonEventListener("app_enter_background", c131i);
                                if (c131i.k > 0 && c131i.j > 0 && System.currentTimeMillis() - c131i.k > c131i.j) {
                                    c131i.LJIILJJIL(2);
                                }
                                StringBuilder sb22 = StringBuilderCache.get();
                                sb22.append("lastRunTimeMs:");
                                sb22.append(c131i.k);
                                StringBuilderCache.release(sb22);
                            }
                        }
                    }
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_follow_tab_preload")) {
            z2 = false;
        } else {
            z2 = true;
        }
        C19946012uF.LIZIZ(c131j, z2);
        RunnableC199901133g runnableC199901133g = new Runnable() { // from class: X.133g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float maxLufs;
                float minLufs;
                C199900133f c199900133f = C130P.LIZ;
                if (!c199900133f.e) {
                    c199900133f.e = true;
                    C199902133h.LIZ.getClass();
                    if (!C199902133h.LIZJ) {
                        IABParcelWrapperService.LIZ.getClass();
                        SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig = (SmartVolumeAdjustmentConfig) C887703Se.LIZ().LIZIZ(false, C199902133h.class, SmartVolumeAdjustmentConfig.class, null);
                        if (smartVolumeAdjustmentConfig == null) {
                            smartVolumeAdjustmentConfig = (SmartVolumeAdjustmentConfig) ABManager.getInstance().getValueSafely(true, "smart_volume_adjustment", 31744, SmartVolumeAdjustmentConfig.class, null);
                        }
                        C199902133h.LIZIZ = smartVolumeAdjustmentConfig;
                        C199902133h.LIZJ = true;
                    }
                    SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig2 = C199902133h.LIZIZ;
                    if (smartVolumeAdjustmentConfig2 != null) {
                        c199900133f.f = smartVolumeAdjustmentConfig2;
                        c199900133f.k = smartVolumeAdjustmentConfig2.runDelay;
                        String scene = smartVolumeAdjustmentConfig2.getScene();
                        if (scene == null) {
                            scene = "smart_volume_adjustment";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c199900133f.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartVolumeAdjustmentConfig2.toSmartServiceConfig(scene));
                            if (c199900133f.enable()) {
                                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig3 = c199900133f.f;
                                if (smartVolumeAdjustmentConfig3 != null) {
                                    maxLufs = smartVolumeAdjustmentConfig3.getMaxLufs();
                                } else {
                                    maxLufs = c199900133f.n;
                                }
                                c199900133f.n = maxLufs;
                                SmartVolumeAdjustmentConfig smartVolumeAdjustmentConfig4 = c199900133f.f;
                                if (smartVolumeAdjustmentConfig4 != null) {
                                    minLufs = smartVolumeAdjustmentConfig4.getMinLufs();
                                } else {
                                    minLufs = c199900133f.o;
                                }
                                c199900133f.o = minLufs;
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener("play_first_frame", c199900133f);
                            }
                        }
                    }
                }
            }
        };
        if (zLIZIZ || ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_volume_adjustment")) {
            z3 = true;
        }
        C19946012uF.LIZIZ(runnableC199901133g, z3);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19981312zw.LIZ.LJIILJJIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12yI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19971012yH c19971012yH = C19971312yK.LIZ;
                if (!c19971012yH.e) {
                    c19971012yH.e = true;
                    if (!C19971212yJ.LIZIZ) {
                        C19971212yJ.LIZ = (SmartBrightnessConfig) ABManager.getInstance().getValueSafely(true, "smart_brightness", 31744, SmartBrightnessConfig.class, null);
                        C19971212yJ.LIZIZ = true;
                    }
                    SmartBrightnessConfig smartBrightnessConfig = C19971212yJ.LIZ;
                    if (smartBrightnessConfig != null) {
                        c19971012yH.f = smartBrightnessConfig;
                        c19971012yH.k = smartBrightnessConfig.runDelay;
                        String scene = smartBrightnessConfig.getScene();
                        if (scene == null) {
                            scene = "smart_brightness";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19971012yH.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartBrightnessConfig.toSmartServiceConfig(scene));
                            if (c19971012yH.enable()) {
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener("play_first_frame", c19971012yH);
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.131D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C131C c131c = C130A.LIZ;
                if (!c131c.e) {
                    c131c.e = true;
                    if (!C131G.LIZIZ) {
                        C131G.LIZ = (SmartMyTabPreloadConfig) ABManager.getInstance().getValueSafely(true, "smart_my_tab_preload", 31744, SmartMyTabPreloadConfig.class, null);
                        C131G.LIZIZ = true;
                    }
                    SmartMyTabPreloadConfig smartMyTabPreloadConfig = C131G.LIZ;
                    if (smartMyTabPreloadConfig != null) {
                        c131c.f = smartMyTabPreloadConfig;
                        c131c.n = smartMyTabPreloadConfig.getPreloadEnvDelay();
                        if (!c131c.f4037m) {
                            smartMyTabPreloadConfig.setPreloadEnvDelay(-1);
                        }
                        String scene = smartMyTabPreloadConfig.getScene();
                        if (scene == null) {
                            scene = "smart_my_tab_preload";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c131c.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartMyTabPreloadConfig.toSmartServiceConfig(scene));
                            if (c131c.enable()) {
                                c131c.i = smartMyTabPreloadConfig.threshold;
                                c131c.j = smartMyTabPreloadConfig.getRealWaitTimeMs();
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("enter_my_tab", c131c);
                                iMLCommonService.addCommonEventListener("app_enter_background", c131c);
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null) {
                                    c131c.h = c131tLIZ;
                                    if (c131c.j > 0) {
                                        if (smartMyTabPreloadConfig.nextRealCnt == 0) {
                                            smartMyTabPreloadConfig.nextRealCnt = 1;
                                        }
                                        SmartSceneMonitorConfig monitor = smartMyTabPreloadConfig.getMonitor();
                                        if (monitor != null) {
                                            monitor.setNeedSave(true);
                                        }
                                        c131tLIZ.LJIIIIZZ(smartMyTabPreloadConfig, c131c);
                                    }
                                }
                                if (smartMyTabPreloadConfig.getTrack() != null || c131c.h != null) {
                                    c131c.LJIILJJIL(2);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C130M.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.1318
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String scene;
                AnonymousClass1317 anonymousClass1317 = C19981612zz.LIZ;
                if (!anonymousClass1317.e) {
                    anonymousClass1317.e = true;
                    if (!AnonymousClass1319.LIZ) {
                        AnonymousClass1319.LIZIZ = (SmartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel) ABManager.getInstance().getValueSafely(true, "interactive_notice_preload_ml", 31744, SmartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel.class, null);
                        AnonymousClass1319.LIZ = true;
                    }
                    SmartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel = AnonymousClass1319.LIZIZ;
                    if (smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel != null) {
                        anonymousClass1317.g = smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel;
                        String scene2 = smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel.getScene();
                        if (scene2 == null) {
                            scene2 = "smart_interactive_notice_preload";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene2);
                        if (smartServiceLIZIZ != null) {
                            anonymousClass1317.i = smartServiceLIZIZ;
                            smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel.setScene(scene2);
                            smartServiceLIZIZ.LJFF(smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel.toSmartServiceConfig(scene2));
                            anonymousClass1317.l = smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel;
                            if (anonymousClass1317.enable()) {
                                anonymousClass1317.f4036m = smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel.threshold;
                                OneSmartDataTrackConfig track = smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel.getTrack();
                                if (track != null) {
                                    scene = track.getScene();
                                } else {
                                    scene = null;
                                }
                                anonymousClass1317.k = scene;
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener("exit_from_homepage_notification", anonymousClass1317);
                                C131T c131tLIZ = C19951012v3.LIZ(scene2);
                                if (c131tLIZ != null) {
                                    anonymousClass1317.j = c131tLIZ;
                                    if (smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel.nextRealCnt == 0) {
                                        smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel.nextRealCnt = 1;
                                    }
                                    c131tLIZ.LJIIIIZZ(smartInteractiveNoticePreloadExperiment$SmartInteractiveNoticePreloadMLModel, anonymousClass1317);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.133O
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C133P c133p = C19980912zs.LIZ;
                if (!c133p.e) {
                    c133p.e = true;
                    if (!C133R.LIZIZ) {
                        C133R.LIZ = (SmartTaskVolumeAdjustmentConfig) ABManager.getInstance().getValueSafely(true, "smart_task_volume_adjustment", 31744, SmartTaskVolumeAdjustmentConfig.class, null);
                        C133R.LIZIZ = true;
                    }
                    SmartTaskVolumeAdjustmentConfig smartTaskVolumeAdjustmentConfig = C133R.LIZ;
                    if (smartTaskVolumeAdjustmentConfig != null) {
                        c133p.f = smartTaskVolumeAdjustmentConfig;
                        c133p.k = smartTaskVolumeAdjustmentConfig.runDelay;
                        String scene = smartTaskVolumeAdjustmentConfig.getScene();
                        if (scene == null) {
                            scene = "smart_task_volume_adjustment";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c133p.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartTaskVolumeAdjustmentConfig.toSmartServiceConfig(scene));
                            if (c133p.enable()) {
                                c133p.l = smartTaskVolumeAdjustmentConfig.getDefaultVolumeCoefficient();
                                c133p.f4053m = smartTaskVolumeAdjustmentConfig.getMinVolumeCoefficient();
                                c133p.n = smartTaskVolumeAdjustmentConfig.getMaxVolumeCoefficient();
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener("task_page_visible_2", c133p);
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12wu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19962412wt c19962412wt = C19962912wy.LIZ;
                if (!c19962412wt.e) {
                    c19962412wt.e = true;
                    if (!C19962812wx.LIZIZ) {
                        C19962812wx.LIZ = (SmartShowTimeStrategyConfig) ABManager.getInstance().getValueSafely(true, "smart_show_time_strategy_service", 31744, SmartShowTimeStrategyConfig.class, null);
                        C19962812wx.LIZIZ = true;
                    }
                    SmartShowTimeStrategyConfig smartShowTimeStrategyConfig = C19962812wx.LIZ;
                    if (smartShowTimeStrategyConfig != null) {
                        c19962412wt.f = smartShowTimeStrategyConfig;
                        String scene = smartShowTimeStrategyConfig.getScene();
                        if (scene == null) {
                            scene = "smart_show_time_strategy";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19962412wt.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartShowTimeStrategyConfig.toSmartServiceConfig(scene));
                            if (c19962412wt.enable()) {
                                c19962412wt.i = smartShowTimeStrategyConfig.getTriggerMode();
                                c19962412wt.n = smartShowTimeStrategyConfig.runDelay;
                                c19962412wt.r = smartShowTimeStrategyConfig.getNeedAutoCallback();
                                c19962412wt.s = smartShowTimeStrategyConfig.getUseHistoryInfo();
                                int i = c19962412wt.i;
                                if (i != 0) {
                                    if (i != 1) {
                                        if (i == 2) {
                                            MLCommonService.Companion.getClass();
                                            IMLCommonService iMLCommonService = C03W1.LIZ;
                                            iMLCommonService.addCommonEventListener("play_first_frame", c19962412wt);
                                            iMLCommonService.addCommonEventListener("app_background", c19962412wt);
                                            c19962412wt.f4013m = smartShowTimeStrategyConfig.getInnerSampleInterval();
                                        }
                                    } else {
                                        MLCommonService.Companion.getClass();
                                        C03W1.LIZ.addCommonEventListener("app_background", c19962412wt);
                                        c19962412wt.l = smartShowTimeStrategyConfig.getSampleInterval();
                                        c19962412wt.o = C20010613Bd.LIZ().scheduleWithFixedDelay(c19962412wt.p, c19962412wt.n, c19962412wt.l, TimeUnit.MILLISECONDS);
                                    }
                                } else {
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.addCommonEventListener("play_first_frame", c19962412wt);
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartShowTimeStrategyConfig.getRealFeatureKeys() != null) {
                                    c19962412wt.h = c131tLIZ;
                                    c131tLIZ.LJIIIIZZ(smartShowTimeStrategyConfig, c19962412wt);
                                }
                                if (c19962412wt.s) {
                                    MLCommonService.Companion.getClass();
                                    IMLCommonService iMLCommonService2 = C03W1.LIZ;
                                    iMLCommonService2.addCommonEventListener("long_sign_in_pop_show", c19962412wt);
                                    iMLCommonService2.addCommonEventListener("long_sign_in_pop_click", c19962412wt);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass1305.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12z3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19976112z6.LIZ.LJIILJJIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19981212zv.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C130L.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12yr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19974512yq.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C130O.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.137Y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Collection<String> collectionEmptyList;
                Map<String, SmartClientLLMConfig.SceneConfig> sceneConfigMap;
                SmartClientLLMServiceImpl smartClientLLMServiceImpl = C200000137b.LIZ;
                if (!smartClientLLMServiceImpl.e) {
                    smartClientLLMServiceImpl.e = true;
                    if (!C137Z.LIZIZ) {
                        C137Z.LIZ = (SmartClientLLMConfig) ABManager.getInstance().getValueSafely(true, "smart_client_llm", 31744, SmartClientLLMConfig.class, null);
                        C137Z.LIZIZ = true;
                    }
                    SmartClientLLMConfig smartClientLLMConfig = C137Z.LIZ;
                    if (smartClientLLMConfig != null) {
                        smartClientLLMServiceImpl.f = smartClientLLMConfig;
                        smartClientLLMServiceImpl.n = smartClientLLMConfig.getForceDelete();
                        SmartClientLLMConfig smartClientLLMConfig2 = smartClientLLMServiceImpl.f;
                        if (smartClientLLMConfig2 == null || (sceneConfigMap = smartClientLLMConfig2.getSceneConfigMap()) == null || (collectionEmptyList = sceneConfigMap.keySet()) == null) {
                            collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
                        }
                        for (String str : collectionEmptyList) {
                            if (StringExtKt.isNotNullOrEmpty(str)) {
                                smartClientLLMServiceImpl.k.add(str);
                            }
                        }
                        SmartServiceManager.Companion companion = SmartServiceManager.Companion;
                        companion.instance().LIZ("app_background", smartClientLLMServiceImpl);
                        companion.instance().LIZ("play_first_frame", smartClientLLMServiceImpl);
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12ze
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19981512zy.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19981412zx.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12sx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19937812sv.LIZ("emergency");
            }
        }, zLIZIZ);
    }

    public static void LIZIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        boolean zLIZIZ = TeenQualityServiceProxy.INSTANCE.LIZIZ();
        C136K c136k = new Runnable() { // from class: X.136K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartPlaytimePredictService.Companion.getClass();
                C136J.LIZ.checkAndInit();
            }
        };
        boolean z12 = false;
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_playtime_predict_config_v2")) {
            z = false;
        } else {
            z = true;
        }
        C19946012uF.LIZIZ(c136k, z);
        AnonymousClass1301 anonymousClass1301 = new Runnable() { // from class: X.1301
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnonymousClass1302 anonymousClass1302 = AnonymousClass1300.LIZ;
                if (!anonymousClass1302.e) {
                    anonymousClass1302.e = true;
                    if (!AnonymousClass1304.LIZIZ) {
                        AnonymousClass1304.LIZ = (SmartModelPlaySelectionConfig) ABManager.getInstance().getValueSafely(true, "smart_model_play_selection", 31744, SmartModelPlaySelectionConfig.class, null);
                        AnonymousClass1304.LIZIZ = true;
                    }
                    SmartModelPlaySelectionConfig smartModelPlaySelectionConfig = AnonymousClass1304.LIZ;
                    if (smartModelPlaySelectionConfig != null) {
                        anonymousClass1302.f = smartModelPlaySelectionConfig;
                        String scene = smartModelPlaySelectionConfig.getScene();
                        if (scene == null) {
                            scene = "smart_model_play_selection";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            anonymousClass1302.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartModelPlaySelectionConfig.toSmartServiceConfig(scene));
                        }
                    }
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_model_play_selection")) {
            z2 = false;
        } else {
            z2 = true;
        }
        C19946012uF.LIZIZ(anonymousClass1301, z2);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.132Q
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C199882132n c199882132n = C130I.LIZ;
                if (!c199882132n.e) {
                    c199882132n.e = true;
                    if (!C132R.LIZIZ) {
                        C132R.LIZ = (SmartSuperResolutionConfig) ABManager.getInstance().getValueSafely(true, "smart_super_resolution_predict", 31744, SmartSuperResolutionConfig.class, null);
                        C132R.LIZIZ = true;
                    }
                    SmartSuperResolutionConfig smartSuperResolutionConfig = C132R.LIZ;
                    if (smartSuperResolutionConfig != null) {
                        c199882132n.f = smartSuperResolutionConfig;
                        String scene = smartSuperResolutionConfig.getScene();
                        if (scene == null) {
                            scene = "smart_super_resolution_predict";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c199882132n.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartSuperResolutionConfig.toSmartServiceConfig(scene));
                            if (c199882132n.enable()) {
                                c199882132n.k = smartSuperResolutionConfig.threshold;
                                c199882132n.f4043m = smartSuperResolutionConfig.getSamePredictGapTime();
                                c199882132n.s = smartSuperResolutionConfig.getFixLastResult();
                                c199882132n.f4044t = smartSuperResolutionConfig.isNativeRule();
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("play_stop", c199882132n);
                                SmartSuperResolutionConfig smartSuperResolutionConfig2 = c199882132n.f;
                                if (smartSuperResolutionConfig2 != null && smartSuperResolutionConfig2.getAdjustByVvGap() == 1) {
                                    iMLCommonService.addCommonEventListener("video_play_quality", c199882132n);
                                }
                                iMLCommonService.addCommonEventListener("app_enter_background", c199882132n);
                                iMLCommonService.addCommonEventListener("play_prepare", c199882132n);
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartSuperResolutionConfig.nextRealCnt > 0 && smartSuperResolutionConfig.getRealFeatureKeys() != null) {
                                    c199882132n.j = c131tLIZ;
                                    c131tLIZ.LJIIIIZZ(smartSuperResolutionConfig, c199882132n);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        RunnableC199831130o runnableC199831130o = new Runnable() { // from class: X.130o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C131T c131tLIZ;
                C199830130n c199830130n = C130J.LIZ;
                if (!c199830130n.e) {
                    c199830130n.e = true;
                    if (!C199832130p.LIZIZ) {
                        C199832130p.LIZ = (SmartSuperResolutionV2Config) ABManager.getInstance().getValueSafely(true, "smart_super_resolution_predict_v2", 31744, SmartSuperResolutionV2Config.class, null);
                        C199832130p.LIZIZ = true;
                    }
                    SmartSuperResolutionV2Config smartSuperResolutionV2Config = C199832130p.LIZ;
                    if (smartSuperResolutionV2Config != null) {
                        c199830130n.f = smartSuperResolutionV2Config;
                        String scene = smartSuperResolutionV2Config.getScene();
                        if (scene == null) {
                            scene = "smart_super_resolution_predict_v2";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c199830130n.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartSuperResolutionV2Config.toSmartServiceConfig(scene));
                            if (c199830130n.enable() && (c131tLIZ = C19951012v3.LIZ(scene)) != null && smartSuperResolutionV2Config.nextRealCnt > 0) {
                                if (smartSuperResolutionV2Config.getRealTriggerType() == 200) {
                                    smartSuperResolutionV2Config.setRealTriggerType(103);
                                }
                                c131tLIZ.LJIIIIZZ(smartSuperResolutionV2Config, c199830130n);
                            }
                        }
                    }
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_super_resolution_predict_v2")) {
            z3 = false;
        } else {
            z3 = true;
        }
        C19946012uF.LIZIZ(runnableC199831130o, z3);
        RunnableC19967112xe runnableC19967112xe = new Runnable() { // from class: X.12xe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeatureCombineTypeConfig fTypeCombine;
                InputFeaturesConfig predict;
                C19967012xd c19967012xd = C19967412xh.LIZ;
                if (!c19967012xd.e) {
                    c19967012xd.e = true;
                    if (!C19967312xg.LIZIZ) {
                        C19967312xg.LIZ = (SmartAppExitModelConfig) ABManager.getInstance().getValueSafely(true, "smart_app_exit_predict", 31744, SmartAppExitModelConfig.class, null);
                        C19967312xg.LIZIZ = true;
                    }
                    SmartAppExitModelConfig smartAppExitModelConfig = C19967312xg.LIZ;
                    if (smartAppExitModelConfig != null) {
                        c19967012xd.f = smartAppExitModelConfig;
                        String scene = smartAppExitModelConfig.getScene();
                        if (scene == null) {
                            scene = "smart_app_exit_predict";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19967012xd.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartAppExitModelConfig.toSmartServiceConfig(scene));
                            if (c19967012xd.enable()) {
                                C19961712wm c19961712wm = C19961712wm.LIZIZ;
                                int backgroundTime = smartAppExitModelConfig.getBackgroundTime();
                                c19961712wm.getClass();
                                if (backgroundTime > 5000) {
                                    C19961712wm.LIZJ = backgroundTime;
                                }
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("homepage_resume", c19967012xd);
                                iMLCommonService.addCommonEventListener("homepage_stop", c19967012xd);
                                iMLCommonService.addCommonEventListener("play_resume", c19967012xd);
                                iMLCommonService.addCommonEventListener("play_prepare", c19967012xd);
                                iMLCommonService.addCommonEventListener("app_background", c19967012xd);
                                iMLCommonService.addCommonEventListener("app_restart", c19967012xd);
                                OneSmartDataTrackConfig track = smartAppExitModelConfig.getTrack();
                                if (track == null || (predict = track.getPredict()) == null || (fTypeCombine = predict.getFTypeCombine()) == null) {
                                    InputFeaturesConfig features = smartAppExitModelConfig.getFeatures();
                                    if (features != null) {
                                        fTypeCombine = features.getFTypeCombine();
                                    } else {
                                        fTypeCombine = null;
                                    }
                                }
                                c19967012xd.f4020m = fTypeCombine;
                                if (smartAppExitModelConfig.getOpenForTrack()) {
                                    iMLCommonService.addCommonEventListener("play_first_frame", c19967012xd);
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartAppExitModelConfig.nextRealCnt > 0) {
                                    c19967012xd.n = c131tLIZ;
                                    SmartSceneMonitorConfig monitor = smartAppExitModelConfig.getMonitor();
                                    if (monitor != null) {
                                        monitor.setNeedSave(true);
                                    }
                                    c131tLIZ.LJIIIIZZ(smartAppExitModelConfig, c19967012xd);
                                }
                            }
                        }
                    }
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_app_exit_predict")) {
            z4 = false;
        } else {
            z4 = true;
        }
        C19946012uF.LIZIZ(runnableC19967112xe, z4);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C19938512t2 c19938512t2 = C19938612t3.LIZ;
                if (c19938512t2.enable()) {
                    PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).registerMessageHandler("SmartAppExitPredict", new PTYMessageHandler() { // from class: com.ss.android.ugc.aweme.ml.impl.app_exit.SmartAppExitPredictServiceV2Impl$checkAndInit$1
                        @Override // com.bytedance.pitaya.api.PTYMessageHandler
                        public JSONObject onMessage(JSONObject message) {
                            Intrinsics.checkNotNullParameter(message, "message");
                            System.currentTimeMillis();
                            long jOptLong = message.optLong("timestamp");
                            message.optInt("predict_cnt");
                            int iOptInt = message.optInt("error_code");
                            int iOptInt2 = message.optInt("label");
                            JSONArray jSONArrayOptJSONArray = message.optJSONArray("score_map");
                            if (jSONArrayOptJSONArray == null) {
                                jSONArrayOptJSONArray = null;
                            }
                            int iOptInt3 = message.optInt("target");
                            c19938512t2.getClass();
                            SmartOutputData smartOutputData = c19938512t2.e;
                            smartOutputData.LJ = iOptInt;
                            if (iOptInt != 0) {
                                smartOutputData.LIZ = GeckoXAdapter.INVALID_BUCKET_ID;
                                smartOutputData.LIZIZ = null;
                            } else {
                                smartOutputData.LIZ = String.valueOf(iOptInt2);
                                if (jSONArrayOptJSONArray != null) {
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    int length = jSONArrayOptJSONArray.length();
                                    for (int i = 0; i < length; i++) {
                                        linkedHashMap.put(String.valueOf(i), Float.valueOf((float) jSONArrayOptJSONArray.optDouble(i)));
                                    }
                                    c19938512t2.e.LIZIZ = linkedHashMap;
                                }
                            }
                            c19938512t2.e.LIZLLL = MapsKt__MapsKt.mutableMapOf(new Pair("timestamp", Long.valueOf(jOptLong)), new Pair("target", Integer.valueOf(iOptInt3)));
                            if (iOptInt2 != 1 && iOptInt2 != 2) {
                                return null;
                            }
                            C19938512t2 c19938512t22 = c19938512t2;
                            c19938512t22.LJIIIIZZ(c19938512t22.e);
                            return null;
                        }
                    });
                }
            }
        }, zLIZIZ);
        RunnableC19950712v0 runnableC19950712v0 = new Runnable() { // from class: X.12v0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String scene;
                C19964612xF c19964612xF = C19950912v2.LIZ;
                if (!c19964612xF.e) {
                    c19964612xF.e = true;
                    if (!C19950812v1.LIZIZ) {
                        C19950812v1.LIZ = (SmartSquareExitPredictConfig) ABManager.getInstance().getValueSafely(true, "smart_square_exit_predict", 31744, SmartSquareExitPredictConfig.class, null);
                        C19950812v1.LIZIZ = true;
                    }
                    SmartSquareExitPredictConfig smartSquareExitPredictConfig = C19950812v1.LIZ;
                    if (smartSquareExitPredictConfig != null) {
                        c19964612xF.f = smartSquareExitPredictConfig;
                        c19964612xF.l = smartSquareExitPredictConfig.getPredictTarget();
                        SmartSquareExitPredictConfig smartSquareExitPredictConfig2 = c19964612xF.f;
                        if (smartSquareExitPredictConfig2 == null || (scene = smartSquareExitPredictConfig2.getScene()) == null) {
                            scene = "smart_square_exit_predict";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19964612xF.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartSquareExitPredictConfig.toSmartServiceConfig(scene));
                            if (c19964612xF.enable()) {
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("enter_homepage_square", c19964612xF);
                                iMLCommonService.addCommonEventListener("exit_homepage_square", c19964612xF);
                                iMLCommonService.addCommonEventListener("square_inner_back", c19964612xF);
                                iMLCommonService.addCommonEventListener("square_outer_refresh", c19964612xF);
                                iMLCommonService.addCommonEventListener("c2_feed_scroll_idel", c19964612xF);
                                if (C19950112uu.LIZJ && !C19950112uu.LIZIZ) {
                                    C19950112uu.LIZIZ = true;
                                    Intrinsics.checkNotNullParameter(C19949912us.LIZIZ, "<this>");
                                    String strLJFF = C199926134f.LJFF("square_history_info");
                                    if (strLJFF.length() != 0) {
                                        try {
                                            JSONArray jSONArray = new JSONArray(strLJFF);
                                            int length = jSONArray.length();
                                            for (int i = 0; i < length; i++) {
                                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                                                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                                                    C19949912us c19949912us = new C19949912us();
                                                    c19949912us.LIZJ(jSONObjectOptJSONObject);
                                                    C19949912us.LIZJ.addLast(c19949912us);
                                                }
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.fea.ext4.squ", "locon2", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null) {
                                    c19964612xF.k = c131tLIZ;
                                    c131tLIZ.LJIIIIZZ(smartSquareExitPredictConfig, c19964612xF);
                                }
                            }
                        }
                    }
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_square_exit_predict")) {
            z5 = false;
        } else {
            z5 = true;
        }
        C19946012uF.LIZIZ(runnableC19950712v0, z5);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C130C.LIZ.LJJ();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C130D.LIZ.LJJ();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19977812zN.LIZ.LJJ();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19977712zM.LIZ.LJIILJJIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.132d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartProfilePreloadService.Companion.getClass();
                C199871132c.LIZ.checkAndInit();
            }
        }, zLIZIZ);
        RunnableC199834130r runnableC199834130r = new Runnable() { // from class: X.130r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C199835130s c199835130s = C130F.LIZ;
                if (!c199835130s.e) {
                    c199835130s.e = true;
                    if (!C199841130y.LIZIZ) {
                        C199841130y.LIZ = (SmartRelatedPagePreloadConfig) ABManager.getInstance().getValueSafely(true, "smart_related_page_preload", 31744, SmartRelatedPagePreloadConfig.class, null);
                        C199841130y.LIZIZ = true;
                    }
                    SmartRelatedPagePreloadConfig smartRelatedPagePreloadConfig = C199841130y.LIZ;
                    if (smartRelatedPagePreloadConfig != null) {
                        c199835130s.f = smartRelatedPagePreloadConfig;
                        String scene = smartRelatedPagePreloadConfig.getScene();
                        if (scene == null) {
                            scene = "smart_related_page_preload";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c199835130s.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartRelatedPagePreloadConfig.toSmartServiceConfig(scene));
                            if (c199835130s.enable()) {
                                c199835130s.k = smartRelatedPagePreloadConfig.threshold;
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null) {
                                    c199835130s.j = c131tLIZ;
                                    if (smartRelatedPagePreloadConfig.getRealTriggerType() == 200) {
                                        smartRelatedPagePreloadConfig.setRealTriggerType(103);
                                    }
                                    c131tLIZ.LJIIIIZZ(smartRelatedPagePreloadConfig, c199835130s);
                                }
                            }
                        }
                    }
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_related_page_preload")) {
            z6 = false;
        } else {
            z6 = true;
        }
        C19946012uF.LIZIZ(runnableC199834130r, z6);
        RunnableC199837130u runnableC199837130u = new Runnable() { // from class: X.130u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C199836130t c199836130t = C130E.LIZ;
                if (!c199836130t.e) {
                    c199836130t.e = true;
                    if (!C199840130x.LIZIZ) {
                        C199840130x.LIZ = (SmartRelatedBarPreloadConfig) ABManager.getInstance().getValueSafely(true, "smart_related_bar_preload", 31744, SmartRelatedBarPreloadConfig.class, null);
                        C199840130x.LIZIZ = true;
                    }
                    SmartRelatedBarPreloadConfig smartRelatedBarPreloadConfig = C199840130x.LIZ;
                    if (smartRelatedBarPreloadConfig != null) {
                        c199836130t.f = smartRelatedBarPreloadConfig;
                        String scene = smartRelatedBarPreloadConfig.getScene();
                        if (scene == null) {
                            scene = "smart_related_bar_preload";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c199836130t.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartRelatedBarPreloadConfig.toSmartServiceConfig(scene));
                            if (c199836130t.enable()) {
                                c199836130t.k = smartRelatedBarPreloadConfig.threshold;
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null) {
                                    c199836130t.j = c131tLIZ;
                                    if (smartRelatedBarPreloadConfig.getRealTriggerType() == 200) {
                                        smartRelatedBarPreloadConfig.setRealTriggerType(103);
                                    }
                                    c131tLIZ.LJIIIIZZ(smartRelatedBarPreloadConfig, c199836130t);
                                }
                            }
                        }
                    }
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_related_bar_preload")) {
            z7 = false;
        } else {
            z7 = true;
        }
        C19946012uF.LIZIZ(runnableC199837130u, z7);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.1310
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C199842130z c199842130z = C130G.LIZ;
                if (!c199842130z.e) {
                    c199842130z.e = true;
                    if (!AnonymousClass1312.LIZIZ) {
                        AnonymousClass1312.LIZ = (SmartRelatedRecommendPreloadConfig) ABManager.getInstance().getValueSafely(true, "smart_related_rec_preload", 31744, SmartRelatedRecommendPreloadConfig.class, null);
                        AnonymousClass1312.LIZIZ = true;
                    }
                    SmartRelatedRecommendPreloadConfig smartRelatedRecommendPreloadConfig = AnonymousClass1312.LIZ;
                    if (smartRelatedRecommendPreloadConfig != null) {
                        c199842130z.f = smartRelatedRecommendPreloadConfig;
                        String scene = smartRelatedRecommendPreloadConfig.getScene();
                        if (scene == null) {
                            scene = "smart_related_rec_preload";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c199842130z.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartRelatedRecommendPreloadConfig.toSmartServiceConfig(scene));
                            if (c199842130z.enable()) {
                                c199842130z.k = smartRelatedRecommendPreloadConfig.threshold;
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null) {
                                    c199842130z.j = c131tLIZ;
                                    if (smartRelatedRecommendPreloadConfig.getRealTriggerType() == 200) {
                                        smartRelatedRecommendPreloadConfig.setRealTriggerType(103);
                                    }
                                    c131tLIZ.LJIIIIZZ(smartRelatedRecommendPreloadConfig, c199842130z);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12yf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19973312ye c19973312ye = C19973912yk.LIZ;
                if (!c19973312ye.e) {
                    c19973312ye.e = true;
                    if (!C19973612yh.LIZIZ) {
                        C19973612yh.LIZ = (SmartUserPageReqCntConfig) ABManager.getInstance().getValueSafely(true, "smart_user_page_req_cnt", 31744, SmartUserPageReqCntConfig.class, null);
                        C19973612yh.LIZIZ = true;
                    }
                    SmartUserPageReqCntConfig smartUserPageReqCntConfig = C19973612yh.LIZ;
                    if (smartUserPageReqCntConfig != null) {
                        c19973312ye.g = smartUserPageReqCntConfig;
                        String scene = smartUserPageReqCntConfig.getScene();
                        if (scene == null) {
                            scene = "smart_user_page_req_cnt";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19973312ye.h = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartUserPageReqCntConfig.toSmartServiceConfig(scene));
                            if (c19973312ye.enable()) {
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("enter_personal_detail", c19973312ye);
                                iMLCommonService.addCommonEventListener("exit_user_detail", c19973312ye);
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null) {
                                    c19973312ye.i = c131tLIZ;
                                    if (smartUserPageReqCntConfig.nextRealCnt == 0) {
                                        smartUserPageReqCntConfig.nextRealCnt = 1;
                                    }
                                    c131tLIZ.LJIIIIZZ(smartUserPageReqCntConfig, c19973312ye);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12yg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19973212yd c19973212yd = C19973812yj.LIZ;
                if (!c19973212yd.e) {
                    c19973212yd.e = true;
                    if (!C19973712yi.LIZIZ) {
                        C19973712yi.LIZ = (SmartMyPageReqCntConfig) ABManager.getInstance().getValueSafely(true, "smart_my_page_req_cnt", 31744, SmartMyPageReqCntConfig.class, null);
                        C19973712yi.LIZIZ = true;
                    }
                    SmartMyPageReqCntConfig smartMyPageReqCntConfig = C19973712yi.LIZ;
                    if (smartMyPageReqCntConfig != null) {
                        c19973212yd.g = smartMyPageReqCntConfig;
                        String scene = smartMyPageReqCntConfig.getScene();
                        if (scene == null) {
                            scene = "smart_my_page_req_cnt";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19973212yd.h = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartMyPageReqCntConfig.toSmartServiceConfig(scene));
                            if (c19973212yd.enable()) {
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("enter_my_tab", c19973212yd);
                                iMLCommonService.addCommonEventListener("exit_my_detail", c19973212yd);
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null) {
                                    c19973212yd.i = c131tLIZ;
                                    if (smartMyPageReqCntConfig.nextRealCnt == 0) {
                                        smartMyPageReqCntConfig.nextRealCnt = 1;
                                    }
                                    c131tLIZ.LJIIIIZZ(smartMyPageReqCntConfig, c19973212yd);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.132H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartVirtualPreloadService.Companion.getClass();
                C132G.LIZ.checkAndInit();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12xa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19966812xb.LIZ.LJIILJJIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12xT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19966112xU.LIZ.LJIILJJIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12y4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19969812y5.LIZ.LJIILJJIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.132N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String scene;
                boolean triggerOnce;
                int triggerLevel;
                List<Integer> listEmptyList;
                List<Integer> listEmptyList2;
                float reportSampleRate;
                C132M c132m = C19980612zp.LIZ;
                if (!c132m.e) {
                    c132m.e = true;
                    if (!C132O.LIZIZ) {
                        C132O.LIZ = (SmartPowerDowngradeConfig) ABManager.getInstance().getValueSafely(true, "smart_power_downgrade_service", 31744, SmartPowerDowngradeConfig.class, null);
                        C132O.LIZIZ = true;
                    }
                    SmartPowerDowngradeConfig smartPowerDowngradeConfig = C132O.LIZ;
                    if (smartPowerDowngradeConfig != null) {
                        c132m.f = smartPowerDowngradeConfig;
                        if (!(true ^ smartPowerDowngradeConfig.getRecordEnable())) {
                            SmartPowerDowngradeConfig smartPowerDowngradeConfig2 = c132m.f;
                            if (smartPowerDowngradeConfig2 == null || (scene = smartPowerDowngradeConfig2.getScene()) == null) {
                                scene = "smart_power_downgrade_service";
                            }
                            SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                            if (smartServiceLIZIZ != null) {
                                c132m.g = smartServiceLIZIZ;
                                smartServiceLIZIZ.LJFF(smartPowerDowngradeConfig.toSmartServiceConfig(scene));
                                SmartPowerDowngradeConfig smartPowerDowngradeConfig3 = c132m.f;
                                if (smartPowerDowngradeConfig3 != null) {
                                    triggerOnce = smartPowerDowngradeConfig3.getTriggerOnce();
                                } else {
                                    triggerOnce = false;
                                }
                                c132m.p = triggerOnce;
                                SmartPowerDowngradeConfig smartPowerDowngradeConfig4 = c132m.f;
                                if (smartPowerDowngradeConfig4 != null) {
                                    triggerLevel = smartPowerDowngradeConfig4.getTriggerLevel();
                                } else {
                                    triggerLevel = 30;
                                }
                                c132m.n = triggerLevel;
                                SmartPowerDowngradeConfig smartPowerDowngradeConfig5 = c132m.f;
                                if (smartPowerDowngradeConfig5 == null || (listEmptyList = smartPowerDowngradeConfig5.getSafeLevelThresholdListDown()) == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                c132m.l = listEmptyList;
                                SmartPowerDowngradeConfig smartPowerDowngradeConfig6 = c132m.f;
                                if (smartPowerDowngradeConfig6 == null || (listEmptyList2 = smartPowerDowngradeConfig6.getSafeLevelThresholdListUp()) == null) {
                                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                                }
                                c132m.f4041m = listEmptyList2;
                                SmartPowerDowngradeConfig smartPowerDowngradeConfig7 = c132m.f;
                                if (smartPowerDowngradeConfig7 != null) {
                                    reportSampleRate = smartPowerDowngradeConfig7.getReportSampleRate();
                                } else {
                                    reportSampleRate = 0.5f;
                                }
                                c132m.r = reportSampleRate;
                                if (c132m.enable()) {
                                    MLCommonService.Companion.getClass();
                                    IMLCommonService iMLCommonService = C03W1.LIZ;
                                    iMLCommonService.addCommonEventListener("play_first_frame", c132m);
                                    iMLCommonService.addCommonEventListener("app_background", c132m);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C135D c135d = new Runnable() { // from class: X.135D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean dataTrackEnable;
                C135B c135b = C130Q.LIZ;
                if (!c135b.e) {
                    c135b.e = true;
                    if (!C135G.LIZIZ) {
                        C135G.LIZ = (SmartXiaoyiCardRankConfig) ABManager.getInstance().getValueSafely(true, "smart_xiaoyi_card_rank_service", 31744, SmartXiaoyiCardRankConfig.class, null);
                        C135G.LIZIZ = true;
                    }
                    SmartXiaoyiCardRankConfig smartXiaoyiCardRankConfig = C135G.LIZ;
                    boolean reportEnable = false;
                    if (smartXiaoyiCardRankConfig == null) {
                        if (C135E.LIZ()) {
                            C199926134f.LJIIIZ("xiaoyi_card_data_track_enable", false);
                            C199926134f.LJIIIZ("xiaoyi_card_already_shown", false);
                            return;
                        }
                        return;
                    }
                    c135b.f = smartXiaoyiCardRankConfig;
                    String scene = smartXiaoyiCardRankConfig.getScene();
                    if (scene == null) {
                        scene = "smart_xiaoyi_card_rank_service";
                    }
                    SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                    if (smartServiceLIZIZ == null) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    smartServiceLIZIZ.LJFF(smartXiaoyiCardRankConfig.toSmartServiceConfig(scene));
                    SmartXiaoyiCardRankConfig smartXiaoyiCardRankConfig2 = c135b.f;
                    if (smartXiaoyiCardRankConfig2 != null) {
                        dataTrackEnable = smartXiaoyiCardRankConfig2.getDataTrackEnable();
                    } else {
                        dataTrackEnable = false;
                    }
                    ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
                    C199926134f.LJIIIZ("xiaoyi_card_data_track_enable", dataTrackEnable);
                    if (c135b.enable()) {
                        MLCommonService.Companion.getClass();
                        IMLCommonService iMLCommonService = C03W1.LIZ;
                        iMLCommonService.addCommonEventListener("app_background", c135b);
                        iMLCommonService.addCommonEventListener("play_first_frame", c135b);
                    }
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    boolean z13 = C20011013Bh.LIZ;
                    SmartXiaoyiCardRankConfig smartXiaoyiCardRankConfig3 = c135b.f;
                    if (smartXiaoyiCardRankConfig3 != null) {
                        reportEnable = smartXiaoyiCardRankConfig3.getReportEnable();
                    }
                    c135b.g = reportEnable;
                    if (!reportEnable) {
                        return;
                    }
                    c135b.h = new C135F();
                    SmartXiaoyiCardRankConfig smartXiaoyiCardRankConfig4 = c135b.f;
                    if (smartXiaoyiCardRankConfig4 != null) {
                        smartXiaoyiCardRankConfig4.getReportRatio();
                    }
                    C135F c135f = c135b.h;
                    if (c135f == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("reportDataObject");
                        c135f = null;
                    }
                    c135f.LIZ = jCurrentTimeMillis2;
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_xiaoyi_card_rank_service")) {
            z8 = false;
        } else {
            z8 = true;
        }
        C19946012uF.LIZIZ(c135d, z8);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.135O
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C135N c135n = C19980712zq.LIZ;
                if (!c135n.e) {
                    c135n.e = true;
                    if (!C135S.LIZIZ) {
                        C135S.LIZ = (SmartAppStartPredictConfig) ABManager.getInstance().getValueSafely(true, "smart_app_start_predict", 31744, SmartAppStartPredictConfig.class, null);
                        C135S.LIZIZ = true;
                    }
                    SmartAppStartPredictConfig smartAppStartPredictConfig = C135S.LIZ;
                    if (smartAppStartPredictConfig != null) {
                        c135n.f = smartAppStartPredictConfig;
                        String scene = smartAppStartPredictConfig.getScene();
                        if (scene == null) {
                            scene = "smart_app_start_predict";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            smartServiceLIZIZ.LJFF(smartAppStartPredictConfig.toSmartServiceConfig(scene));
                            if (c135n.enable()) {
                                c135n.g = smartAppStartPredictConfig.LJIIIZ();
                                c135n.h = smartAppStartPredictConfig.LJIIIIZZ();
                                c135n.i = smartAppStartPredictConfig.LIZIZ();
                                c135n.j = smartAppStartPredictConfig.LJ();
                                c135n.k = smartAppStartPredictConfig.LJFF();
                                c135n.l = smartAppStartPredictConfig.LIZJ();
                                c135n.f4071m = smartAppStartPredictConfig.LJIIJJI();
                                c135n.n = smartAppStartPredictConfig.LJI();
                                c135n.o = smartAppStartPredictConfig.LIZ();
                                c135n.p = smartAppStartPredictConfig.LJIILJJIL();
                                c135n.q = smartAppStartPredictConfig.LIZLLL();
                                List<Integer> listLJIIJ = smartAppStartPredictConfig.LJIIJ();
                                if (listLJIIJ == null) {
                                    listLJIIJ = CollectionsKt__CollectionsKt.emptyList();
                                }
                                c135n.r = listLJIIJ;
                                c135n.s = smartAppStartPredictConfig.LJII();
                                c135n.f4072t = smartAppStartPredictConfig.LJIILIIL();
                                c135n.u = smartAppStartPredictConfig.LJIIL();
                                if (AppMonitor.INSTANCE.isAppBackground()) {
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.addCommonEventListener("app_background", c135n);
                                } else {
                                    c135n.LJIILL();
                                }
                                if (c135n.f4072t) {
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.addCommonEventListener("app_enter_background", c135n);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.130k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String scene;
                C199825130i c199825130i = AnonymousClass1307.LIZ;
                if (!c199825130i.e) {
                    c199825130i.e = true;
                    if (!C199828130l.LIZ) {
                        C199828130l.LIZIZ = (SmartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel) ABManager.getInstance().getValueSafely(true, "post_locate_preload_ml", 31744, SmartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel.class, null);
                        C199828130l.LIZ = true;
                    }
                    SmartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel = C199828130l.LIZIZ;
                    if (smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel != null) {
                        c199825130i.h = smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel;
                        String scene2 = smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel.getScene();
                        if (scene2 == null) {
                            scene2 = "smart_post_locate_preload";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene2);
                        if (smartServiceLIZIZ != null) {
                            c199825130i.j = smartServiceLIZIZ;
                            smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel.setScene(scene2);
                            smartServiceLIZIZ.LJFF(smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel.toSmartServiceConfig(scene2));
                            c199825130i.f4034m = smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel;
                            if (c199825130i.enable()) {
                                c199825130i.n = smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel.threshold;
                                OneSmartDataTrackConfig track = smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel.getTrack();
                                if (track != null) {
                                    scene = track.getScene();
                                } else {
                                    scene = null;
                                }
                                c199825130i.l = scene;
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("post_locate_real_report", c199825130i);
                                iMLCommonService.addCommonEventListener("enter_personal_detail", c199825130i);
                                C131T c131tLIZ = C19951012v3.LIZ(scene2);
                                if (c131tLIZ != null) {
                                    c199825130i.k = c131tLIZ;
                                    if (smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel.nextRealCnt == 0) {
                                        smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel.nextRealCnt = 1;
                                    }
                                    c131tLIZ.LJIIIIZZ(smartPostLocatePreloadExperiment$SmartPostLocatePreloadMLModel, c199825130i);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.130d
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String scene;
                C199821130e c199821130e = AnonymousClass1306.LIZ;
                if (!c199821130e.e) {
                    c199821130e.e = true;
                    if (!C199823130g.LIZIZ) {
                        C199823130g.LIZ = (SmartPostLocateMagicNumberPredictConfig) ABManager.getInstance().getValueSafely(true, "post_locate_magic_number_predict_ml", 31744, SmartPostLocateMagicNumberPredictConfig.class, null);
                        C199823130g.LIZIZ = true;
                    }
                    SmartPostLocateMagicNumberPredictConfig smartPostLocateMagicNumberPredictConfig = C199823130g.LIZ;
                    if (smartPostLocateMagicNumberPredictConfig != null) {
                        c199821130e.f4033m = smartPostLocateMagicNumberPredictConfig;
                        String scene2 = smartPostLocateMagicNumberPredictConfig.getScene();
                        if (scene2 == null) {
                            scene2 = "smart_post_locate_magic_number_predict";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene2);
                        if (smartServiceLIZIZ != null) {
                            c199821130e.i = smartServiceLIZIZ;
                            smartPostLocateMagicNumberPredictConfig.setScene(scene2);
                            smartServiceLIZIZ.LJFF(smartPostLocateMagicNumberPredictConfig.toSmartServiceConfig(scene2));
                            c199821130e.f4033m = smartPostLocateMagicNumberPredictConfig;
                            if (c199821130e.enable()) {
                                if (smartPostLocateMagicNumberPredictConfig.getTrack() != null) {
                                    OneSmartDataTrackConfig track = smartPostLocateMagicNumberPredictConfig.getTrack();
                                    if (track != null) {
                                        scene = track.getScene();
                                    } else {
                                        scene = null;
                                    }
                                    c199821130e.k = scene;
                                    c199821130e.l = true;
                                }
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("post_locate_magic_number_real_report", c199821130e);
                                iMLCommonService.addCommonEventListener("enter_personal_detail", c199821130e);
                                C131T c131tLIZ = C19951012v3.LIZ(scene2);
                                if (c131tLIZ != null) {
                                    c199821130e.j = c131tLIZ;
                                    if (smartPostLocateMagicNumberPredictConfig.nextRealCnt == 0) {
                                        smartPostLocateMagicNumberPredictConfig.nextRealCnt = 1;
                                    }
                                    c131tLIZ.LJIIIIZZ(smartPostLocateMagicNumberPredictConfig, c199821130e);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.138s
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SensorManager sensorManager;
                String str;
                String str2;
                C200041138q c200041138q = C199903133i.LIZ;
                if (!c200041138q.e) {
                    c200041138q.e = true;
                    if (!C200045138u.LIZIZ) {
                        C200045138u.LIZ = (SmartPlaceRecognitionConfig) ABManager.getInstance().getValueSafely(true, "smart_place_recognition_service", 31744, SmartPlaceRecognitionConfig.class, null);
                        C200045138u.LIZIZ = true;
                    }
                    SmartPlaceRecognitionConfig smartPlaceRecognitionConfig = C200045138u.LIZ;
                    if (smartPlaceRecognitionConfig != null) {
                        c200041138q.f = smartPlaceRecognitionConfig;
                        String scene = smartPlaceRecognitionConfig.getScene();
                        if (scene == null) {
                            scene = "smart_place_recognition_service";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c200041138q.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartPlaceRecognitionConfig.toSmartServiceConfig(scene));
                            c200041138q.h = smartPlaceRecognitionConfig.runDelay;
                            c200041138q.n = smartPlaceRecognitionConfig.getSensorTimeGap();
                            c200041138q.o = smartPlaceRecognitionConfig.getHarSensorDim();
                            c200041138q.p = smartPlaceRecognitionConfig.getHarArraySize();
                            c200041138q.q = smartPlaceRecognitionConfig.getHarAxis();
                            c200041138q.r = smartPlaceRecognitionConfig.getMagneticSensorDim();
                            c200041138q.s = smartPlaceRecognitionConfig.getMagneticArraySize();
                            if (c200041138q.enable()) {
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("app_background", c200041138q);
                                TokenCert tokenCert = C200042138r.j;
                                C200042138r c200042138r = C200047138w.LIZ;
                                Context context = AppContextManager.INSTANCE.getApplicationContext();
                                c200042138r.getClass();
                                Intrinsics.checkNotNullParameter(context, "context");
                                if (c200042138r.a) {
                                    str = c200042138r.e;
                                } else {
                                    c200042138r.a = true;
                                    Object systemService = context.getSystemService("sensor");
                                    if (systemService instanceof SensorManager) {
                                        sensorManager = (SensorManager) systemService;
                                    } else {
                                        sensorManager = null;
                                    }
                                    c200042138r.b = sensorManager;
                                    if (sensorManager != null) {
                                        Sensor defaultSensor = SensorEntry.Companion.getDefaultSensor(sensorManager, 2, C200042138r.j);
                                        c200042138r.c = defaultSensor;
                                        if (defaultSensor == null) {
                                            str2 = "2";
                                        } else {
                                            iMLCommonService.addCommonEventListener("app_background", c200042138r);
                                            str2 = "0";
                                        }
                                        c200042138r.e = str2;
                                    } else {
                                        c200042138r.e = ProfileManager.VERSION;
                                    }
                                    str = c200042138r.e;
                                }
                                c200041138q.k = str;
                                if (Intrinsics.areEqual(str, "0")) {
                                    iMLCommonService.addCommonEventListener("magnetic_sensor_change", c200041138q);
                                    iMLCommonService.addCommonEventListener("har_sensor_change", c200041138q);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C130Z c130z = new Runnable() { // from class: X.130Z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C199817130a c199817130a = C130B.LIZ;
                if (!c199817130a.e) {
                    c199817130a.e = true;
                    if (!C199818130b.LIZIZ) {
                        C199818130b.LIZ = (SmartTabLandingConfig) ABManager.getInstance().getValueSafely(true, "smart_tab_landing_ml", 31744, SmartTabLandingConfig.class, null);
                        C199818130b.LIZIZ = true;
                    }
                    SmartTabLandingConfig smartTabLandingConfig = C199818130b.LIZ;
                    if (smartTabLandingConfig != null) {
                        c199817130a.g = smartTabLandingConfig;
                        String scene = smartTabLandingConfig.getScene();
                        if (scene == null) {
                            scene = "smart_tab_landing_ml";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c199817130a.h = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartTabLandingConfig.toSmartServiceConfig(scene));
                            if (c199817130a.enable()) {
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("enter_personal_detail", c199817130a);
                                iMLCommonService.addCommonEventListener("tab_landing_real_report", c199817130a);
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null) {
                                    c199817130a.i = c131tLIZ;
                                    if (smartTabLandingConfig.nextRealCnt == 0) {
                                        smartTabLandingConfig.nextRealCnt = 1;
                                    }
                                    c131tLIZ.LJIIIIZZ(smartTabLandingConfig, c199817130a);
                                }
                            }
                        }
                    }
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_tab_landing_ml")) {
            z9 = false;
        } else {
            z9 = true;
        }
        C19946012uF.LIZIZ(c130z, z9);
        RunnableC19969012xx runnableC19969012xx = new Runnable() { // from class: X.12xx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19968912xw c19968912xw = C19969312y0.LIZ;
                if (!c19968912xw.e) {
                    c19968912xw.e = true;
                    if (!C19969212xz.LIZIZ) {
                        C19969212xz.LIZ = (SmartC2ClickPredictConfig) ABManager.getInstance().getValueSafely(true, "smart_c2_click_predict", 31744, SmartC2ClickPredictConfig.class, null);
                        C19969212xz.LIZIZ = true;
                    }
                    SmartC2ClickPredictConfig smartC2ClickPredictConfig = C19969212xz.LIZ;
                    if (smartC2ClickPredictConfig != null) {
                        c19968912xw.f = smartC2ClickPredictConfig;
                        c19968912xw.k = smartC2ClickPredictConfig.runDelay;
                        String scene = smartC2ClickPredictConfig.getScene();
                        if (scene == null) {
                            scene = "smart_c2_click_predict";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19968912xw.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartC2ClickPredictConfig.toSmartServiceConfig(scene));
                            if (c19968912xw.enable()) {
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener("c2_feed_scroll_idel", c19968912xw);
                            }
                        }
                    }
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_c2_click_predict")) {
            z10 = false;
        } else {
            z10 = true;
        }
        C19946012uF.LIZIZ(runnableC19969012xx, z10);
        RunnableC19968512xs runnableC19968512xs = new Runnable() { // from class: X.12xs
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19968412xr c19968412xr = C19968812xv.LIZ;
                if (!c19968412xr.e) {
                    c19968412xr.e = true;
                    C19968712xu.LIZ.getClass();
                    if (!C19968712xu.LIZJ) {
                        C19968712xu.LIZIZ = (SmartC2LoadmoreConfig) ABManager.getInstance().getValueSafely(true, "smart_c2_loadmore", 31744, SmartC2LoadmoreConfig.class, null);
                        C19968712xu.LIZJ = true;
                    }
                    SmartC2LoadmoreConfig smartC2LoadmoreConfig = C19968712xu.LIZIZ;
                    if (smartC2LoadmoreConfig != null) {
                        c19968412xr.f = smartC2LoadmoreConfig;
                        c19968412xr.k = smartC2LoadmoreConfig.runDelay;
                        String scene = smartC2LoadmoreConfig.getScene();
                        if (scene == null) {
                            scene = "smart_c2_loadmore";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19968412xr.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartC2LoadmoreConfig.toSmartServiceConfig(scene));
                            if (c19968412xr.enable()) {
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener("c2_feed_scroll_idel", c19968412xr);
                            }
                        }
                    }
                }
            }
        };
        if (!zLIZIZ && !ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_c2_loadmore")) {
            z11 = false;
        } else {
            z11 = true;
        }
        C19946012uF.LIZIZ(runnableC19968512xs, z11);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12xL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int triggerMode;
                C19965112xK c19965112xK = C19965412xN.LIZ;
                if (!c19965112xK.e) {
                    c19965112xK.e = true;
                    if (!C19965312xM.LIZIZ) {
                        C19965312xM.LIZ = (SmartArtScoreConfig) ABManager.getInstance().getValueSafely(true, "smart_art_prf_score", 31744, SmartArtScoreConfig.class, null);
                        C19965312xM.LIZIZ = true;
                    }
                    SmartArtScoreConfig smartArtScoreConfig = C19965312xM.LIZ;
                    if (smartArtScoreConfig != null) {
                        c19965112xK.f = smartArtScoreConfig;
                        c19965112xK.f4016m = smartArtScoreConfig.runDelay;
                        String scene = smartArtScoreConfig.getScene();
                        if (scene == null) {
                            scene = "smart_art_prf_score";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19965112xK.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartArtScoreConfig.toSmartServiceConfig(scene));
                            if (c19965112xK.enable()) {
                                SmartArtScoreConfig smartArtScoreConfig2 = c19965112xK.f;
                                if (smartArtScoreConfig2 != null) {
                                    triggerMode = smartArtScoreConfig2.getTriggerMode();
                                } else {
                                    triggerMode = 0;
                                }
                                c19965112xK.n = triggerMode;
                                if (triggerMode != 0) {
                                    if (triggerMode != 1) {
                                        if (triggerMode == 2) {
                                            MLCommonService.Companion.getClass();
                                            C03W1.LIZ.addCommonEventListener("play_stop", c19965112xK);
                                        }
                                    } else {
                                        MLCommonService.Companion.getClass();
                                        C03W1.LIZ.addCommonEventListener("app_background", c19965112xK);
                                        c19965112xK.o = smartArtScoreConfig.getSampleInterval();
                                        c19965112xK.q = C20010613Bd.LIZ().scheduleWithFixedDelay(c19965112xK.r, c19965112xK.f4016m, c19965112xK.o, TimeUnit.MILLISECONDS);
                                    }
                                } else {
                                    MLCommonService.Companion.getClass();
                                    IMLCommonService iMLCommonService = C03W1.LIZ;
                                    iMLCommonService.addCommonEventListener("play_stop", c19965112xK);
                                    iMLCommonService.addCommonEventListener("play_first_frame", c19965112xK);
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartArtScoreConfig.nextRealCnt > 0 && smartArtScoreConfig.getRealFeatureKeys() != null) {
                                    c19965112xK.h = c131tLIZ;
                                    c131tLIZ.LJIIIIZZ(smartArtScoreConfig, c19965112xK);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        RunnableC19967912xm runnableC19967912xm = new Runnable() { // from class: X.12xm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19968012xn.LIZ.LJIILJJIL();
            }
        };
        if (zLIZIZ || ClientAISmartServiceGlobalSettings.INSTANCE.ignoreInit("smart_follow_tab_red_dot_show")) {
            z12 = true;
        }
        C19946012uF.LIZIZ(runnableC19967912xm, z12);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.134C
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v37, types: [X.134E] */
            @Override // java.lang.Runnable
            public final void run() {
                final C134B c134b = C130K.LIZ;
                if (!c134b.e) {
                    c134b.e = true;
                    if (!C134F.LIZIZ) {
                        C134F.LIZ = (SmartConcentrationScoreConfig) ABManager.getInstance().getValueSafely(true, "smart_concentration_score_service", 31744, SmartConcentrationScoreConfig.class, null);
                        C134F.LIZIZ = true;
                    }
                    SmartConcentrationScoreConfig smartConcentrationScoreConfig = C134F.LIZ;
                    if (smartConcentrationScoreConfig != null) {
                        c134b.f = smartConcentrationScoreConfig;
                        String scene = smartConcentrationScoreConfig.getScene();
                        if (scene == null) {
                            scene = "smart_concentration_score_service";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c134b.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartConcentrationScoreConfig.toSmartServiceConfig(scene));
                            c134b.n = smartConcentrationScoreConfig.runTimeGap;
                            List<String> listLJIILIIL = smartConcentrationScoreConfig.LJIILIIL();
                            if (listLJIILIIL == null) {
                                listLJIILIIL = CollectionsKt__CollectionsJVMKt.listOf("homepage_hot");
                            }
                            c134b.j = listLJIILIIL;
                            c134b.o = smartConcentrationScoreConfig.LIZ();
                            c134b.p = smartConcentrationScoreConfig.LIZJ();
                            c134b.q = smartConcentrationScoreConfig.LJ();
                            c134b.r = smartConcentrationScoreConfig.LIZLLL();
                            c134b.E = smartConcentrationScoreConfig.LJI();
                            c134b.F = smartConcentrationScoreConfig.LJIIIIZZ();
                            c134b.G = smartConcentrationScoreConfig.LJII();
                            c134b.f4061J = smartConcentrationScoreConfig.LIZIZ();
                            c134b.K = smartConcentrationScoreConfig.LJIIIZ();
                            c134b.f4063m = smartConcentrationScoreConfig.LJFF();
                            c134b.I = smartConcentrationScoreConfig.LJIILL();
                            List<Integer> listLJIIJJI = smartConcentrationScoreConfig.LJIIJJI();
                            if (listLJIIJJI == null) {
                                listLJIIJJI = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{10, 5, 5, 3});
                            }
                            c134b.L = listLJIIJJI;
                            c134b.P = smartConcentrationScoreConfig.LJIIJ();
                            c134b.Q = smartConcentrationScoreConfig.LJIIL();
                            c134b.H = smartConcentrationScoreConfig.LJIILJJIL();
                            if (c134b.enable()) {
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("app_background", c134b);
                                iMLCommonService.addCommonEventListener("enter_homepage_tab", c134b);
                                iMLCommonService.addCommonEventListener("play_first_frame", c134b);
                                iMLCommonService.addCommonEventListener("enter_listen_video", c134b);
                                iMLCommonService.addCommonEventListener("exit_listen_video", c134b);
                                iMLCommonService.addCommonEventListener("livesdk_live_show", c134b);
                                iMLCommonService.addCommonEventListener("livesdk_live_play", c134b);
                                iMLCommonService.addCommonEventListener("livesdk_live_leave", c134b);
                                iMLCommonService.addCommonEventListener("livesdk_live_window_duration", c134b);
                                iMLCommonService.addCommonEventListener("enter_personal_detail", c134b);
                                iMLCommonService.addCommonEventListener("leave_personal_detail", c134b);
                                C1212510hY6.LIZ.LJFF(new InterfaceC200014137p() { // from class: X.134E
                                    @Override // X.InterfaceC200014137p
                                    public final void LIZ(long j) {
                                        C134B c134b2 = c134b;
                                        c134b2.C = j;
                                        if (c134b2.z) {
                                            c134b2.z = false;
                                            c134b2.LJIILLIIL();
                                            C134B c134b3 = c134b;
                                            if (c134b3.f4063m) {
                                                c134b3.LJIIZILJ(true);
                                            }
                                        }
                                        C134B c134b4 = c134b;
                                        if (c134b4.K && c134b4.M > 0) {
                                            c134b4.M = 0;
                                        }
                                    }
                                });
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12yD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InputFeaturesConfig features;
                List<String> realMonitorEvents;
                InputFeaturesConfig predict;
                C19970512yC c19970512yC = C19970812yF.LIZ;
                if (!c19970512yC.e) {
                    c19970512yC.e = true;
                    if (!C19970712yE.LIZIZ) {
                        C19970712yE.LIZ = (SmartBehaviorPredictConfig) ABManager.getInstance().getValueSafely(true, "smart_behavior_predict_service", 31744, SmartBehaviorPredictConfig.class, null);
                        C19970712yE.LIZIZ = true;
                    }
                    SmartBehaviorPredictConfig smartBehaviorPredictConfig = C19970712yE.LIZ;
                    if (smartBehaviorPredictConfig != null) {
                        c19970512yC.f = smartBehaviorPredictConfig;
                        c19970512yC.f4024m = smartBehaviorPredictConfig.runDelay;
                        String scene = smartBehaviorPredictConfig.getScene();
                        if (scene == null) {
                            scene = "smart_behavior_predict_service";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19970512yC.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartBehaviorPredictConfig.toSmartServiceConfig(scene));
                            if (c19970512yC.enable()) {
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("play_stop", c19970512yC);
                                iMLCommonService.addCommonEventListener("play_first_frame", c19970512yC);
                                OneSmartDataTrackConfig track = smartBehaviorPredictConfig.getTrack();
                                if ((track == null || (predict = track.getPredict()) == null || predict.getFTypeCombine() == null) && (features = smartBehaviorPredictConfig.getFeatures()) != null) {
                                    features.getFTypeCombine();
                                }
                                SmartBehaviorPredictConfig smartBehaviorPredictConfig2 = c19970512yC.f;
                                if (smartBehaviorPredictConfig2 != null && (realMonitorEvents = smartBehaviorPredictConfig2.getRealMonitorEvents()) != null) {
                                    for (String str : realMonitorEvents) {
                                        MLCommonService.Companion.getClass();
                                        C03W1.LIZ.addCommonEventListener(str, c19970512yC);
                                    }
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartBehaviorPredictConfig.nextRealCnt > 0) {
                                    c19970512yC.h = c131tLIZ;
                                    c131tLIZ.LJIIIIZZ(smartBehaviorPredictConfig, c19970512yC);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12yv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C19974912yu c19974912yu = C19975312yy.LIZ;
                if (!c19974912yu.e) {
                    c19974912yu.e = true;
                    if (!C19975212yx.LIZIZ) {
                        C19975212yx.LIZ = (SmartCrowdRecognitionConfig) ABManager.getInstance().getValueSafely(true, "smart_crowd_recognition_service", 31744, SmartCrowdRecognitionConfig.class, null);
                        C19975212yx.LIZIZ = true;
                    }
                    SmartCrowdRecognitionConfig smartCrowdRecognitionConfig = C19975212yx.LIZ;
                    if (smartCrowdRecognitionConfig != null) {
                        c19974912yu.f = smartCrowdRecognitionConfig;
                        String scene = smartCrowdRecognitionConfig.getScene();
                        if (scene == null) {
                            scene = "smart_crowd_recognition_service";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19974912yu.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartCrowdRecognitionConfig.toSmartServiceConfig(scene));
                            if (c19974912yu.enable()) {
                                c19974912yu.i = smartCrowdRecognitionConfig.getTriggerMode();
                                c19974912yu.j = smartCrowdRecognitionConfig.runDelay;
                                SensorConfig sensorConfig = smartCrowdRecognitionConfig.getSensorConfig();
                                if (sensorConfig != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    jSONObject.put("range", sensorConfig.getRange());
                                    jSONObject.put("sample_step", sensorConfig.getSampleStep());
                                    c19974912yu.f4028m = jSONObject;
                                }
                                if (c19974912yu.i == 0) {
                                    c19974912yu.h = smartCrowdRecognitionConfig.getSampleInterval();
                                    c19974912yu.n = C20010613Bd.LIZ().scheduleWithFixedDelay(c19974912yu.o, c19974912yu.j, c19974912yu.h, TimeUnit.MILLISECONDS);
                                } else {
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.addCommonEventListener("play_first_frame", c19974912yu);
                                }
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener("app_background", c19974912yu);
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartCrowdRecognitionConfig.getTrack() != null) {
                                    SmartSceneMonitorConfig monitor = smartCrowdRecognitionConfig.getMonitor();
                                    if (monitor != null) {
                                        monitor.setNeedSave(true);
                                    }
                                    c131tLIZ.LJIIIIZZ(smartCrowdRecognitionConfig, c19974912yu);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZ(new Runnable() { // from class: X.12zB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String scene;
                C19976412z9 c19976412z9 = C19976812zD.LIZ;
                if (!c19976412z9.e) {
                    c19976412z9.e = true;
                    if (!C19976912zE.LIZ) {
                        C19976912zE.LIZIZ = (SmartTaskPagePredictExperiment$SmartTaskPagePredictMLModel) ABManager.getInstance().getValueSafely(true, "smart_task_page_predict", 31744, SmartTaskPagePredictExperiment$SmartTaskPagePredictMLModel.class, null);
                        C19976912zE.LIZ = true;
                    }
                    SmartTaskPagePredictExperiment$SmartTaskPagePredictMLModel smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel = C19976912zE.LIZIZ;
                    if (smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel != null) {
                        String scene2 = smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel.getScene();
                        if (scene2 == null) {
                            scene2 = "smart_task_page_predict";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene2);
                        if (smartServiceLIZIZ != null) {
                            c19976412z9.f = smartServiceLIZIZ;
                            smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel.setScene(scene2);
                            smartServiceLIZIZ.LJFF(smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel.toSmartServiceConfig(scene2));
                            c19976412z9.i = smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel;
                            if (c19976412z9.enable()) {
                                String scene3 = null;
                                if (smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel.getTrack() != null) {
                                    OneSmartDataTrackConfig track = smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel.getTrack();
                                    if (track != null) {
                                        scene = track.getScene();
                                    } else {
                                        scene = null;
                                    }
                                    c19976412z9.h = scene;
                                    c19976412z9.k = true;
                                }
                                c19976412z9.j = smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel.threshold;
                                OneSmartDataTrackConfig track2 = smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel.getTrack();
                                if (track2 != null) {
                                    scene3 = track2.getScene();
                                }
                                c19976412z9.h = scene3;
                                if (c19976412z9.k) {
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.addCommonEventListener("long_sign_in_pop_show", c19976412z9);
                                }
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener("long_sign_in_pop_click", c19976412z9);
                                C131T c131tLIZ = C19951012v3.LIZ(scene2);
                                if (c131tLIZ != null) {
                                    c19976412z9.g = c131tLIZ;
                                    if (smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel.nextRealCnt == 0) {
                                        smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel.nextRealCnt = 1;
                                    }
                                    c131tLIZ.LJIIIIZZ(smartTaskPagePredictExperiment$SmartTaskPagePredictMLModel, c19976412z9);
                                }
                            }
                        }
                    }
                }
            }
        });
        C19946012uF.LIZ(new Runnable() { // from class: X.12zT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InputFeaturesConfig features;
                List<String> realMonitorEvents;
                InputFeaturesConfig predict;
                C19978512zU c19978512zU = C19980412zn.LIZ;
                if (!c19978512zU.e) {
                    c19978512zU.e = true;
                    if (!C19980112zk.LIZIZ) {
                        C19980112zk.LIZ = (SmartProfileBehaviorPredictConfig) ABManager.getInstance().getValueSafely(true, "smart_profile_behavior_predict", 31744, SmartProfileBehaviorPredictConfig.class, null);
                        C19980112zk.LIZIZ = true;
                    }
                    SmartProfileBehaviorPredictConfig smartProfileBehaviorPredictConfig = C19980112zk.LIZ;
                    if (smartProfileBehaviorPredictConfig != null) {
                        c19978512zU.f = smartProfileBehaviorPredictConfig;
                        c19978512zU.l = smartProfileBehaviorPredictConfig.runDelay;
                        String scene = smartProfileBehaviorPredictConfig.getScene();
                        if (scene == null) {
                            scene = "smart_profile_behavior_predict";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19978512zU.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartProfileBehaviorPredictConfig.toSmartServiceConfig(scene));
                            if (c19978512zU.enable()) {
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("enter_my_tab", c19978512zU);
                                iMLCommonService.addCommonEventListener("exit_my_detail", c19978512zU);
                                iMLCommonService.addCommonEventListener("click_homepage_video_cover", c19978512zU);
                                iMLCommonService.addCommonEventListener("enter_personal_tab", c19978512zU);
                                iMLCommonService.addCommonEventListener("homepage_function_click", c19978512zU);
                                OneSmartDataTrackConfig track = smartProfileBehaviorPredictConfig.getTrack();
                                if ((track == null || (predict = track.getPredict()) == null || predict.getFTypeCombine() == null) && (features = smartProfileBehaviorPredictConfig.getFeatures()) != null) {
                                    features.getFTypeCombine();
                                }
                                SmartProfileBehaviorPredictConfig smartProfileBehaviorPredictConfig2 = c19978512zU.f;
                                if (smartProfileBehaviorPredictConfig2 != null && (realMonitorEvents = smartProfileBehaviorPredictConfig2.getRealMonitorEvents()) != null) {
                                    for (String str : realMonitorEvents) {
                                        MLCommonService.Companion.getClass();
                                        C03W1.LIZ.addCommonEventListener(str, c19978512zU);
                                    }
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartProfileBehaviorPredictConfig.nextRealCnt > 0) {
                                    c19978512zU.h = c131tLIZ;
                                    c131tLIZ.LJIIIIZZ(smartProfileBehaviorPredictConfig, c19978512zU);
                                }
                            }
                        }
                    }
                }
            }
        });
        C19946012uF.LIZIZ(new Runnable() { // from class: X.133J
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C133I c133i = C130H.LIZ;
                if (!c133i.e) {
                    c133i.e = true;
                    if (!C133M.LIZIZ) {
                        C133M.LIZ = (SmartAssistantConfig) ABManager.getInstance().getValueSafely(true, "smart_assistant_service", 31744, SmartAssistantConfig.class, null);
                        C133M.LIZIZ = true;
                    }
                    SmartAssistantConfig smartAssistantConfig = C133M.LIZ;
                    if (smartAssistantConfig != null) {
                        c133i.f = smartAssistantConfig;
                        String scene = smartAssistantConfig.getScene();
                        if (scene == null) {
                            scene = "smart_assistant_service";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c133i.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartAssistantConfig.toSmartServiceConfig(scene));
                            if (c133i.enable()) {
                                c133i.i = smartAssistantConfig.getTriggerMode();
                                c133i.n = smartAssistantConfig.runDelay;
                                c133i.r = smartAssistantConfig.getNeedAutoCallback();
                                c133i.u = smartAssistantConfig.getScoreThreshold();
                                c133i.s = System.currentTimeMillis();
                                c133i.x = smartAssistantConfig.getAssistantTriggerInterval();
                                c133i.y = smartAssistantConfig.getAssistantTriggerIntervalForCold();
                                int i = c133i.i;
                                if (i != 0) {
                                    if (i != 1) {
                                        if (i == 2) {
                                            MLCommonService.Companion.getClass();
                                            C03W1.LIZ.addCommonEventListener("play_first_frame", c133i);
                                            c133i.f4051m = smartAssistantConfig.getInnerSampleInterval();
                                        }
                                    } else {
                                        c133i.l = smartAssistantConfig.getSampleInterval();
                                        c133i.o = C20010613Bd.LIZ().scheduleWithFixedDelay(c133i.p, c133i.n, c133i.l, TimeUnit.MILLISECONDS);
                                    }
                                } else {
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.addCommonEventListener("play_first_frame", c133i);
                                }
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("app_background", c133i);
                                boolean strategyOpt = smartAssistantConfig.getStrategyOpt();
                                c133i.z = strategyOpt;
                                if (strategyOpt) {
                                    iMLCommonService.addCommonEventListener("task_page_visible", c133i);
                                    c133i.A = smartAssistantConfig.getAssistantShowFactor();
                                    c133i.D = smartAssistantConfig.getColdStartGap();
                                    c133i.B = C20010613Bd.LIZ().schedule(c133i.C, c133i.D, TimeUnit.MILLISECONDS);
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartAssistantConfig.getRealFeatureKeys() != null) {
                                    c133i.h = c131tLIZ;
                                    c131tLIZ.LJIIIIZZ(smartAssistantConfig, c133i);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.131k
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ConcurrentHashSet<String> configScene;
                final C199856131n c199856131n = AnonymousClass1309.LIZ;
                if (!c199856131n.e) {
                    c199856131n.e = true;
                    C199855131m.LIZ.getClass();
                    SmartPowerStrategyConfig smartPowerStrategyConfigLIZ = C199855131m.LIZ();
                    if (smartPowerStrategyConfigLIZ != null) {
                        c199856131n.f = smartPowerStrategyConfigLIZ;
                        String scene = smartPowerStrategyConfigLIZ.getScene();
                        if (scene == null) {
                            scene = "smart_power_strategy_service";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c199856131n.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartPowerStrategyConfigLIZ.toSmartServiceConfig(scene));
                            if (c199856131n.enable()) {
                                c199856131n.j = smartPowerStrategyConfigLIZ.runDelay;
                                MLCommonService.Companion.getClass();
                                IMLCommonService iMLCommonService = C03W1.LIZ;
                                iMLCommonService.addCommonEventListener("play_first_frame", c199856131n);
                                iMLCommonService.addCommonEventListener("app_background", c199856131n);
                                iMLCommonService.addCommonEventListener("play_personal_homepage_video", c199856131n);
                                iMLCommonService.addCommonEventListener("enter_music_detail", c199856131n);
                                SmartPowerStrategyConfig smartPowerStrategyConfig = c199856131n.f;
                                if (smartPowerStrategyConfig != null && (configScene = smartPowerStrategyConfig.getConfigScene()) != null) {
                                    Iterator<String> it = configScene.iterator();
                                    while (it.hasNext()) {
                                        c199856131n.p.add(it.next());
                                    }
                                }
                                if (c199856131n.l == 1) {
                                    C20010613Bd.LIZ().schedule(c199856131n.n, smartPowerStrategyConfigLIZ.getColdStartTimeOutThreshold(), TimeUnit.MILLISECONDS);
                                }
                                TriggerConfig runTriggerConfig = smartPowerStrategyConfigLIZ.getRunTriggerConfig();
                                if (runTriggerConfig != null) {
                                    SmartTriggerService.Companion.getClass();
                                    C199852131j.LIZ.addTrigger(runTriggerConfig, new InterfaceC19961212wh() { // from class: X.131l
                                        @Override // X.InterfaceC19961212wh
                                        public final void LIZ(TriggerConfig trigger, TriggerEvent event, C19948512ue c19948512ue) {
                                            Map<String, Object> map;
                                            Intrinsics.checkNotNullParameter(trigger, "trigger");
                                            Intrinsics.checkNotNullParameter(event, "event");
                                            Map<String, Object> map2 = null;
                                            SmartInputData smartInputData = new SmartInputData(0, 1, null);
                                            Map<String, Object> mapImportantMap = smartInputData.importantMap();
                                            mapImportantMap.put("signal", event.getEvent());
                                            if (c19948512ue != null) {
                                                map = c19948512ue.LIZ;
                                            } else {
                                                map = null;
                                            }
                                            mapImportantMap.put("signal_params", map);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("needExtremeSceneDowngrade for event:");
                                            sb.append(event);
                                            sb.append(", params:");
                                            if (c19948512ue != null) {
                                                map2 = c19948512ue.LIZ;
                                            }
                                            sb.append(map2);
                                            sb.append('.');
                                            StringBuilderCache.release(sb);
                                            C199856131n c199856131n2 = c199856131n;
                                            c199856131n2.LJIIZILJ(c199856131n2.j, smartInputData);
                                        }
                                    });
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.132S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C132T c132t = C19980812zr.LIZ;
                if (!c132t.e) {
                    c132t.e = true;
                    if (!C132X.LIZIZ) {
                        C132X.LIZ = (SmartAppUseInterestConfig) ABManager.getInstance().getValueSafely(true, "smart_app_use_interest", 31744, SmartAppUseInterestConfig.class, null);
                        C132X.LIZIZ = true;
                    }
                    SmartAppUseInterestConfig smartAppUseInterestConfig = C132X.LIZ;
                    if (smartAppUseInterestConfig != null) {
                        c132t.f = smartAppUseInterestConfig;
                        c132t.f4042m = smartAppUseInterestConfig.runDelay;
                        String scene = smartAppUseInterestConfig.getScene();
                        if (scene == null) {
                            scene = "smart_app_use_interest";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c132t.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartAppUseInterestConfig.toSmartServiceConfig(scene));
                            if (c132t.enable()) {
                                int triggerMode = smartAppUseInterestConfig.getTriggerMode();
                                c132t.i = triggerMode;
                                c132t.p = smartAppUseInterestConfig.runDelay;
                                if (triggerMode != 0) {
                                    if (triggerMode != 1) {
                                        if (triggerMode == 2) {
                                            MLCommonService.Companion.getClass();
                                            IMLCommonService iMLCommonService = C03W1.LIZ;
                                            iMLCommonService.addCommonEventListener("play_first_frame", c132t);
                                            iMLCommonService.addCommonEventListener("app_background", c132t);
                                            c132t.o = smartAppUseInterestConfig.getInnerSampleInterval();
                                        }
                                    } else {
                                        MLCommonService.Companion.getClass();
                                        C03W1.LIZ.addCommonEventListener("app_background", c132t);
                                        c132t.n = smartAppUseInterestConfig.getSampleInterval();
                                        c132t.q = C20010613Bd.LIZ().scheduleWithFixedDelay(c132t.r, c132t.p, c132t.n, TimeUnit.MILLISECONDS);
                                    }
                                } else {
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.addCommonEventListener("play_first_frame", c132t);
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartAppUseInterestConfig.getRealFeatureKeys() != null) {
                                    c132t.h = c131tLIZ;
                                    c131tLIZ.LJIIIIZZ(smartAppUseInterestConfig, c132t);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InputFeaturesConfig features;
                List<String> realMonitorEvents;
                InputFeaturesConfig predict;
                C19978612zV c19978612zV = C19980512zo.LIZ;
                if (!c19978612zV.e) {
                    c19978612zV.e = true;
                    if (!C19980212zl.LIZIZ) {
                        C19980212zl.LIZ = (SmartUserIntentPredictConfig) ABManager.getInstance().getValueSafely(true, "smart_user_intent_predict", 31744, SmartUserIntentPredictConfig.class, null);
                        C19980212zl.LIZIZ = true;
                    }
                    SmartUserIntentPredictConfig smartUserIntentPredictConfig = C19980212zl.LIZ;
                    if (smartUserIntentPredictConfig != null) {
                        c19978612zV.f = smartUserIntentPredictConfig;
                        c19978612zV.k = smartUserIntentPredictConfig.runDelay;
                        String scene = smartUserIntentPredictConfig.getScene();
                        if (scene == null) {
                            scene = "smart_user_intent_predict";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c19978612zV.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartUserIntentPredictConfig.toSmartServiceConfig(scene));
                            if (c19978612zV.enable()) {
                                OneSmartDataTrackConfig track = smartUserIntentPredictConfig.getTrack();
                                if ((track == null || (predict = track.getPredict()) == null || predict.getFTypeCombine() == null) && (features = smartUserIntentPredictConfig.getFeatures()) != null) {
                                    features.getFTypeCombine();
                                }
                                SmartUserIntentPredictConfig smartUserIntentPredictConfig2 = c19978612zV.f;
                                if (smartUserIntentPredictConfig2 != null && (realMonitorEvents = smartUserIntentPredictConfig2.getRealMonitorEvents()) != null) {
                                    for (String str : realMonitorEvents) {
                                        MLCommonService.Companion.getClass();
                                        C03W1.LIZ.addCommonEventListener(str, c19978612zV);
                                    }
                                }
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartUserIntentPredictConfig.nextRealCnt > 0) {
                                    c131tLIZ.LJIIIIZZ(smartUserIntentPredictConfig, c19978612zV);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12za
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19981012zt.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19978012zP.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12zQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19978212zR.LIZ.LJIILLIIL();
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.1347
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final AnonymousClass1346 anonymousClass1346 = C130N.LIZ;
                if (!anonymousClass1346.e) {
                    anonymousClass1346.e = true;
                    if (!AnonymousClass1349.LIZIZ) {
                        AnonymousClass1349.LIZ = (SmartBackExitConfig) ABManager.getInstance().getValueSafely(true, "smart_back_exit_service", 31744, SmartBackExitConfig.class, null);
                        AnonymousClass1349.LIZIZ = true;
                    }
                    SmartBackExitConfig smartBackExitConfig = AnonymousClass1349.LIZ;
                    if (smartBackExitConfig != null) {
                        anonymousClass1346.f = smartBackExitConfig;
                        String scene = smartBackExitConfig.getScene();
                        if (scene == null) {
                            scene = "smart_back_exit_service";
                        }
                        SmartServiceManager.Companion companion = SmartServiceManager.Companion;
                        SmartService smartServiceLIZIZ = companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            smartServiceLIZIZ.LJFF(smartBackExitConfig.toSmartServiceConfig(scene));
                            if (anonymousClass1346.enable()) {
                                anonymousClass1346.g = smartBackExitConfig.LJIILJJIL();
                                anonymousClass1346.h = smartBackExitConfig.LIZ();
                                anonymousClass1346.i = smartBackExitConfig.LJIIIIZZ();
                                anonymousClass1346.j = smartBackExitConfig.LJIIIZ();
                                anonymousClass1346.l = smartBackExitConfig.LJIILIIL();
                                anonymousClass1346.f4059m = smartBackExitConfig.LJIIL();
                                anonymousClass1346.n = smartBackExitConfig.LJIIJJI();
                                anonymousClass1346.o = smartBackExitConfig.LJIIJ();
                                anonymousClass1346.p = smartBackExitConfig.LJI();
                                anonymousClass1346.q = smartBackExitConfig.LJ();
                                anonymousClass1346.r = smartBackExitConfig.LIZLLL();
                                anonymousClass1346.s = smartBackExitConfig.LIZIZ();
                                anonymousClass1346.f4060t = smartBackExitConfig.LIZJ();
                                anonymousClass1346.k = smartBackExitConfig.LJII();
                                anonymousClass1346.u = smartBackExitConfig.LJFF();
                                int i = anonymousClass1346.g;
                                if (i == 2 || i == 3) {
                                    InterfaceC19956812vz interfaceC19956812vz = new InterfaceC19956812vz() { // from class: X.1348
                                        @Override // X.InterfaceC19956812vz
                                        public final void LJIIZILJ(SmartOutputData smartOutputData) {
                                            float fFloatValue;
                                            Float value;
                                            AnonymousClass1346 anonymousClass13462 = anonymousClass1346;
                                            if (smartOutputData != null && (value = smartOutputData.getValue()) != null) {
                                                fFloatValue = value.floatValue();
                                            } else {
                                                fFloatValue = -1.0f;
                                            }
                                            anonymousClass13462.A = fFloatValue;
                                            anonymousClass1346.LJIILJJIL(2);
                                        }
                                    };
                                    SmartService service = companion.instance().getService("smart_app_exit_predict");
                                    if (service != null && service.enable()) {
                                        service.LIZIZ(interfaceC19956812vz);
                                    }
                                }
                                int i2 = anonymousClass1346.g;
                                if (i2 == 1 || i2 == 3) {
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.addCommonEventListener("click_back_quit", anonymousClass1346);
                                    String strLJI = C199926134f.LJI("his_back_gap", "");
                                    if (!Intrinsics.areEqual(strLJI, "")) {
                                        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), strLJI, new TypeToken<List<Long>>() { // from class: X.08Av
                                        }.getType());
                                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                                        anonymousClass1346.z = (List) objFromJson;
                                    }
                                    Objects.toString(anonymousClass1346.z);
                                }
                                anonymousClass1346.LJIILJJIL(0);
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.133o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<String> triggerSceneList;
                List<String> triggerTabList;
                long j;
                long triggerGap;
                boolean needSceneInfo;
                C199908133n c199908133n = AnonymousClass1308.LIZ;
                if (!c199908133n.e) {
                    c199908133n.e = true;
                    if (!C199911133q.LIZIZ) {
                        C199911133q.LIZ = (SmartArtScoreConfigV2) ABManager.getInstance().getValueSafely(true, "smart_art_score_service_v2", 31744, SmartArtScoreConfigV2.class, null);
                        C199911133q.LIZIZ = true;
                    }
                    SmartArtScoreConfigV2 smartArtScoreConfigV2 = C199911133q.LIZ;
                    if (smartArtScoreConfigV2 != null) {
                        c199908133n.f = smartArtScoreConfigV2;
                        String scene = smartArtScoreConfigV2.getScene();
                        if (scene == null) {
                            scene = "smart_art_score_service_v2";
                        }
                        SmartService smartServiceLIZIZ = SmartServiceManager.Companion.instance().LIZIZ(scene);
                        if (smartServiceLIZIZ != null) {
                            c199908133n.g = smartServiceLIZIZ;
                            smartServiceLIZIZ.LJFF(smartArtScoreConfigV2.toSmartServiceConfig(scene));
                            if (c199908133n.enable()) {
                                SmartArtScoreConfigV2 smartArtScoreConfigV22 = c199908133n.f;
                                List<String> memoryLevelFilter = null;
                                if (smartArtScoreConfigV22 != null) {
                                    triggerSceneList = smartArtScoreConfigV22.getTriggerSceneList();
                                } else {
                                    triggerSceneList = null;
                                }
                                c199908133n.l = triggerSceneList;
                                SmartArtScoreConfigV2 smartArtScoreConfigV23 = c199908133n.f;
                                if (smartArtScoreConfigV23 != null) {
                                    triggerTabList = smartArtScoreConfigV23.getTriggerTabList();
                                } else {
                                    triggerTabList = null;
                                }
                                c199908133n.f4058m = triggerTabList;
                                SmartArtScoreConfigV2 smartArtScoreConfigV24 = c199908133n.f;
                                if (smartArtScoreConfigV24 != null) {
                                    j = smartArtScoreConfigV24.runDelay;
                                } else {
                                    j = 500;
                                }
                                c199908133n.j = j;
                                if (smartArtScoreConfigV24 != null) {
                                    triggerGap = smartArtScoreConfigV24.getTriggerGap();
                                } else {
                                    triggerGap = 30000;
                                }
                                c199908133n.k = triggerGap;
                                SmartArtScoreConfigV2 smartArtScoreConfigV25 = c199908133n.f;
                                if (smartArtScoreConfigV25 != null) {
                                    memoryLevelFilter = smartArtScoreConfigV25.getMemoryLevelFilter();
                                }
                                c199908133n.n = memoryLevelFilter;
                                SmartArtScoreConfigV2 smartArtScoreConfigV26 = c199908133n.f;
                                if (smartArtScoreConfigV26 != null) {
                                    needSceneInfo = smartArtScoreConfigV26.getNeedSceneInfo();
                                } else {
                                    needSceneInfo = false;
                                }
                                c199908133n.p = needSceneInfo;
                                List<String> list = c199908133n.l;
                                if (list != null && list.contains("general_search")) {
                                    MLCommonService.Companion.getClass();
                                    IMLCommonService iMLCommonService = C03W1.LIZ;
                                    iMLCommonService.addCommonEventListener("search_open_schema", c199908133n);
                                    iMLCommonService.addCommonEventListener("search_back_to_feed", c199908133n);
                                }
                                List<String> list2 = c199908133n.l;
                                if (list2 != null && list2.contains("live_play")) {
                                    MLCommonService.Companion.getClass();
                                    IMLCommonService iMLCommonService2 = C03W1.LIZ;
                                    iMLCommonService2.addCommonEventListener("livesdk_live_play", c199908133n);
                                    iMLCommonService2.addCommonEventListener("livesdk_live_duration", c199908133n);
                                }
                                List<String> list3 = c199908133n.l;
                                if (list3 != null && list3.contains("memory_signal")) {
                                    JavaMemoryLevelSignal.LIZIZ();
                                    MLCommonService.Companion.getClass();
                                    C03W1.LIZ.addCommonEventListener("java_memory_change", c199908133n);
                                }
                                List<String> list4 = c199908133n.l;
                                if (list4 != null && list4.contains("jank_signal")) {
                                    MLCommonService.Companion.getClass();
                                    IMLCommonService iMLCommonService3 = C03W1.LIZ;
                                    iMLCommonService3.addCommonEventListener("on_main_thread_jank", c199908133n);
                                    iMLCommonService3.addCommonEventListener("on_main_thread_jank_release", c199908133n);
                                }
                                List<String> list5 = c199908133n.l;
                                if (list5 != null && list5.contains("anr_signal")) {
                                    MLCommonService.Companion.getClass();
                                    IMLCommonService iMLCommonService4 = C03W1.LIZ;
                                    iMLCommonService4.addCommonEventListener("on_anr_on_1", c199908133n);
                                    iMLCommonService4.addCommonEventListener("on_anr_off_1", c199908133n);
                                    iMLCommonService4.addCommonEventListener("on_anr_on_2", c199908133n);
                                    iMLCommonService4.addCommonEventListener("on_anr_off_2", c199908133n);
                                    iMLCommonService4.addCommonEventListener("on_anr_on_3", c199908133n);
                                    iMLCommonService4.addCommonEventListener("on_anr_off_3", c199908133n);
                                    iMLCommonService4.addCommonEventListener("on_anr_on_4", c199908133n);
                                    iMLCommonService4.addCommonEventListener("on_anr_off_4", c199908133n);
                                    iMLCommonService4.addCommonEventListener("on_anr_on_5", c199908133n);
                                    iMLCommonService4.addCommonEventListener("on_anr_off_5", c199908133n);
                                }
                                List<String> list6 = c199908133n.l;
                                if (list6 != null && list6.contains("used_rate_signal")) {
                                    c199908133n.q.LIZJ = true;
                                    c199908133n.o = true;
                                    c199908133n.LJIILL();
                                }
                                MLCommonService.Companion.getClass();
                                C03W1.LIZ.addCommonEventListener("app_background", c199908133n);
                                C131T c131tLIZ = C19951012v3.LIZ(scene);
                                if (c131tLIZ != null && smartArtScoreConfigV2.nextRealCnt > 0 && smartArtScoreConfigV2.getRealFeatureKeys() != null) {
                                    c131tLIZ.LJIIIIZZ(smartArtScoreConfigV2, c199908133n);
                                }
                            }
                        }
                    }
                }
            }
        }, zLIZIZ);
        C19946012uF.LIZIZ(new Runnable() { // from class: X.12sw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C19937812sv.LIZ("non_emergency");
            }
        }, zLIZIZ);
        C19946012uF.LIZ(new Runnable() { // from class: X.12zJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C199914133t.LIZLLL = C19944612u1.LJII;
                C199914133t.LIZ();
            }
        });
    }
}
