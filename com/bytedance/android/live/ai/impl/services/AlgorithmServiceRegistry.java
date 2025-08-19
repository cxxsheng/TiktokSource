package com.bytedance.android.live.ai.impl.services;

import X.AbstractC911030Zhq;
import X.C04YG;
import X.C0UVG;
import X.C1288280jWJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C599802Fl;
import X.C908470Zdi;
import X.C908490Zdk;
import X.C908640Zdz;
import X.C908660Ze1;
import X.C910160ZgR;
import X.C910190ZgU;
import X.C910230ZgY;
import X.C910290Zge;
import X.C910340Zgj;
import X.C910390Zgo;
import X.C910410Zgq;
import X.C910430Zgs;
import X.C910450Zgu;
import X.C910560Zh5;
import X.C910690ZhI;
import X.C910730ZhM;
import X.C910750ZhO;
import X.C910780ZhR;
import X.C910850ZhY;
import X.C910860ZhZ;
import X.C910910Zhe;
import X.C910920Zhf;
import X.C910960Zhj;
import X.C911050Zhs;
import X.C911060Zht;
import X.C911070Zhu;
import X.C911080Zhv;
import X.C911100Zhx;
import X.C911110Zhy;
import X.C911120Zhz;
import X.C911130Zi0;
import X.C911140Zi1;
import X.C911150Zi2;
import X.C911160Zi3;
import X.C911170Zi4;
import X.C911200Zi7;
import X.C911210Zi8;
import X.C911220Zi9;
import X.C911250ZiC;
import X.C911390ZiQ;
import X.C911420ZiT;
import X.C911430ZiU;
import X.C911840Zj9;
import X.C911850ZjA;
import X.C911860ZjB;
import X.C911870ZjC;
import X.C912380Zk1;
import X.C912420Zk5;
import X.C912500ZkD;
import X.C913430Zli;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485280oe3;
import X.InterfaceC911040Zhr;
import X.InterfaceC911670Zis;
import Y.AActionS412S0200000_22;
import Y.AConsumerS109S0100000_22;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.api.business.asr.AsrPredictResult;
import com.bytedance.android.live.ai.api.business.asr.AsrResultStrategy;
import com.bytedance.android.live.ai.api.business.drawerPredict.DrawerPredictResult;
import com.bytedance.android.live.ai.api.business.drawerPredict.DrawerPredictResultStrategy;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter;
import com.bytedance.android.live.ai.impl.services.dynamicsr.DsrResult;
import com.bytedance.android.live.ai.impl.services.dynamicsr.SRStrategy;
import com.bytedance.android.live.ai.impl.services.enterPlusPurposePredict.EnterPlusPurposePredictManager;
import com.bytedance.android.live.ai.impl.services.gameDetailPreloadPrediction.GameDetailPreloadPredictResult;
import com.bytedance.android.live.ai.impl.services.gameDetailPreloadPrediction.GameDetailPreloadPredictResultStrategy;
import com.bytedance.android.live.ai.impl.services.gamePrediction.GamePredictResult;
import com.bytedance.android.live.ai.impl.services.gamePrediction.GamePredictResultStrategy;
import com.bytedance.android.live.ai.impl.services.gamepush.GamePushResult;
import com.bytedance.android.live.ai.impl.services.gamepush.GamePushResultStrategy;
import com.bytedance.android.live.ai.impl.services.innerPredict.InnerPredictResult;
import com.bytedance.android.live.ai.impl.services.innerPredict.InnerPredictResultStrategy;
import com.bytedance.android.live.ai.impl.services.liveAnomalyDetection.LiveAnomalyDetectManager;
import com.bytedance.android.live.ai.impl.services.liveFeature.LiveFeatureResult;
import com.bytedance.android.live.ai.impl.services.liveHeadPreload.LiveHeadPreloadPredictResult;
import com.bytedance.android.live.ai.impl.services.liveHeadPreload.LiveHeadPreloadPredictResultStrategy;
import com.bytedance.android.live.ai.impl.services.liveProfileCardPreload.ProfileCardPreloadPredictResult;
import com.bytedance.android.live.ai.impl.services.liveProfileCardPreload.ProfileCardPreloadPredictResultStrategy;
import com.bytedance.android.live.ai.impl.services.losspredict.LossStrategy;
import com.bytedance.android.live.ai.impl.services.losspredict.RoomLossPredictResult;
import com.bytedance.android.live.ai.impl.services.previewAutoEnter.PreviewAutoEnterPredictResult;
import com.bytedance.android.live.ai.impl.services.previewAutoEnter.PreviewAutoEnterPredictResultStrategy;
import com.bytedance.android.live.ai.impl.services.previewWormholePredict.PreviewWormholePredictResult;
import com.bytedance.android.live.ai.impl.services.previewWormholePredict.PreviewWormholePredictResultStrategy;
import com.bytedance.android.live.ai.impl.services.resolution.PredictResolutionStrategy;
import com.bytedance.android.live.ai.impl.services.resolution.ResolutionResult;
import com.bytedance.android.live.ai.impl.services.skylightPreload.SkylightPreloadPredictResult;
import com.bytedance.android.live.ai.impl.services.skylightPreload.SkylightPreloadPredictResultStrategy;
import com.bytedance.android.live.commonui.LIVE_AI_PREVIEW_PREDICT_CONFIG;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostGameCP;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ai.LiveAIConfig;
import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.LiveRevLinkPanelPreloadAiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS147S1100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class AlgorithmServiceRegistry {
    public static final Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(139));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(138));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(136));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(137));
        linkedHashMap.put(C910560Zh5.class, new CoreStrategy<C910560Zh5, C910190ZgU>() { // from class: X.0ZgS
            public DsrResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_super_resolution";
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C908210ZdI.LIZ.getValue().LIZLLL();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LJFF(C911460ZiX callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                new SSettingKey<C496800JTn>() { // from class: X.0ZgT
                    {
                        new Object() { // from class: X.0JTn

                            @SerializedName("max_temperature")
                            public float LIZ = 37.5f;

                            @SerializedName("min_battery")
                            public float LIZIZ = 15.0f;

                            @SerializedName("min_fps")
                            public float LIZJ = 45.0f;

                            @SerializedName("max_cpu_rate")
                            public float LIZLLL = 0.2f;

                            @SerializedName("max_pss_total")
                            public float LJ = 1200.0f;
                        };
                        new Object() { // from class: X.0JTn

                            @SerializedName("max_temperature")
                            public float LIZ = 37.5f;

                            @SerializedName("min_battery")
                            public float LIZIZ = 15.0f;

                            @SerializedName("min_fps")
                            public float LIZJ = 45.0f;

                            @SerializedName("max_cpu_rate")
                            public float LIZLLL = 0.2f;

                            @SerializedName("max_pss_total")
                            public float LJ = 1200.0f;
                        };
                    }
                }.getValue().getClass();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (DsrResult) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), DsrResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.dyn21.dsr", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_super_resolution", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                boolean z2;
                SRStrategy strategy;
                DsrResult dsrResult = this.LJ;
                if (dsrResult != null && (strategy = dsrResult.getStrategy()) != null && strategy.getSuperResolution() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                LIZIZ(new C910190ZgU(true, !z2, 4));
            }
        });
        linkedHashMap.put(C908640Zdz.class, new CoreStrategy<C908640Zdz, C908660Ze1>() { // from class: X.0ZgP
            public RoomLossPredictResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_quit_predict";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C273750AhO.LIZ.getValue().LIZJ();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C273750AhO.LIZ.getValue().LIZLLL();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (RoomLossPredictResult) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), RoomLossPredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.los.roo53", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_quit_predict", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                Integer numValueOf;
                Integer numValueOf2;
                Boolean boolIsExit;
                LossStrategy strategy;
                LossStrategy strategy2;
                Long roomId = null;
                LJI(null, str, jSONObject);
                RoomLossPredictResult roomLossPredictResult = this.LJ;
                if (roomLossPredictResult != null && (strategy2 = roomLossPredictResult.getStrategy()) != null) {
                    numValueOf = Integer.valueOf(strategy2.getQuitRoom());
                } else {
                    numValueOf = null;
                }
                RoomLossPredictResult roomLossPredictResult2 = this.LJ;
                if (roomLossPredictResult2 != null && (strategy = roomLossPredictResult2.getStrategy()) != null) {
                    numValueOf2 = Integer.valueOf(strategy.getRangeSecond());
                } else {
                    numValueOf2 = null;
                }
                RoomLossPredictResult roomLossPredictResult3 = this.LJ;
                if (roomLossPredictResult3 != null) {
                    boolIsExit = roomLossPredictResult3.isExit();
                } else {
                    boolIsExit = null;
                }
                RoomLossPredictResult roomLossPredictResult4 = this.LJ;
                if (roomLossPredictResult4 != null) {
                    roomId = roomLossPredictResult4.getRoomId();
                }
                C908660Ze1 c908660Ze1 = new C908660Ze1(boolIsExit, numValueOf, numValueOf2, roomId);
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null) {
                    InterfaceC912590ZkM featureManager = iFeatureService.getFeatureManager();
                    if (c908660Ze1.LIZ) {
                        long jLongValue = ((Number) featureManager.getFeature("will_quit_room_predict_time", 0L)).longValue();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - jLongValue > 600) {
                            Long lValueOf = Long.valueOf(jCurrentTimeMillis);
                            FeatureType featureType = FeatureType.DYNAMIC;
                            featureManager.LJIILL("will_quit_room_predict_time", lValueOf, featureType);
                            featureManager.LJIILL("will_quit_room_id", roomId, featureType);
                            featureManager.LJIILL("will_quit_room_sec", numValueOf2, featureType);
                            featureManager.LJIILL("will_quit_room", boolIsExit, FeatureType.DYNAMIC_MONITOR);
                        }
                    }
                }
                LIZIZ(c908660Ze1);
            }
        });
        linkedHashMap.put(C908490Zdk.class, new CoreStrategy<C908490Zdk, C908470Zdi>() { // from class: X.0ZgO
            public ResolutionResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_resolution";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C907840Zch.LIZ.getValue().LJ();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C907840Zch.LIZ.getValue().LIZLLL();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (ResolutionResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), ResolutionResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.res11.res56", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_resolution", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                int code;
                String message;
                String predict_resolution;
                PredictResolutionStrategy strategy = null;
                LJI(null, str, jSONObject);
                ResolutionResult resolutionResult = this.LJ;
                if (resolutionResult != null) {
                    code = resolutionResult.getCode();
                } else {
                    code = 0;
                }
                ResolutionResult resolutionResult2 = this.LJ;
                String str2 = "";
                if (resolutionResult2 == null || (message = resolutionResult2.getMessage()) == null) {
                    message = "";
                }
                ResolutionResult resolutionResult3 = this.LJ;
                if (resolutionResult3 != null && (strategy = resolutionResult3.getStrategy()) != null && (predict_resolution = strategy.getPredict_resolution()) != null) {
                    str2 = predict_resolution;
                }
                LIZIZ(new C908470Zdi(true, code, message, strategy, str2));
            }
        });
        linkedHashMap.put(C910750ZhO.class, new CoreStrategy<C910750ZhO, C910780ZhR>() { // from class: X.0ZhS
            public GamePredictResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_game_predict";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C910810ZhU.LIZ.getValue().LIZLLL();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C910810ZhU.LIZ.getValue().LIZIZ();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (GamePredictResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), GamePredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.gam119.gam120", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_game_predict", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                int code;
                String message;
                GamePredictResultStrategy strategy = null;
                LJI(null, str, jSONObject);
                GamePredictResult gamePredictResult = this.LJ;
                if (gamePredictResult != null) {
                    code = gamePredictResult.getCode();
                } else {
                    code = 0;
                }
                GamePredictResult gamePredictResult2 = this.LJ;
                if (gamePredictResult2 == null || (message = gamePredictResult2.getMessage()) == null) {
                    message = "";
                }
                GamePredictResult gamePredictResult3 = this.LJ;
                if (gamePredictResult3 != null) {
                    strategy = gamePredictResult3.getStrategy();
                }
                LIZIZ(new C910780ZhR(true, z, code, message, strategy));
            }
        });
        linkedHashMap.put(C910850ZhY.class, new CoreStrategy<C910850ZhY, C910860ZhZ>() { // from class: X.0Zha
            public GameDetailPreloadPredictResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "live_game_detail_preload";
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                if (new SSettingKey<C910890Zhc>() { // from class: X.0Zhb
                    {
                        new C910890Zhc();
                        new C910890Zhc();
                    }
                }.getValue().LIZ() == 1) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (GameDetailPreloadPredictResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), GameDetailPreloadPredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.gameDetailPreloadPrediction.GameDetailPreloadPredictStrategy", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-live_game_detail_preload", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                int code;
                String message;
                GameDetailPreloadPredictResultStrategy strategy = null;
                LJI(null, str, jSONObject);
                GameDetailPreloadPredictResult gameDetailPreloadPredictResult = this.LJ;
                if (gameDetailPreloadPredictResult != null) {
                    code = gameDetailPreloadPredictResult.getCode();
                } else {
                    code = 0;
                }
                GameDetailPreloadPredictResult gameDetailPreloadPredictResult2 = this.LJ;
                if (gameDetailPreloadPredictResult2 == null || (message = gameDetailPreloadPredictResult2.getMessage()) == null) {
                    message = "";
                }
                GameDetailPreloadPredictResult gameDetailPreloadPredictResult3 = this.LJ;
                if (gameDetailPreloadPredictResult3 != null) {
                    strategy = gameDetailPreloadPredictResult3.getStrategy();
                }
                LIZIZ(new C910860ZhZ(true, z, code, message, strategy, jSONObject));
            }
        });
        linkedHashMap.put(C910450Zgu.class, new CoreStrategy<C910450Zgu, C911860ZjB>() { // from class: X.0Ziz
            public DrawerPredictResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_drawer_predict_6";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C912280Zjr.LIZ.getValue().LJIIJJI();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C912280Zjr.LIZ.getValue().LJ();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (DrawerPredictResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), DrawerPredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.dra27.dra71", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_drawer_predict_6", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                DrawerPredictResultStrategy strategy;
                Integer predictAction;
                Boolean value;
                ArrayList<Float> rangeSec = null;
                LJI(null, str, jSONObject);
                DrawerPredictResult drawerPredictResult = this.LJ;
                if (drawerPredictResult != null) {
                    drawerPredictResult.getCode();
                }
                DrawerPredictResult drawerPredictResult2 = this.LJ;
                if (drawerPredictResult2 != null) {
                    drawerPredictResult2.getMessage();
                }
                DrawerPredictResult drawerPredictResult3 = this.LJ;
                if (drawerPredictResult3 != null) {
                    strategy = drawerPredictResult3.getStrategy();
                } else {
                    strategy = null;
                }
                C911860ZjB c911860ZjB = new C911860ZjB(true, strategy);
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null) {
                    InterfaceC912590ZkM featureManager = iFeatureService.getFeatureManager();
                    if (c911860ZjB.LIZ) {
                        if (strategy != null) {
                            predictAction = strategy.getPredictAction();
                        } else {
                            predictAction = null;
                        }
                        FeatureType featureType = FeatureType.DYNAMIC;
                        featureManager.LJIILL("drawer_predict_action", predictAction, featureType);
                        if (strategy != null) {
                            value = strategy.getValue();
                        } else {
                            value = null;
                        }
                        featureManager.LJIILL("drawer_predict_value", value, FeatureType.DYNAMIC_MONITOR);
                        if (strategy != null) {
                            rangeSec = strategy.getRangeSec();
                        }
                        featureManager.LJIILL("drawer_predict_range_sec", rangeSec, featureType);
                    }
                }
                LIZIZ(c911860ZjB);
            }
        });
        linkedHashMap.put(C910290Zge.class, new CoreStrategy<C910290Zge, C910160ZgR>() { // from class: X.0ZgQ
            public PreviewWormholePredictResult LJFF;
            public final String LJ = "LAI-PreviewWormholePredictStrategy";
            public final C908550Zdq LJI = C917970Zt2.LJIIIIZZ.getValue();

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_preview_wormhole_preload_predict";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C917970Zt2.LJIIIIZZ.getValue().LJIIL();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C917970Zt2.LJIIIIZZ.getValue().LJIILL();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJFF = (PreviewWormholePredictResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), PreviewWormholePredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.pre153.pre154", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_preview_wormhole_preload_predict", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                long jLongValue;
                Long triggerTime;
                PreviewWormholePredictResultStrategy strategy = null;
                LJI(null, str, jSONObject);
                PreviewWormholePredictResult previewWormholePredictResult = this.LJFF;
                if (previewWormholePredictResult != null) {
                    previewWormholePredictResult.getCode();
                }
                PreviewWormholePredictResult previewWormholePredictResult2 = this.LJFF;
                if (previewWormholePredictResult2 != null) {
                    previewWormholePredictResult2.getMessage();
                }
                PreviewWormholePredictResult previewWormholePredictResult3 = this.LJFF;
                if (previewWormholePredictResult3 != null) {
                    strategy = previewWormholePredictResult3.getStrategy();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (strategy != null && (triggerTime = strategy.getTriggerTime()) != null) {
                    jLongValue = triggerTime.longValue();
                } else {
                    jLongValue = 0;
                }
                if (jCurrentTimeMillis - jLongValue >= this.LJI.LJII()) {
                    boolean z2 = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ(this.LJ, "response is too late");
                } else {
                    LIZIZ(new C910160ZgR(true, strategy));
                }
            }
        });
        linkedHashMap.put(C911220Zi9.class, new CoreStrategy<C911220Zi9, Object>() { // from class: X.0ZiZ
            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                return false;
            }

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "live_gift_panel_rerank";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C911530Zie.LIZ.getValue().LIZLLL();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                C911530Zie c911530Zie = C911530Zie.LIZ;
                if (!c911530Zie.getValue().LIZ() && !c911530Zie.getValue().LIZIZ()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
            }
        });
        linkedHashMap.put(C912380Zk1.class, new CoreStrategy<C912380Zk1, C911870ZjC>() { // from class: X.0ZiP
            public AsrPredictResult LJ;
            public final LiveAiAsrConfig LJFF = C917970Zt2.LJIIIZ.getValue();

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_asr";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return this.LJFF.getShowToastEnable();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                String currentUserIdStr;
                InterfaceC912590ZkM featureManager;
                InterfaceC1485280oe3 interfaceC1485280oe3User;
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                    currentUserIdStr = "0";
                }
                boolean zLIZIZ = this.LJFF.LIZIZ(currentUserIdStr);
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                    featureManager.LJIILL("client_asr_enable", Boolean.valueOf(zLIZIZ), FeatureType.DYNAMIC);
                }
                return zLIZIZ;
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (AsrPredictResult) new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), AsrPredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.asr.asr7", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_asr", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZJ(C912200Zjj c912200Zjj, String str, JSONObject jSONObject) {
                super.LIZJ(c912200Zjj, str, jSONObject);
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                int code;
                String message;
                AsrResultStrategy strategy = null;
                LJI(null, str, jSONObject);
                AsrPredictResult asrPredictResult = this.LJ;
                if (asrPredictResult != null) {
                    code = asrPredictResult.getCode();
                } else {
                    code = 0;
                }
                AsrPredictResult asrPredictResult2 = this.LJ;
                if (asrPredictResult2 == null || (message = asrPredictResult2.getMessage()) == null) {
                    message = "";
                }
                AsrPredictResult asrPredictResult3 = this.LJ;
                if (asrPredictResult3 != null) {
                    strategy = asrPredictResult3.getStrategy();
                }
                LIZIZ(new C911870ZjC(true, code, message, strategy));
            }
        });
        linkedHashMap.put(C910730ZhM.class, new CoreStrategy<C910730ZhM, C910690ZhI>() { // from class: X.0ZhE
            public SkylightPreloadPredictResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_skylight_preload";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C910680ZhH.LIZ.getValue().LJIILJJIL();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C910680ZhH.LIZ.getValue().LJIIZILJ();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (SkylightPreloadPredictResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), SkylightPreloadPredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.sky5.sky9", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_skylight_preload", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                SkylightPreloadPredictResultStrategy strategy = null;
                LJI(null, str, jSONObject);
                SkylightPreloadPredictResult skylightPreloadPredictResult = this.LJ;
                if (skylightPreloadPredictResult != null) {
                    skylightPreloadPredictResult.getCode();
                }
                SkylightPreloadPredictResult skylightPreloadPredictResult2 = this.LJ;
                if (skylightPreloadPredictResult2 != null) {
                    skylightPreloadPredictResult2.getMessage();
                }
                SkylightPreloadPredictResult skylightPreloadPredictResult3 = this.LJ;
                if (skylightPreloadPredictResult3 != null) {
                    strategy = skylightPreloadPredictResult3.getStrategy();
                }
                LIZIZ(new C910690ZhI(true, strategy));
            }
        });
        linkedHashMap.put(C911200Zi7.class, new CoreStrategy<C911200Zi7, C911210Zi8>() { // from class: X.0Zi5
            public LiveFeatureResult LJ;

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C911580Zij.LIZ.getValue().LJI();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C911580Zij.LIZ.getValue().LIZIZ();
            }

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                String strLIZ = C911580Zij.LIZ.getValue().LIZ();
                if (strLIZ == null) {
                    return "aweme_live_feature_manager";
                }
                return strLIZ;
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (LiveFeatureResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), LiveFeatureResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.liv163.liv514", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-".concat(name()), "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                final boolean upload;
                final String features = null;
                LJI(null, str, jSONObject);
                LiveFeatureResult liveFeatureResult = this.LJ;
                if (liveFeatureResult != null) {
                    upload = liveFeatureResult.getUpload();
                } else {
                    upload = false;
                }
                LiveFeatureResult liveFeatureResult2 = this.LJ;
                if (liveFeatureResult2 != null) {
                    features = liveFeatureResult2.getFeatures();
                }
                InferResponse inferResponse = new InferResponse(upload, features) { // from class: X.0Zi8
                    {
                        super(true, false, 30);
                    }
                };
                if (inferResponse.LIZ && upload && features != null && features.length() > 0) {
                    final ImageFeatureReporter imageFeatureReporter = new ImageFeatureReporter();
                    TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: com.bytedance.android.live.ai.impl.recognition.vision.reporter.ImageFeatureReporter$uploadBussinessFeatures$1
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r2v19, types: [T, io.reactivex.disposables.Disposable, java.lang.Object] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            Room value;
                            long roomId;
                            String currentUserIdStr;
                            String str2;
                            InterfaceC1485280oe3 interfaceC1485280oe3User;
                            InterfaceC1162204Zt<Room> room;
                            String anchorId = null;
                            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
                                value = room.getValue();
                            } else {
                                value = null;
                            }
                            long streamId = -1;
                            if (value != null) {
                                roomId = value.getRoomId();
                                streamId = value.getStreamId();
                            } else {
                                roomId = -1;
                            }
                            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                                currentUserIdStr = GeckoXAdapter.INVALID_BUCKET_ID;
                            }
                            if (value != null) {
                                anchorId = value.getAnchorId();
                            }
                            if (TextUtils.equals(anchorId, currentUserIdStr)) {
                                str2 = "anchor";
                            } else {
                                str2 = "audience";
                            }
                            try {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(features));
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                String strLIZ = C1288280jWJ.LIZ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                imageFeatureReporter.getClass();
                                C913430Zli c913430Zli = new C913430Zli(1004, ImageFeatureReporter.LIZ(), "", 1, streamId, roomId, currentUserIdStr, "", CollectionsKt__CollectionsKt.emptyList(), strLIZ, 101);
                                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                ?? Subscribe = imageFeatureReporter.LJFF(c913430Zli).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new AActionS412S0200000_22(objectRef, imageFeatureReporter, 2)).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS147S1100000_22(imageFeatureReporter, str2, 0), 1), new AConsumerS109S0100000_22((Function1) new ALambdaS147S1100000_22(imageFeatureReporter, str2, 1), 1));
                                Intrinsics.checkNotNullExpressionValue(Subscribe, "subscribe(...)");
                                objectRef.element = Subscribe;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.rec4.vis.rep7.ImageFeatureReporter$uploadBussinessFeatures$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                linkedHashMap2.put("message", message);
                                linkedHashMap2.put("error_code", "-3");
                                linkedHashMap2.put("type", str2);
                                C2359291HGy.LIZLLL().sendLog("livesdk_security_feature_record", linkedHashMap2, Room.class, C274780Aj3.class);
                            }
                        }
                    });
                }
                LIZIZ(inferResponse);
            }
        });
        linkedHashMap.put(C911430ZiU.class, new CoreStrategy<C911430ZiU, C911850ZjA>() { // from class: X.0Zj1
            public PreviewAutoEnterPredictResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_preview_auto_enter";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C912240Zjn.LIZ.getValue().LJII();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                if (C912240Zjn.LIZ.getValue().LJI() != 0) {
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (PreviewAutoEnterPredictResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), PreviewAutoEnterPredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.pre46.pre90", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_preview_auto_enter", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                PreviewAutoEnterPredictResultStrategy strategy = null;
                LJI(null, str, jSONObject);
                PreviewAutoEnterPredictResult previewAutoEnterPredictResult = this.LJ;
                if (previewAutoEnterPredictResult != null) {
                    previewAutoEnterPredictResult.getCode();
                }
                PreviewAutoEnterPredictResult previewAutoEnterPredictResult2 = this.LJ;
                if (previewAutoEnterPredictResult2 != null) {
                    previewAutoEnterPredictResult2.getMessage();
                }
                PreviewAutoEnterPredictResult previewAutoEnterPredictResult3 = this.LJ;
                if (previewAutoEnterPredictResult3 != null) {
                    strategy = previewAutoEnterPredictResult3.getStrategy();
                }
                LIZIZ(new C911850ZjA(true, strategy));
            }
        });
        linkedHashMap.put(C911160Zi3.class, new CoreStrategy<C911160Zi3, C911840Zj9>() { // from class: X.0Zj0
            public InnerPredictResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_inner_first_room_exit";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                if (!C911830Zj8.LIZ.getValue().LJFF() && !C911820Zj7.LIZ.getValue().LIZJ()) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                if (!C911830Zj8.LIZ.getValue().LIZJ() && !C911820Zj7.LIZ.getValue().LIZIZ()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (InnerPredictResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), InnerPredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.inn7.inn19", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_inner_first_room_exit", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                InnerPredictResultStrategy strategy;
                String predictType;
                InterfaceC912590ZkM featureManager;
                Map<String, Object> resultMap = null;
                LJI(null, str, jSONObject);
                InnerPredictResult innerPredictResult = this.LJ;
                if (innerPredictResult != null) {
                    innerPredictResult.getCode();
                }
                InnerPredictResult innerPredictResult2 = this.LJ;
                if (innerPredictResult2 != null) {
                    innerPredictResult2.getMessage();
                }
                InnerPredictResult innerPredictResult3 = this.LJ;
                if (innerPredictResult3 != null) {
                    strategy = innerPredictResult3.getStrategy();
                } else {
                    strategy = null;
                }
                C911840Zj9 c911840Zj9 = new C911840Zj9(true, strategy);
                if (c911840Zj9.LIZ) {
                    if (strategy == null || (predictType = strategy.getPredictType()) == null) {
                        predictType = "";
                    }
                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                    if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                        try {
                            String strConcat = "live_inner_predict_result_".concat(predictType);
                            if (strategy != null) {
                                resultMap = strategy.getResultMap();
                            }
                            featureManager.LJII(resultMap, strConcat);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.inn7.inn19", "pufeatstr3", "java/lang/Exception", ProfileManager.VERSION);
                            C911390ZiQ.LIZIZ("LAI-InnerPredictStrategy", "put result failed");
                        }
                    }
                }
                LIZIZ(c911840Zj9);
            }
        });
        linkedHashMap.put(C910340Zgj.class, new CoreStrategy<C910340Zgj, C910390Zgo>() { // from class: X.0Zgl
            public LiveHeadPreloadPredictResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_head_preload";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C910380Zgn.LIZ.getValue().LJI();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C910380Zgn.LIZ.getValue().LIZ();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (LiveHeadPreloadPredictResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), LiveHeadPreloadPredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.liv660.liv661", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_head_preload", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LiveHeadPreloadPredictResultStrategy strategy = null;
                LJI(null, str, jSONObject);
                LiveHeadPreloadPredictResult liveHeadPreloadPredictResult = this.LJ;
                if (liveHeadPreloadPredictResult != null) {
                    liveHeadPreloadPredictResult.getCode();
                }
                LiveHeadPreloadPredictResult liveHeadPreloadPredictResult2 = this.LJ;
                if (liveHeadPreloadPredictResult2 != null) {
                    liveHeadPreloadPredictResult2.getMessage();
                }
                LiveHeadPreloadPredictResult liveHeadPreloadPredictResult3 = this.LJ;
                if (liveHeadPreloadPredictResult3 != null) {
                    strategy = liveHeadPreloadPredictResult3.getStrategy();
                }
                LIZIZ(new C910390Zgo(true, strategy));
            }
        });
        linkedHashMap.put(C910410Zgq.class, new CoreStrategy<C910410Zgq, C910230ZgY>() { // from class: X.0ZgV
            public static final boolean LJFF;
            public static final boolean LJI;
            public ProfileCardPreloadPredictResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_profile_card_preload";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return LJI;
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return LJFF;
            }

            static {
                C910210ZgW c910210ZgW = C910210ZgW.LIZ;
                LJFF = c910210ZgW.getValue().LIZIZ();
                LJI = c910210ZgW.getValue().LIZJ();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (ProfileCardPreloadPredictResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), ProfileCardPreloadPredictResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.liv138.pro130", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-aweme_live_profile_card_preload", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                final ProfileCardPreloadPredictResultStrategy strategy;
                Map<String, Object> resultMap;
                InterfaceC912590ZkM featureManager;
                InterfaceC1162204Zt<Room> room;
                Room value;
                Long lValueOf = null;
                LJI(null, str, jSONObject);
                ProfileCardPreloadPredictResult profileCardPreloadPredictResult = this.LJ;
                if (profileCardPreloadPredictResult != null) {
                    profileCardPreloadPredictResult.getCode();
                }
                ProfileCardPreloadPredictResult profileCardPreloadPredictResult2 = this.LJ;
                if (profileCardPreloadPredictResult2 != null) {
                    profileCardPreloadPredictResult2.getMessage();
                }
                ProfileCardPreloadPredictResult profileCardPreloadPredictResult3 = this.LJ;
                if (profileCardPreloadPredictResult3 != null) {
                    strategy = profileCardPreloadPredictResult3.getStrategy();
                } else {
                    strategy = null;
                }
                final boolean z2 = true;
                InferResponse inferResponse = new InferResponse(z2, strategy) { // from class: X.0ZgY
                };
                if (inferResponse.LIZ && strategy != null && (resultMap = strategy.getResultMap()) != null) {
                    String strValueOf = String.valueOf(resultMap.get("predict_room_id"));
                    RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                        lValueOf = Long.valueOf(value.getId());
                    }
                    if (!Intrinsics.areEqual(strValueOf, String.valueOf(lValueOf))) {
                        C2359291HGy.LIZLLL().sendLog("livesdk_profile_pre_request_predict", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_same_room", "0")), Room.class, C274780Aj3.class);
                    } else {
                        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                            featureManager.LJII(resultMap.get("predict_value"), "profile_card_preload_predict_result");
                        }
                    }
                }
                LIZIZ(inferResponse);
            }
        });
        linkedHashMap.put(C910910Zhe.class, new CoreStrategy<C910910Zhe, C910920Zhf>() { // from class: X.0Zhg
            public GamePushResult LJ;

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return true;
            }

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "live_game_push";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                try {
                    this.LJ = (GamePushResult) GsonHelper.get().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(resultJson), GamePushResult.class);
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.gam164.gam165", "pares1", "java/lang/Exception", ProfileManager.VERSION);
                    boolean z = C911390ZiQ.LIZ;
                    C911390ZiQ.LIZIZ("AiService-live_game_push", "data parse failed");
                    return false;
                }
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                String message;
                GamePushResultStrategy strategy = null;
                LJI(null, str, jSONObject);
                GamePushResult gamePushResult = this.LJ;
                if (gamePushResult != null) {
                    gamePushResult.getCode();
                }
                GamePushResult gamePushResult2 = this.LJ;
                if (gamePushResult2 == null || (message = gamePushResult2.getMessage()) == null) {
                    message = "";
                }
                GamePushResult gamePushResult3 = this.LJ;
                if (gamePushResult3 != null) {
                    strategy = gamePushResult3.getStrategy();
                }
                C910920Zhf c910920Zhf = new C910920Zhf(true, z, message, strategy);
                if (!z) {
                    LIZIZ(c910920Zhf);
                    return;
                }
                if (strategy != null && strategy.getType() == 1000) {
                    IHostGameCP iHostGameCP = (IHostGameCP) ServiceManager.getService(IHostGameCP.class);
                    if (iHostGameCP != null) {
                        iHostGameCP.checkInstallFailPushTips();
                    }
                    C911390ZiQ.LIZ("LAI-GamePushManager", "request game start to predict");
                }
            }
        });
        linkedHashMap.put(C910430Zgs.class, new CoreStrategy<C910430Zgs, C910960Zhj>() { // from class: X.0Zhh
            public static final boolean LJFF;
            public static final boolean LJI;
            public JSONObject LJ;

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "aweme_live_preview_show_score_predict";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return LJI;
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return LJFF;
            }

            static {
                LIVE_AI_PREVIEW_PREDICT_CONFIG live_ai_preview_predict_config = LIVE_AI_PREVIEW_PREDICT_CONFIG.INSTANCE;
                LJFF = live_ai_preview_predict_config.getValue().getEnable();
                LJI = live_ai_preview_predict_config.getValue().getShowToastEnable();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                this.LJ = resultJson;
                return true;
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
                LIZIZ(new C910960Zhj(true, this.LJ));
            }
        });
        linkedHashMap.put(C911140Zi1.class, new CoreStrategy<C911140Zi1, C911070Zhu>() { // from class: X.0Zhn
            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                return true;
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return true;
            }

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "incentive_interface_preloading";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                LIZIZ(new C911070Zhu(jSONObject));
            }
        });
        linkedHashMap.put(C911170Zi4.class, new CoreStrategy<C911170Zi4, Object>() { // from class: X.0ZiM
            public JSONObject LJ = new JSONObject();

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "live_anomaly_detection";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C911560Zih.LIZ.getValue().getShowToastEnable();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C911560Zih.LIZ.getValue().isAnchorDetectEnable();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                this.LJ = resultJson;
                return true;
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZJ(C912200Zjj c912200Zjj, String str, JSONObject jSONObject) {
                super.LIZJ(c912200Zjj, str, jSONObject);
                LiveAnomalyDetectManager.a.LIZJ(this.LJ, this.LIZIZ, c912200Zjj);
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
                LiveAnomalyDetectManager.a.LIZJ(this.LJ, this.LIZIZ, null);
            }
        });
        linkedHashMap.put(C911110Zhy.class, new CoreStrategy<C911110Zhy, Object>() { // from class: X.0Zia
            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                return false;
            }

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "live_gift_list_preload";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C911530Zie.LIZ.getValue().LIZLLL();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C911530Zie.LIZ.getValue().getGiftListPreloadEnable();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
            }
        });
        linkedHashMap.put(C911100Zhx.class, new CoreStrategy<C911100Zhx, Object>() { // from class: X.0ZiY
            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                return false;
            }

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "live_gift_resource_preload";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C911530Zie.LIZ.getValue().LIZLLL();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C911530Zie.LIZ.getValue().LIZJ();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
            }
        });
        linkedHashMap.put(C911250ZiC.class, new CoreStrategy<C911250ZiC, Object>() { // from class: X.0ZiB
            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                return false;
            }

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "live_galileo_pk_reload";
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return new SSettingKey<LiveRevLinkPanelPreloadAiConfig>() { // from class: X.0ZiE
                    {
                        new LiveRevLinkPanelPreloadAiConfig();
                        new LiveRevLinkPanelPreloadAiConfig();
                    }
                }.getValue().getEnable();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
            }
        });
        linkedHashMap.put(C911120Zhz.class, new CoreStrategy<C911120Zhz, C911050Zhs>() { // from class: X.0Zhp
            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                return true;
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return true;
            }

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "live_charge_preorder";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                LIZIZ(new C911050Zhs(jSONObject));
            }
        });
        linkedHashMap.put(C911150Zi2.class, new CoreStrategy<C911150Zi2, C911080Zhv>() { // from class: X.0Zho
            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                return true;
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return true;
            }

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "live_sheild_incentive_panel";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                LIZIZ(new C911080Zhv(jSONObject));
            }
        });
        linkedHashMap.put(C911130Zi0.class, new CoreStrategy<C911130Zi0, C911060Zht>() { // from class: X.0Zhm
            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                return true;
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return true;
            }

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "incentive_feedback_management";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                LIZIZ(new C911060Zht(jSONObject));
            }
        });
        linkedHashMap.put(C911420ZiT.class, new CoreStrategy<C911420ZiT, Object>() { // from class: X.0ZiO
            public JSONObject LJ = new JSONObject();

            @Override // X.InterfaceC911090Zhw
            public final String name() {
                return "awe_enter_plus_purpose";
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJII() {
                return C911550Zig.LIZ.getValue().getShowToastEnable();
            }

            @Override // X.InterfaceC911090Zhw
            public final boolean isEnable() {
                return C911550Zig.LIZ.getValue().getEnable();
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final boolean LJ(JSONObject resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                this.LJ = resultJson;
                return true;
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZJ(C912200Zjj c912200Zjj, String str, JSONObject jSONObject) {
                super.LIZJ(c912200Zjj, str, jSONObject);
                EnterPlusPurposePredictManager.a.LIZJ(this.LJ, this.LIZIZ, c912200Zjj);
            }

            @Override // com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy
            public final void LIZLLL(String str, JSONObject jSONObject, boolean z) {
                LJI(null, str, jSONObject);
                EnterPlusPurposePredictManager.a.LIZJ(this.LJ, this.LIZIZ, null);
            }
        });
    }

    public static Pair LIZ(AbstractC911030Zhq abstractC911030Zhq) {
        ConcurrentHashMap<String, String> concurrentHashMapLIZ;
        String str;
        JSONObject jSONObject;
        List<String> list;
        String portrait;
        Map mapEmptyMap;
        List<String> list2;
        if (abstractC911030Zhq != null) {
            Lazy lazy = LIZIZ;
            if (((LiveAIConfig) lazy.getValue()).getEnable()) {
                CoreStrategy coreStrategy = (CoreStrategy) ((LinkedHashMap) LIZ).get(abstractC911030Zhq.getClass());
                if (coreStrategy == null) {
                    return TuplesKt.to(Boolean.FALSE, "strategy not in strategyMap");
                }
                boolean z = C911390ZiQ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dispatch inference request, ");
                sb.append(abstractC911030Zhq.LIZJ);
                sb.append(" -> ");
                sb.append(coreStrategy.name());
                C911390ZiQ.LIZ("LAI-AlgorithmServiceRegistry", StringBuilderCache.release(sb));
                if (!coreStrategy.isEnable()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("the config of strategy ");
                    sb2.append(coreStrategy.name());
                    sb2.append(" is disable");
                    String strRelease = StringBuilderCache.release(sb2);
                    C911390ZiQ.LIZLLL("LAI-AlgorithmServiceRegistry", strRelease);
                    return TuplesKt.to(Boolean.FALSE, strRelease);
                }
                String strName = coreStrategy.name();
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (((Boolean) LIZJ.getValue()).booleanValue()) {
                    if (iFeatureService != null) {
                        Map map = (Map) LIZLLL.getValue();
                        if (map != null && (list2 = (List) map.get(strName)) != null && !list2.isEmpty()) {
                            JSONObject jSONObject2 = new JSONObject();
                            for (String str2 : list2) {
                                Object obj = new Object();
                                Object feature = iFeatureService.getFeatureManager().getFeature(str2, obj);
                                if (!Intrinsics.areEqual(feature, obj)) {
                                    jSONObject2.put(str2, feature);
                                }
                            }
                            abstractC911030Zhq.LIZLLL.putOpt("live_feature_manager", jSONObject2);
                        }
                        Map map2 = (Map) LJ.getValue();
                        if (map2 != null && (list = (List) map2.get(strName)) != null && !list.isEmpty()) {
                            JSONObject jSONObject3 = new JSONObject();
                            if (list.contains("all")) {
                                InterfaceC911040Zhr livePortraitCenterService = iFeatureService.getLivePortraitCenterService();
                                if (livePortraitCenterService == null || (mapEmptyMap = livePortraitCenterService.LIZ(1)) == null) {
                                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                                }
                                for (Map.Entry entry : mapEmptyMap.entrySet()) {
                                    jSONObject3.putOpt((String) entry.getKey(), entry.getValue());
                                }
                            } else {
                                for (String str3 : list) {
                                    InterfaceC911040Zhr livePortraitCenterService2 = iFeatureService.getLivePortraitCenterService();
                                    if (livePortraitCenterService2 != null) {
                                        portrait = livePortraitCenterService2.getPortrait(str3);
                                    } else {
                                        portrait = null;
                                    }
                                    jSONObject3.putOpt(str3, portrait);
                                }
                            }
                            abstractC911030Zhq.LIZLLL.putOpt("portrait_center", jSONObject3);
                        }
                    }
                } else if (((LiveAIConfig) lazy.getValue()).getPutFeatureMapEnable() && iFeatureService != null && abstractC911030Zhq.LJ) {
                    abstractC911030Zhq.LIZLLL.putOpt("live_feature_manager", C599802Fl.LIZIZ(iFeatureService.getFeatureManager().LJI(((LiveAIConfig) lazy.getValue()).getUpdateFeatureMapEnable())));
                    InterfaceC911040Zhr livePortraitCenterService3 = iFeatureService.getLivePortraitCenterService();
                    if (livePortraitCenterService3 != null && (concurrentHashMapLIZ = livePortraitCenterService3.LIZ(1)) != null) {
                        abstractC911030Zhq.LIZLLL.putOpt("portrait_center", C599802Fl.LIZIZ(concurrentHashMapLIZ));
                    }
                }
                coreStrategy.LIZLLL = abstractC911030Zhq;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(coreStrategy.name());
                AbstractC911030Zhq abstractC911030Zhq2 = coreStrategy.LIZLLL;
                if (abstractC911030Zhq2 != null) {
                    str = abstractC911030Zhq2.LIZ;
                } else {
                    str = null;
                }
                sb3.append(str);
                coreStrategy.LIZ = StringBuilderCache.release(sb3);
                boolean z2 = C911390ZiQ.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("runTask ");
                sb4.append(coreStrategy.name());
                C911390ZiQ.LIZLLL("LAI-AlgorithmServiceRegistry", StringBuilderCache.release(sb4));
                coreStrategy.LJFF(coreStrategy.LIZJ);
                InterfaceC911670Zis interfaceC911670ZisLIZ = C912500ZkD.LIZ();
                String strName2 = coreStrategy.name();
                AbstractC911030Zhq abstractC911030Zhq3 = coreStrategy.LIZLLL;
                if (abstractC911030Zhq3 != null) {
                    jSONObject = abstractC911030Zhq3.LIZLLL;
                } else {
                    jSONObject = null;
                }
                interfaceC911670ZisLIZ.LIZ(strName2, new C0UVG(jSONObject), new C912420Zk5(false, null, 1.0f), coreStrategy.LIZJ);
                return TuplesKt.to(Boolean.TRUE, "success");
            }
        }
        boolean z3 = C911390ZiQ.LIZ;
        C911390ZiQ.LIZLLL("LAI-AlgorithmServiceRegistry", "request is null or ai config disable");
        return TuplesKt.to(Boolean.FALSE, "request is null or ai config disable");
    }
}
