package X;

import X.C1137120faV;
import X.C1137170faa;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.ug.sdk.luckybird.incentive.component.base.ILuckyBirdComponent;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.SourceType;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.TaskDataModel;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.scheduler.TaskDispatcher;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import com.ss.android.ugc.luckybird.pendant.service.NewPendantFeedComponent;
import com.ss.android.ugc.pendant_base.experiment.CoinFeatureExperiment;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0faV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137120faV {
    public static volatile boolean LIZ;
    public static final List<String> LIZIZ;
    public static IKVStore LIZJ;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("feed_double_column");
        LIZIZ = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0fYK] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0fYH] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0IVK] */
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("1has initSDK need resume page ");
            sb.append(AppMonitor.INSTANCE.getCurrentActivity());
            C1137170faa.LIZ(4, "PendantInitManager", StringBuilderCache.release(sb));
            return;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start init sdk ");
        sb2.append(context);
        campaignLogger.i("PendantInitManager", StringBuilderCache.release(sb2));
        boolean z = C1137150faY.LIZ;
        final String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        final String versionName = AppContextManager.INSTANCE.getVersionName();
        ?? r8 = new Object(packageName, versionName) { // from class: X.0IVK
            public final String LIZ;
            public final String LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C0IVK) {
                    return CheckNpe.checkEqual(((C0IVK) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("LuckyBirdHostBaseInfo:%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(packageName, "appID");
                Intrinsics.checkNotNullParameter(versionName, "appVer");
                this.LIZ = packageName;
                this.LIZIZ = versionName;
            }
        };
        C1137230fag c1137230fag = new C1137230fag();
        new Object() { // from class: X.0fal
        };
        C1137220faf c1137220faf = c1137230fag.LIZ;
        c1137220faf.getClass();
        c1137220faf.LIZ = new InterfaceC1137180fab() { // from class: X.0fW6
            @Override // X.InterfaceC1137180fab
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC1137180fab
            public final String LIZ() {
                return C1125980fIX.LJII;
            }

            @Override // X.InterfaceC1137180fab
            public final List<String> LIZJ() {
                return C1137120faV.LIZIZ;
            }

            @Override // X.InterfaceC1137180fab
            public final boolean LJ() {
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                IncentivePendantPresenter.LIZ.getClass();
                MainPendantView mainPendantView = IncentivePendantPresenter.LIZIZ;
                if (mainPendantView != null) {
                    return mainPendantView.v;
                }
                return false;
            }

            @Override // X.InterfaceC1137180fab
            public final void LIZLLL(JsonObject jsonObject) {
                String str;
                String str2;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                jsonObject.addProperty("hidden_status", Integer.valueOf(C1131490fRQ.LIZ));
                jsonObject.addProperty("is_user_active", Boolean.FALSE);
                jsonObject.addProperty("widget_style", "default");
                if (ToolUtils.isInstalledApp(AppContextManager.INSTANCE.getApplicationContext(), "com.eg.android.AlipayGphone")) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jsonObject.addProperty("has_alipay", str);
                LuckyPageSceneServiceImpl.LIZ.getClass();
                C790710UtG c790710UtG = LuckyPageSceneServiceImpl.LIZJ;
                Object valueForKey = null;
                if (c790710UtG != null) {
                    str2 = c790710UtG.LIZ;
                } else {
                    str2 = null;
                }
                jsonObject.addProperty("pendant_show_scene", str2);
                if (CoinFeatureExperiment.LIZ()) {
                    IKVStore iKVStore = C1137120faV.LIZJ;
                    if (iKVStore != null) {
                        valueForKey = iKVStore.getValueForKey("pitaya_douyin_lite_coins_features_key");
                    }
                    if (!(valueForKey instanceof JSONObject) || (jSONObject = (JSONObject) valueForKey) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                    jsonObject.addProperty("online_feature", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
            }

            @Override // X.InterfaceC1137180fab
            public final void LJFF(String str, String str2) {
                ALog.i(str, str2);
            }
        };
        C1137160faZ c1137160faZ = new C1137160faZ(context, r8, c1137220faf, new C1137140faX(LuckyPageSceneServiceImpl.LIZ, C800530VLs.LIZJ, C1134650fWW.LIZ));
        if (!C1137150faY.LIZ) {
            C1137220faf luckyBirdCommonAbilities = c1137160faZ.LIZJ;
            Intrinsics.checkNotNullParameter(luckyBirdCommonAbilities, "luckyBirdCommonAbilities");
            C1137260faj.LIZ = luckyBirdCommonAbilities;
            C1137190fac c1137190fac = new C1137190fac(c1137160faZ.LIZ);
            C1137200fad c1137200fad = new C1137200fad();
            c1137200fad.LIZLLL(c1137160faZ.LIZLLL.LIZ);
            c1137200fad.LIZLLL(c1137160faZ.LIZLLL.LIZIZ);
            c1137200fad.LIZLLL(c1137160faZ.LIZLLL.LIZJ);
            C1137210fae.LIZIZ = c1137200fad;
            C1137210fae.LIZJ = c1137190fac;
            c1137190fac.LIZ.put((EnumMap<ILuckyBirdComponent.ComponentName, ILuckyBirdComponent>) ILuckyBirdComponent.ComponentName.PENDANT, (ILuckyBirdComponent.ComponentName) new C1137300fan());
            C1137150faY.LIZ = true;
            CopyOnWriteArrayList<InterfaceC1137270fak> copyOnWriteArrayList = C1137150faY.LIZIZ;
            if (copyOnWriteArrayList.size() > 0) {
                Iterator<InterfaceC1137270fak> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().onInitSuccess();
                }
            }
        }
        LuckyPageSceneServiceImpl.LIZ.getClass();
        LuckyPageSceneServiceImpl.LJIIIIZZ();
        InterfaceC1134780fWj interfaceC1134780fWjLIZ = C1137150faY.LIZ();
        if (interfaceC1134780fWjLIZ != 0) {
            interfaceC1134780fWjLIZ.LIZJ(IncentivePendantPresenter.LIZ);
            interfaceC1134780fWjLIZ.LJFF(new InterfaceC1137590fbG() { // from class: X.0fYH
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1137590fbG
                public final boolean LIZ(String str, boolean z2) {
                    String aid;
                    Pair pair;
                    NewPendantFeedComponent.l.getClass();
                    Aweme aweme = NewPendantFeedComponent.f14053m;
                    if (!z2) {
                        pair = new Pair(Boolean.FALSE, str);
                    } else {
                        IncentivePendantPresenter.LIZ.getClass();
                        if (!IncentivePendantPresenter.LJIIJJI()) {
                            C1137170faa.LIZ(4, "PendantInitManager", "pendant is hidden can not count down");
                            pair = new Pair(Boolean.FALSE, "pendant_gone");
                        } else {
                            C1134650fWW c1134650fWW = C1134650fWW.LIZ;
                            String aid2 = null;
                            if (aweme != null) {
                                aid = aweme.getAid();
                            } else {
                                aid = null;
                            }
                            c1134650fWW.getClass();
                            if (CollectionsKt___CollectionsKt.contains(C1134650fWW.LJFF, aid)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("aweme has play completed: ");
                                if (aweme != null) {
                                    aid2 = aweme.getAid();
                                }
                                sb3.append(aid2);
                                C1137170faa.LIZ(4, "PendantInitManager", StringBuilderCache.release(sb3));
                                pair = new Pair(Boolean.FALSE, "video_completed");
                            } else if (!IncentivePendantPresenter.LJFF) {
                                C1137170faa.LIZ(4, "PendantInitManager", "pendant isPendantActive: false");
                                pair = new Pair(Boolean.FALSE, "pendant_inactive");
                            } else if (IncentivePendantPresenter.LJI) {
                                C1137170faa.LIZ(4, "PendantInitManager", "pendant is stop count down");
                                pair = new Pair(Boolean.FALSE, "pendant_exit");
                            } else {
                                CallScope callScope = new CallScope();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                if (!callScope.getHasMatched()) {
                                    callScope.getCallResult();
                                    if (aweme == null) {
                                        C1137170faa.LIZ(3, "PendantInitManager", "aweme is null");
                                        pair = new Pair(Boolean.FALSE, "feed_aweme_is_null");
                                    } else {
                                        InterfaceC1107040enz.c2.getClass();
                                        String strLIZ = C1107020enx.LIZ(aweme);
                                        if (!C1135790fYM.LIZIZ.getAvoidCountVideoList().contains(strLIZ)) {
                                            pair = new Pair(Boolean.FALSE, strLIZ);
                                        } else {
                                            pair = new Pair(Boolean.TRUE, str);
                                        }
                                    }
                                } else {
                                    pair = (Pair) callScope.getCallResult().value;
                                }
                            }
                        }
                    }
                    if (((Boolean) pair.getFirst()).booleanValue()) {
                        IncentivePendantPresenter.LIZ.getClass();
                        MainPendantView mainPendantView = IncentivePendantPresenter.LIZIZ;
                        String str2 = (String) pair.getSecond();
                        if (mainPendantView != null && !C1135730fYG.LJII) {
                            C1135730fYG.LJII = true;
                            EventMapBuilder eventMapBuilderLIZ = C1135730fYG.LIZ(mainPendantView);
                            eventMapBuilderLIZ.appendParam("is_cold_start", Boolean.valueOf(C1135730fYG.LJ));
                            if (C1135730fYG.LJ) {
                                C1135730fYG.LJ = false;
                            }
                            eventMapBuilderLIZ.appendParam(MiPushCommandMessage.KEY_REASON, str2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("common_pendant_start_timer", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "reportPendantStartTimerEvent", "(Lcom/ss/android/ugc/luckybird/pendant/core/view/IPendantView;Ljava/lang/String;)V", "0");
                        }
                    } else {
                        IncentivePendantPresenter.LIZ.getClass();
                        C1135730fYG.LIZIZ(IncentivePendantPresenter.LIZIZ, (String) pair.getSecond());
                    }
                    return ((Boolean) pair.getFirst()).booleanValue();
                }
            }, new InterfaceC1137590fbG() { // from class: X.0fYK
                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.InterfaceC1137590fbG
                public final boolean LIZ(String str, boolean z2) {
                    Pair pair;
                    NewPendantFeedComponent.l.getClass();
                    if (!z2) {
                        pair = new Pair(Boolean.FALSE, str);
                    } else {
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult();
                            pair = new Pair(Boolean.TRUE, str);
                        } else {
                            pair = (Pair) callScope.getCallResult().value;
                        }
                    }
                    if (!((Boolean) pair.getFirst()).booleanValue()) {
                        IncentivePendantPresenter.LIZ.getClass();
                        MainPendantView mainPendantView = IncentivePendantPresenter.LIZIZ;
                        String str2 = (String) pair.getSecond();
                        if (mainPendantView != null && C1135730fYG.LJIIIIZZ) {
                            C1135730fYG.LJIIIIZZ = false;
                            EventMapBuilder eventMapBuilderLIZ = C1135730fYG.LIZ(mainPendantView);
                            eventMapBuilderLIZ.appendParam("is_cold_start", Boolean.valueOf(C1135730fYG.LJI));
                            if (C1135730fYG.LJI) {
                                C1135730fYG.LJI = false;
                            }
                            eventMapBuilderLIZ.appendParam(MiPushCommandMessage.KEY_REASON, str2);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("common_pendant_hide", eventMapBuilderLIZ.builder(), "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "com.ss.android.ugc.luckybird.pendant.utils.PendantEventReporter", "reportPendantHideEvent", "(Lcom/ss/android/ugc/luckybird/pendant/core/view/IPendantView;Ljava/lang/String;)V", "0");
                        }
                    }
                    return ((Boolean) pair.getFirst()).booleanValue();
                }
            });
        }
        TaskDispatcher.LIZJ();
        LIZ = true;
        C1137170faa.LIZ(4, "PendantInitManager", "12has init sdk ");
        ConcurrentHashMap<SourceType, InterfaceC1137420faz> concurrentHashMap = TaskDataModel.LIZ;
        C1134360fW3 c1134360fW3 = C1134360fW3.LIZ;
        TaskDataModel.LIZIZ();
        if (CoinFeatureExperiment.LIZ()) {
            HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener() { // from class: com.ss.android.ugc.luckybird.pendant.PendantInitManager$initPendantBusinessLogic$1
                @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
                public void onHostSetup(boolean z2) {
                    IKVStore iKVStoreCreateInMemoryKVStore;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onHostSetup: success: ");
                    sb3.append(z2);
                    C1137170faa.LIZ(4, "PendantInitManager", StringBuilderCache.release(sb3));
                    if (z2) {
                        IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                        if (featureCore != null) {
                            iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore("douyin_lite_coins_features");
                        } else {
                            iKVStoreCreateInMemoryKVStore = null;
                        }
                        C1137120faV.LIZJ = iKVStoreCreateInMemoryKVStore;
                    }
                }
            });
        }
    }
}
