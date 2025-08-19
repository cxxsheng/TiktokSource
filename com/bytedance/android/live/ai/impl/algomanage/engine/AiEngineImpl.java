package com.bytedance.android.live.ai.impl.algomanage.engine;

import X.AbstractC912520ZkF;
import X.C0UVG;
import X.C1486130ofQ;
import X.C1606010rmm;
import X.C2359291HGy;
import X.C442650HHg;
import X.C911390ZiQ;
import X.C911510Zic;
import X.C911580Zij;
import X.C911880ZjD;
import X.C912190Zji;
import X.C912200Zjj;
import X.C912420Zk5;
import X.C912570ZkK;
import X.C917970Zt2;
import X.InterfaceC912220Zjl;
import X.InterfaceC912490ZkC;
import X.InterfaceC912540ZkH;
import X.InterfaceC912590ZkM;
import X.RunnableC911900ZjF;
import android.app.Application;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.api.engine.InferModelInfo;
import com.bytedance.android.live.ai.impl.services.AlgorithmConfig;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.config.ai.LiveAIConfig;
import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYDIDCallback;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PTYSetupCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PTYUIDCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYModelInfo;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYSetupInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class AiEngineImpl extends AbstractC912520ZkF {
    public static final LiveAIConfig LIZLLL;
    public static final String LJ;
    public static final boolean LJFF;
    public final AiEngineImpl$didCallback$1 LIZ = new PTYDIDCallback() { // from class: com.bytedance.android.live.ai.impl.algomanage.engine.AiEngineImpl$didCallback$1
        @Override // com.bytedance.pitaya.api.PTYDIDCallback
        public String getDid() {
            String serverDeviceId = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId();
            Intrinsics.checkNotNullExpressionValue(serverDeviceId, "getServerDeviceId(...)");
            return serverDeviceId;
        }
    };
    public final AiEngineImpl$uidCallback$1 LIZIZ = new PTYUIDCallback() { // from class: com.bytedance.android.live.ai.impl.algomanage.engine.AiEngineImpl$uidCallback$1
        @Override // com.bytedance.pitaya.api.PTYUIDCallback
        public String getUid() {
            String curUserId;
            IHostUser iHostUserUser;
            C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
            if (c1486130ofQ != null && (iHostUserUser = c1486130ofQ.user()) != null) {
                curUserId = iHostUserUser.getCurUserId();
            } else {
                curUserId = null;
            }
            return String.valueOf(curUserId);
        }
    };
    public final AiEngineImpl$hostSetupCallback$1 LIZJ = new PTYSetupCallback() { // from class: com.bytedance.android.live.ai.impl.algomanage.engine.AiEngineImpl$hostSetupCallback$1
        @Override // com.bytedance.pitaya.api.PTYSetupCallback
        public void onResult(boolean z, PTYError pTYError) {
            Integer numValueOf;
            String str;
            boolean z2 = C911390ZiQ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("host setup ");
            sb.append(z);
            sb.append(" with ");
            Integer numValueOf2 = null;
            if (pTYError != null) {
                numValueOf = Integer.valueOf(pTYError.getCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            C911390ZiQ.LIZ("LAI-AiEngine", StringBuilderCache.release(sb));
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("report_position", "host_setup_callback");
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[1] = TuplesKt.to("success", str);
            if (pTYError != null) {
                numValueOf2 = Integer.valueOf(pTYError.getCode());
            }
            pairArr[2] = TuplesKt.to("error_code", String.valueOf(numValueOf2));
            iLiveLoggerLIZLLL.sendLog("liveai_inference", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
            this.this$0.getClass();
            AiEngineImpl.LJI();
        }
    };

    @Override // X.AbstractC912520ZkF, X.InterfaceC911670Zis
    public final void init() {
        HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener() { // from class: com.bytedance.android.live.ai.impl.algomanage.engine.AiEngineImpl.init.1
            @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
            public void onHostSetup(boolean z) {
                if (z) {
                    if (AiEngineImpl.LIZLLL.getEnableInitPitaya()) {
                        AiEngineImpl aiEngineImpl = AiEngineImpl.this;
                        aiEngineImpl.getClass();
                        String str = AiEngineImpl.LJ;
                        String strValueOf = String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getUpdateVersionCode());
                        String channel = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getChannel();
                        Intrinsics.checkNotNullExpressionValue(channel, "getChannel(...)");
                        PTYSetupInfo pTYSetupInfo = new PTYSetupInfo(str, strValueOf, channel, aiEngineImpl.LIZ, aiEngineImpl.LIZIZ, null, null, 2, true, null, 2, null, false, Logger.debug(), null);
                        IPitayaCore core = PitayaCoreFactory.getCore(str);
                        Application applicationLIZ = C442650HHg.LIZ();
                        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
                        core.setup(applicationLIZ, pTYSetupInfo, aiEngineImpl.LIZJ);
                        return;
                    }
                    AiEngineImpl.this.getClass();
                    AiEngineImpl.LJI();
                }
            }
        });
    }

    @Override // X.AbstractC912520ZkF, X.InterfaceC911670Zis
    public final boolean isReady() {
        return PitayaCoreFactory.getCore(LJ).isReady();
    }

    static {
        LiveAIConfig value = C911510Zic.LIZ.getValue();
        LIZLLL = value;
        LJ = value.getAid();
        LJFF = value.getShowToastEnable();
    }

    public static void LJI() {
        InterfaceC912590ZkM featureManager;
        C1486130ofQ c1486130ofQ;
        IHostAction iHostActionAction;
        boolean z = C911390ZiQ.LIZ;
        C911390ZiQ.LIZ("LAI-AiEngine", "AiEngineImpl prepareAfterInit");
        C912570ZkK c912570ZkK = C912570ZkK.LIZ;
        Boolean enable = C912570ZkK.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(enable, "enable");
        if (enable.booleanValue() && (c1486130ofQ = C1606010rmm.LIZIZ) != null && (iHostActionAction = c1486130ofQ.action()) != null) {
            iHostActionAction.registerFeatureProducer(c912570ZkK);
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            featureManager = iFeatureService.getFeatureManager();
            if (featureManager != null) {
                featureManager.LJII(Boolean.TRUE, "ai_engine_ready");
            }
        } else {
            featureManager = null;
        }
        FeatureUtils.LIZJ(ProfileManager.VERSION);
        LiveAiAsrConfig value = C917970Zt2.LJIIIZ.getValue();
        if (value.isAsrServiceEnabled() && value.getPredictEnableWhenAiReady() && (!value.getStartLiveCountLimitEnable() || (featureManager != null && ((Number) featureManager.getFeature("recent_start_live_count", 0)).intValue() > 0))) {
            UtilityKotlinExtentionsKt.LJIIZILJ(value.getPredictDelayWhenAiReady(), false, false, AFLambdaS320S0000000_22.get$arr$(134));
        }
        C911580Zij c911580Zij = C911580Zij.LIZ;
        if (c911580Zij.getValue().LIZIZ()) {
            if (c911580Zij.getValue().LIZLLL()) {
                C911880ZjD c911880ZjD = C911880ZjD.a;
                C911880ZjD.b = TTExecutors.getScheduledThreadPool().scheduleAtFixedRate(C911880ZjD.h, 0L, C911880ZjD.e, TimeUnit.MILLISECONDS);
            } else {
                C911880ZjD c911880ZjD2 = C911880ZjD.a;
                TTExecutors.getScheduledThreadPool().schedule(RunnableC911900ZjF.a, 0L, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // X.AbstractC912520ZkF, X.InterfaceC911670Zis
    public final void LIZLLL(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        PitayaCoreFactory.getCore(LJ).removeApplogRunEventCallback(businessName);
    }

    @Override // X.AbstractC912520ZkF, X.InterfaceC911670Zis
    public final void removeMessageHandler(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        PitayaCoreFactory.getCore(LJ).removeMessageHandler(businessName);
    }

    @Override // X.AbstractC912520ZkF, X.InterfaceC911670Zis
    public final void releaseEngine(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        if (!isReady()) {
            return;
        }
        PitayaCoreFactory.getCore(LJ).releaseEngine(businessName);
    }

    public static List LJFF(PTYPackageInfo pTYPackageInfo) {
        List<PTYModelInfo> models;
        if (pTYPackageInfo != null && (models = pTYPackageInfo.getModels()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(models, 10));
            for (PTYModelInfo pTYModelInfo : models) {
                arrayList.add(new InferModelInfo(pTYModelInfo.getName(), pTYModelInfo.getVersion(), pTYModelInfo.getEngineType(), pTYModelInfo.getModelGroup(), pTYModelInfo.getOriginModelPath()));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.AbstractC912520ZkF, X.InterfaceC911670Zis
    public void onAppLogEvent(String str, JSONObject jSONObject) {
        C1606010rmm.LIZIZ.action().onPitayaAppLogEvent(str, jSONObject);
    }

    @Override // X.AbstractC912520ZkF, X.InterfaceC911670Zis
    public final void LIZIZ(String business, final InterfaceC912220Zjl handler) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(handler, "handler");
        PitayaCoreFactory.getCore(LJ).registerMessageHandler(business, new PTYMessageHandler() { // from class: com.bytedance.android.live.ai.impl.algomanage.engine.AiEngineImpl$registerMessageHandler$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.this$0.getClass();
                Pair pair = new Pair(message.optString("method_name", ""), message.optJSONObject("message_info"));
                String str = (String) pair.getFirst();
                JSONObject jSONObject = (JSONObject) pair.getSecond();
                boolean z = C911390ZiQ.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MessageHandler onMessage, message: ");
                sb.append(message);
                C911390ZiQ.LIZ("LAI-AiEngine", StringBuilderCache.release(sb));
                if (!(!StringsKt__StringsKt.isBlank(str)) && jSONObject == null) {
                    return handler.onMessage(message);
                }
                return handler.onMessage(str, jSONObject);
            }
        });
    }

    @Override // X.InterfaceC911670Zis
    public final void LIZJ(String name, final InterfaceC912540ZkH callback) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(callback, "callback");
        PitayaCoreFactory.getCore(LJ).queryPackage(name, new PTYPackageCallback() { // from class: com.bytedance.android.live.ai.impl.algomanage.engine.AiEngineImpl$queryPackages$1
            @Override // com.bytedance.pitaya.api.PTYPackageCallback
            public void onResult(boolean z, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                String name2;
                InterfaceC912540ZkH interfaceC912540ZkH = callback;
                if (pTYError != null) {
                    pTYError.getCode();
                    pTYError.getSubCode();
                    pTYError.getSummary();
                }
                String version = null;
                if (pTYPackageInfo != null) {
                    name2 = pTYPackageInfo.getName();
                    version = pTYPackageInfo.getVersion();
                } else {
                    name2 = null;
                }
                this.getClass();
                interfaceC912540ZkH.LIZ(z, new AlgorithmPackageInfo(name2, version, (List<InferModelInfo>) AiEngineImpl.LJFF(pTYPackageInfo)));
            }
        });
    }

    @Override // X.AbstractC912520ZkF, X.InterfaceC911670Zis
    public final void LJ(final String businessName, final InterfaceC912490ZkC callback) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register applog run event callback");
        sb.append(businessName);
        C911390ZiQ.LIZ("LAI-AiEngine", StringBuilderCache.release(sb));
        PitayaCoreFactory.getCore(LJ).registerApplogRunEventCallback(businessName, new PTYTaskResultCallback() { // from class: com.bytedance.android.live.ai.impl.algomanage.engine.AiEngineImpl$registerAppLogRunEventCallback$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z2, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                Integer numValueOf;
                Integer numValueOf2;
                String summary;
                JSONObject params;
                String name;
                boolean z3 = C911390ZiQ.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("applog runTask ");
                sb2.append(businessName);
                sb2.append(",success is ");
                sb2.append(z2);
                C911390ZiQ.LIZLLL("LAI-AiEngine", StringBuilderCache.release(sb2));
                this.LJII(businessName, z2, pTYTaskData, pTYError, true);
                InterfaceC912490ZkC interfaceC912490ZkC = callback;
                String version = null;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                    summary = pTYError.getSummary();
                } else {
                    numValueOf = null;
                    numValueOf2 = null;
                    summary = null;
                }
                C912200Zjj c912200Zjj = new C912200Zjj(numValueOf, numValueOf2, summary);
                if (pTYTaskData != null) {
                    params = pTYTaskData.getParams();
                } else {
                    params = null;
                }
                C912190Zji c912190Zji = new C912190Zji(params);
                if (pTYPackageInfo != null) {
                    name = pTYPackageInfo.getName();
                    version = pTYPackageInfo.getVersion();
                } else {
                    name = null;
                }
                this.getClass();
                interfaceC912490ZkC.LIZ(z2, c912200Zjj, c912190Zji, new AlgorithmPackageInfo(name, version, (List<InferModelInfo>) AiEngineImpl.LJFF(pTYPackageInfo)), true);
            }
        });
    }

    @Override // X.InterfaceC911670Zis
    public final void LIZ(final String businessName, C0UVG inputData, C912420Zk5 taskConfig, final InterfaceC912490ZkC callback) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean z = C911390ZiQ.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send runTask begin ");
        sb.append(businessName);
        C911390ZiQ.LIZ("LAI-AiEngine", StringBuilderCache.release(sb));
        PitayaCoreFactory.getCore(LJ).runTask(businessName, new PTYTaskData(inputData.LIZ), new PTYTaskConfig(taskConfig.LIZ, taskConfig.LIZIZ, taskConfig.LIZJ), new PTYTaskResultCallback() { // from class: com.bytedance.android.live.ai.impl.algomanage.engine.AiEngineImpl$runTask$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z2, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                Integer numValueOf;
                Integer numValueOf2;
                String summary;
                JSONObject params;
                String name;
                boolean z3 = C911390ZiQ.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("actively runTask ");
                sb2.append(businessName);
                sb2.append(", success is ");
                sb2.append(z2);
                C911390ZiQ.LIZLLL("LAI-AiEngine", StringBuilderCache.release(sb2));
                this.LJII(businessName, z2, pTYTaskData, pTYError, false);
                InterfaceC912490ZkC interfaceC912490ZkC = callback;
                String version = null;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                    summary = pTYError.getSummary();
                } else {
                    numValueOf = null;
                    numValueOf2 = null;
                    summary = null;
                }
                C912200Zjj c912200Zjj = new C912200Zjj(numValueOf, numValueOf2, summary);
                if (pTYTaskData != null) {
                    params = pTYTaskData.getParams();
                } else {
                    params = null;
                }
                C912190Zji c912190Zji = new C912190Zji(params);
                if (pTYPackageInfo != null) {
                    name = pTYPackageInfo.getName();
                    version = pTYPackageInfo.getVersion();
                } else {
                    name = null;
                }
                this.getClass();
                interfaceC912490ZkC.LIZ(z2, c912200Zjj, c912190Zji, new AlgorithmPackageInfo(name, version, (List<InferModelInfo>) AiEngineImpl.LJFF(pTYPackageInfo)), false);
            }
        });
    }

    public final void LJII(String str, boolean z, PTYTaskData pTYTaskData, PTYError pTYError, boolean z2) {
        String str2;
        final List arrayList;
        if (LJFF) {
            if (z2) {
                str2 = "applog runTask";
            } else {
                str2 = "actively runTask";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append("\n ");
            sb.append(str);
            sb.append("\n success is ");
            sb.append(z);
            sb.append("\n outputData is ");
            sb.append(pTYTaskData);
            sb.append("\n error is ");
            sb.append(pTYError);
            sb.append('\n');
            String strRelease = StringBuilderCache.release(sb);
            if (!isReady()) {
                arrayList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                List<String> packageList = AlgorithmConfig.INSTANCE.getPackageList();
                arrayList = new ArrayList();
                Iterator<String> it = packageList.iterator();
                while (it.hasNext()) {
                    PitayaCoreFactory.getCore(LJ).queryPackage(it.next(), new PTYPackageCallback() { // from class: com.bytedance.android.live.ai.impl.algomanage.engine.AiEngineImpl$queryBusinessInfo$1
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // com.bytedance.pitaya.api.PTYPackageCallback
                        public void onResult(boolean z3, PTYError pTYError2, PTYPackageInfo pTYPackageInfo) {
                            if (z3 && pTYPackageInfo != null) {
                                ArrayList arrayList2 = new ArrayList();
                                List<PTYModelInfo> models = pTYPackageInfo.getModels();
                                if (models != null && !models.isEmpty()) {
                                    List<PTYModelInfo> models2 = pTYPackageInfo.getModels();
                                    Intrinsics.checkNotNull(models2);
                                    for (PTYModelInfo pTYModelInfo : models2) {
                                        arrayList2.add(new Object(pTYModelInfo.getName(), pTYModelInfo.getVersion()) { // from class: X.0Jfk
                                            public final String LIZ;
                                            public final String LIZIZ;

                                            public final Object[] LIZ() {
                                                return new Object[]{this.LIZ, this.LIZIZ};
                                            }

                                            public final boolean equals(Object obj) {
                                                if (this == obj) {
                                                    return true;
                                                }
                                                if (obj instanceof C502050Jfk) {
                                                    return CheckNpe.checkEqual(((C502050Jfk) obj).LIZ(), LIZ());
                                                }
                                                return false;
                                            }

                                            public final int hashCode() {
                                                return Objects.hash(LIZ());
                                            }

                                            public final String toString() {
                                                return CheckNpe.toStringFormat("ModelInfo:%s,%s", LIZ());
                                            }

                                            {
                                                Intrinsics.checkNotNullParameter(modelName, "modelName");
                                                Intrinsics.checkNotNullParameter(modelVersion, "modelVersion");
                                                this.LIZ = modelName;
                                                this.LIZIZ = modelVersion;
                                            }
                                        });
                                    }
                                }
                                arrayList.add(new Object(pTYPackageInfo.getName(), pTYPackageInfo.getVersion(), arrayList2) { // from class: X.0UPu
                                    public final String LIZ;
                                    public final String LIZIZ;
                                    public final List<C502050Jfk> LIZJ;

                                    public final Object[] LIZ() {
                                        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
                                    }

                                    public final boolean equals(Object obj) {
                                        if (this == obj) {
                                            return true;
                                        }
                                        if (obj instanceof C776110UPu) {
                                            return CheckNpe.checkEqual(((C776110UPu) obj).LIZ(), LIZ());
                                        }
                                        return false;
                                    }

                                    public final int hashCode() {
                                        return Objects.hash(LIZ());
                                    }

                                    public final String toString() {
                                        return CheckNpe.toStringFormat("InfoItem:%s,%s,%s", LIZ());
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(businessName, "businessName");
                                        Intrinsics.checkNotNullParameter(businessVersion, "businessVersion");
                                        Intrinsics.checkNotNullParameter(arrayList2, "models");
                                        this.LIZ = businessName;
                                        this.LIZIZ = businessVersion;
                                        this.LIZJ = arrayList2;
                                    }
                                });
                            }
                        }
                    });
                }
            }
            if (!arrayList.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Task Succeeded!\n");
                sb2.append(strRelease);
                sb2.append(arrayList);
                ToastUtil.centerToast(StringBuilderCache.release(sb2), 1);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Task failed!\n");
            sb3.append(strRelease);
            sb3.append("PitayaCoreFactory of aid ");
            sb3.append(LJ);
            sb3.append("'s ready status is ");
            sb3.append(isReady());
            ToastUtil.centerToast(StringBuilderCache.release(sb3), 1);
        }
    }
}
