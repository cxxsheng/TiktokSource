package com.bytedance.android.live.browser;

import X.C0WD9;
import X.C1153804Wn;
import X.C1430020nCv;
import X.C1430310nDO;
import X.C1482670oZq;
import X.C1482680oZr;
import X.C1482700oZt;
import X.C1482710oZu;
import X.C1482780oa1;
import X.C1482790oa2;
import X.C1482800oa3;
import X.C1483030oaQ;
import X.C1484000obz;
import X.C1486290ofg;
import X.C18567078w;
import X.C1E4H;
import X.C1E4Z;
import X.C442650HHg;
import X.C633260Olt;
import X.C935510aLK;
import X.InterfaceC1423030n1e;
import X.InterfaceC1423270n22;
import X.InterfaceC1423890n32;
import X.InterfaceC1426560n7L;
import X.InterfaceC1426770n7g;
import X.InterfaceC1426800n7j;
import X.InterfaceC1428880nB5;
import X.InterfaceC1429010nBI;
import X.InterfaceC1429730nCS;
import X.InterfaceC1429950nCo;
import X.InterfaceC1439980nSz;
import X.InterfaceC1456950nuM;
import X.InterfaceC1481650oYC;
import X.InterfaceC1481660oYD;
import X.InterfaceC1482980oaL;
import X.InterfaceC1483080oaV;
import X.InterfaceC1483100oaX;
import X.InterfaceC1483110oaY;
import X.InterfaceC1483130oaa;
import X.InterfaceC1483140oab;
import X.InterfaceC1483150oac;
import X.InterfaceC1483180oaf;
import X.InterfaceC1483190oag;
import X.InterfaceC1483340oav;
import X.InterfaceC1483400ob1;
import X.InterfaceC1483520obD;
import X.InterfaceC1483570obI;
import X.InterfaceC1483760obb;
import X.InterfaceC1484020oc1;
import X.InterfaceC1486210ofY;
import X.InterfaceC1527570pkG;
import X.InterfaceC1537190pzm;
import X.InterfaceC1538210q1Q;
import X.InterfaceC1538370q1g;
import X.InterfaceC1547170qFs;
import X.InterfaceC1923607Yp;
import X.InterfaceC20342514c0;
import X.InterfaceC2083307zA;
import X.InterfaceC712802jb;
import X.InterfaceC839010Woy;
import X.InterfaceC839050Wp2;
import X.InterfaceC937980aPJ;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog;
import com.bytedance.android.annie.container.fragment.AnnieFragment;
import com.bytedance.android.annie.container.fragment.AnnieFragmentManager;
import com.bytedance.android.annie.monitor.lynx.AnnieLynxMonitorCallback;
import com.bytedance.android.annie.monitor.web.AnnieWebMonitorCallback;
import com.bytedance.android.annie.ng.AnnieGlobalConfig;
import com.bytedance.android.annie.protobuf.ExternalProtobufMessageDefinitions;
import com.bytedance.android.annie.protobuf.ExternalProtobufShrinkConfigs;
import com.bytedance.android.annie.resource.AnnieForestResourceLoader;
import com.bytedance.android.annie.resource.ForestLoader;
import com.bytedance.android.annie.resource.ResourceLoaderHelper;
import com.bytedance.android.annie.service.appruntime.DegradeStatus;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.service.debug.DebugTatPosition;
import com.bytedance.android.annie.service.dialog.IAnnieDialogService;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.annie.service.live.IAnnieXLiveExtService;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.annie.xbridge.mix.IExternalMethodInjector;
import com.bytedance.android.annie.xbridge.mix.IMixMethodProvider;
import com.bytedance.android.annie.xbridge.mix.XBridgeMixRevealManager;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.AnnieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1;
import com.bytedance.android.live.browser.AnnieParamUtil;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService;
import com.bytedance.android.live.browser.jsbridge.asr.AnnieBridgeAsrService;
import com.bytedance.android.live.browser.service.AnnieAbilityProviderImpl;
import com.bytedance.android.live.browser.service.AnnieExternalServiceImpl;
import com.bytedance.android.live.browser.service.AnnieLiveResourceServiceImpl;
import com.bytedance.android.live.browser.service.AnniePerformanceServiceImpl;
import com.bytedance.android.live.browser.utils.DegradeUtils;
import com.bytedance.android.live.browser.webview.fragment.LiveAnnieXDialogImpl;
import com.bytedance.android.live.core.ILiveCoreService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.v2.SettingCacheV2;
import com.bytedance.android.live.core.utils.ChannelUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.initialize.LiveWTO;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.api.share.ILiveMiddlewareShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livehostapi.business.depend.share.LiveWebShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.replay_api.utils.VSScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.DesireInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomInteractData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyManager;
import com.bytedance.android.livesdkapi.performance.IPerformanceStrategyMonitor;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.android.monitorV2.entity.JSBError;
import com.bytedance.android.monitorV2.entity.JsbErrorData;
import com.bytedance.android.monitorV2.entity.JsbInfoData;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.ies.web.jsbridge2.TimeLineEventSummary;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.google.gson.JsonObject;
import com.lynx.react.bridge.PiperData;
import com.lynx.tasm.LynxGroup;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.lynx.tasm.provider.AbsTemplateProvider;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.functions.Functions;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS38S0010000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AnnieNGInitHelper {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;

    public static void LJ() {
        AnnieEnv.LIZLLL(InterfaceC1429010nBI.class, new AnnieExternalServiceImpl(), true, 4);
        AnnieEnv.LIZLLL(InterfaceC1537190pzm.class, new AnnieLiveResourceServiceImpl(), true, 4);
    }

    public static void LIZ(C1482710oZu c1482710oZu, final InterfaceC1481650oYC interfaceC1481650oYC) {
        if (C633260Olt.LIZ.getValue().booleanValue()) {
            Boolean value = C1153804Wn.LIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            value.booleanValue();
        }
        c1482710oZu.LIZ = new InterfaceC1483570obI() { // from class: X.0oaE
            @Override // X.InterfaceC1483570obI
            public final List<Behavior> provide() {
                return interfaceC1481650oYC.getBehaviorList();
            }
        };
        c1482710oZu.LIZIZ = new InterfaceC1483180oaf() { // from class: X.0oaB
            @Override // X.InterfaceC1483180oaf
            public final void init() {
                InterfaceC1481650oYC interfaceC1481650oYC2 = interfaceC1481650oYC;
                Application applicationLIZ = C442650HHg.LIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
                interfaceC1481650oYC2.tryInitEnvIfNeeded(applicationLIZ);
            }
        };
        c1482710oZu.LIZJ = new InterfaceC1483080oaV() { // from class: X.0oaG
            @Override // X.InterfaceC1483080oaV
            public final LynxGroup LIZ(String str, boolean z, boolean z2, int i) {
                return interfaceC1481650oYC.LJIJJLI(str, z, z2, i);
            }
        };
        c1482710oZu.LJFF = new InterfaceC1483110oaY() { // from class: X.0oaH
            @Override // X.InterfaceC1483110oaY
            public final AbsTemplateProvider provide() {
                return interfaceC1481650oYC.LJIIJ();
            }
        };
        c1482710oZu.LJI = new InterfaceC1483100oaX() { // from class: X.0oaI
            @Override // X.InterfaceC1483100oaX
            public final DynamicComponentFetcher provide() {
                return interfaceC1481650oYC.LJIILL();
            }
        };
        c1482710oZu.LIZLLL = new InterfaceC1483190oag() { // from class: X.0oae
            @Override // X.InterfaceC1483190oag
            public final Object LIZ(Object data) {
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(data, "data");
                try {
                    objCreateFailure = new PiperData(data, false);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.js.lyn118", "pro12", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    return null;
                }
                return objCreateFailure;
            }
        };
        c1482710oZu.LJ = new InterfaceC1538210q1Q() { // from class: X.0oYJ
            @Override // X.InterfaceC1538210q1Q
            public final void LIZ(LynxViewBuilder builder) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                interfaceC1481650oYC.LIZ(builder);
            }

            @Override // X.InterfaceC1538210q1Q
            public final void LIZIZ(LynxViewBuilder builder, String str) {
                Intrinsics.checkNotNullParameter(builder, "builder");
                interfaceC1481650oYC.LIZIZ(builder, str);
            }
        };
        c1482710oZu.LJII = new InterfaceC2083307zA() { // from class: X.07z9
            @Override // X.InterfaceC2083307zA
            public final Map<String, DynamicComponentFetcher> provide() {
                Map<String, Object> bizComponentFetchers;
                IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
                LinkedHashMap linkedHashMap = null;
                if (iMiddlewareHostAction != null && (bizComponentFetchers = iMiddlewareHostAction.getBizComponentFetchers()) != null && (!bizComponentFetchers.isEmpty())) {
                    linkedHashMap = new LinkedHashMap();
                    for (Map.Entry<String, Object> entry : bizComponentFetchers.entrySet()) {
                        Object value2 = entry.getValue();
                        if (value2 != null && (value2 instanceof DynamicComponentFetcher)) {
                            linkedHashMap.put(entry.getKey(), value2);
                        }
                    }
                }
                return linkedHashMap;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0nuL] */
    public static void LIZIZ(final InterfaceC1481650oYC interfaceC1481650oYC, Boolean bool) {
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        final AnnieGlobalConfig.Builder builder = new AnnieGlobalConfig.Builder(applicationLIZ);
        AFLambdaS388S0000000_30 block = AFLambdaS388S0000000_30.get$arr$(159);
        Intrinsics.checkNotNullParameter(block, "block");
        if (!C1482800oa3.LJI) {
            block.invoke(C1482780oa1.LIZLLL);
        }
        AFLambdaS388S0000000_30 block2 = AFLambdaS388S0000000_30.get$arr$(BalanceExecutionNormalLow.ID);
        Intrinsics.checkNotNullParameter(block2, "block");
        if (!C1482800oa3.LJI) {
            block2.invoke(C1482780oa1.LIZ);
        }
        AFLambdaS388S0000000_30 block3 = AFLambdaS388S0000000_30.get$arr$(161);
        Intrinsics.checkNotNullParameter(block3, "block");
        if (!C1482800oa3.LJI) {
            block3.invoke(C1482780oa1.LIZJ);
        }
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(bool, 742);
        if (!C1482800oa3.LJI) {
            aLambdaS914S0100000_30.invoke(C1482780oa1.LIZIZ);
        }
        C1482800oa3.LIZLLL("annie_lynx", new C1486290ofg(new ALambdaS914S0100000_30(interfaceC1481650oYC, 743)));
        C633260Olt c633260Olt = C633260Olt.LIZ;
        if (c633260Olt.getValue().booleanValue()) {
            final InterfaceC1456950nuM interfaceC1456950nuM = new InterfaceC1456950nuM() { // from class: X.0nuL
                @Override // X.InterfaceC1456950nuM
                public final AnnieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1 LIZ() {
                    return new AnnieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1(interfaceC1481650oYC);
                }

                @Override // X.InterfaceC1456950nuM
                public final Map<String, String> LIZIZ() {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("webcast_sdk_version", String.valueOf(C468020IGv.LIZ)));
                }
            };
            final String str = "host";
            C1482800oa3.LIZLLL("annie_monitor_lynx", new InterfaceC1483140oab() { // from class: X.0oa5
                @Override // X.InterfaceC1483140oab
                public final void LIZ() {
                    InterfaceC1456950nuM interfaceC1456950nuM2 = interfaceC1456950nuM;
                    if (interfaceC1456950nuM2 != null) {
                        C1482970oaK.LIZ.put("host", interfaceC1456950nuM2);
                    }
                    final String str2 = str;
                    Annie.LJIIL(InterfaceC1483380oaz.class, new InterfaceC1483380oaz() { // from class: X.0pYH
                        @Override // X.InterfaceC1483380oaz
                        public final List<InterfaceC1538090q1E> LIZJ() {
                            String str3 = str2;
                            if (str3 == null) {
                                str3 = "host";
                            }
                            return CollectionsKt__CollectionsJVMKt.listOf(new AnnieLynxMonitorCallback(str3));
                        }

                        @Override // X.InterfaceC1483380oaz
                        public final List<IMethodInvocationListener> LIZIZ(View view) {
                            LynxView lynxView;
                            List<IMethodInvocationListener> listListOf;
                            Intrinsics.checkNotNullParameter(view, "view");
                            if (!(view instanceof LynxView) || (lynxView = (LynxView) view) == null || (listListOf = CollectionsKt__CollectionsJVMKt.listOf(new IMethodInvocationListener(lynxView) { // from class: X.0pXY
                                public final SoftReference<LynxView> LIZ;

                                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                                public final void onInvoked(String str3, String str4) {
                                }

                                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                                public final /* synthetic */ void onRejected(Js2JavaCall js2JavaCall, int i, Object obj) {
                                    IMethodInvocationListener.CC.$default$onRejected(this, js2JavaCall, i, obj);
                                }

                                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                                public final void onRejected(String str3, String str4, int i) {
                                }

                                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                                public final /* synthetic */ void onRejected(String str3, String str4, int i, String str5) {
                                    onRejected(str3, str4, i);
                                }

                                {
                                    Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                                    this.LIZ = new SoftReference<>(lynxView);
                                }

                                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                                public final void onInvoked(String str3, String str4, TimeLineEventSummary timeLineEventSummary) {
                                    LynxView lynxView2 = this.LIZ.get();
                                    if (lynxView2 != null && !TextUtils.isEmpty(str4)) {
                                        LynxViewMonitor.Companion.getINSTANCE().reportJsbInfo(lynxView2, LIZ(str4, 1, timeLineEventSummary));
                                    }
                                }

                                public static JsbInfoData LIZ(String str3, int i, TimeLineEventSummary timeLineEventSummary) {
                                    List<TimeLineEvent> list;
                                    long elapsedTimestamp;
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    JsbInfoData jsbInfoData = new JsbInfoData();
                                    jsbInfoData.setBridgeName(str3);
                                    jsbInfoData.setStatusCode(i);
                                    if (timeLineEventSummary != null) {
                                        list = timeLineEventSummary.jsbCallTimeLineEvents;
                                    } else {
                                        list = null;
                                    }
                                    if (list != null) {
                                        for (TimeLineEvent timeLineEvent : timeLineEventSummary.jsbCallTimeLineEvents) {
                                            if (timeLineEvent != null && Intrinsics.areEqual(TimeLineEvent.Constants.LABEL_CREATE_JAVA_CALL, timeLineEvent.getLabel())) {
                                                elapsedTimestamp = timeLineEvent.getElapsedTimestamp();
                                                break;
                                            }
                                        }
                                        elapsedTimestamp = 0;
                                    } else {
                                        elapsedTimestamp = 0;
                                    }
                                    jsbInfoData.setInvokeTime(elapsedTimestamp);
                                    if (jsbInfoData.getInvokeTime() != 0) {
                                        jsbInfoData.setCallbackTime(jElapsedRealtime);
                                        jsbInfoData.setCostTime(jsbInfoData.getCallbackTime() - jsbInfoData.getInvokeTime());
                                    }
                                    return jsbInfoData;
                                }

                                @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                                public final void onRejected(String str3, String str4, int i, String str5, TimeLineEventSummary timeLineEventSummary) {
                                    int i2;
                                    LynxView lynxView2 = this.LIZ.get();
                                    if (lynxView2 != null && !TextUtils.isEmpty(str4)) {
                                        int i3 = 0;
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i != 3) {
                                                    i2 = 0;
                                                } else {
                                                    i2 = -3;
                                                }
                                            } else {
                                                i2 = -2;
                                            }
                                        } else {
                                            i2 = -1;
                                        }
                                        JsbInfoData jsbInfoDataLIZ = LIZ(str4, i2, timeLineEventSummary);
                                        LynxViewMonitor.Companion companion = LynxViewMonitor.Companion;
                                        companion.getINSTANCE().reportJsbInfo(lynxView2, jsbInfoDataLIZ);
                                        JsbErrorData jsbErrorData = new JsbErrorData();
                                        jsbErrorData.setBridgeName(str4);
                                        if (i != 1) {
                                            if (i != 2) {
                                                if (i == 3) {
                                                    i3 = -3;
                                                }
                                            } else {
                                                i3 = -2;
                                            }
                                        } else {
                                            i3 = -1;
                                        }
                                        jsbErrorData.setErrorCode(i3);
                                        jsbErrorData.setErrorMessage(str5);
                                        companion.getINSTANCE().reportJsbError(lynxView2, jsbErrorData);
                                    }
                                }
                            })) == null) {
                                return CollectionsKt__CollectionsKt.emptyList();
                            }
                            return listListOf;
                        }

                        @Override // X.InterfaceC1483380oaz
                        public final void LJIIJ(View view, String str3, String str4, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
                            if (view instanceof LynxView) {
                                LynxViewMonitor.Companion.getINSTANCE().getClass();
                                LynxViewMonitor.LJ((LynxView) view, str3, str4, jSONObject, jSONObject2, null, jSONObject3, i);
                            }
                        }
                    }, "host");
                }
            });
        }
        C1482800oa3.LIZLLL("annie_pia", new InterfaceC1483140oab() { // from class: X.0oa4
            @Override // X.InterfaceC1483140oab
            public final void LIZ() {
                C1GBA c1gba = C1538120q1H.LIZ;
                Application application = builder.LIZ;
                Intrinsics.checkNotNullParameter(application, "application");
                Context applicationContext = application.getApplicationContext();
                if (applicationContext != null && C1GBB.LIZ == null) {
                    C1GBB.LIZ = applicationContext;
                }
                InterfaceC1483060oaT interfaceC1483060oaT = (InterfaceC1483060oaT) C525001uP.LIZ(InterfaceC1483060oaT.class);
                if (interfaceC1483060oaT != null) {
                    interfaceC1483060oaT.LIZ(C1538120q1H.LIZ);
                }
            }
        });
        C1482800oa3.LIZLLL("annie_forest", new InterfaceC1483140oab() { // from class: X.0ofp
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v5, types: [X.0ofr] */
            @Override // X.InterfaceC1483140oab
            public final void LIZ() {
                if (C1486390ofq.LIZ.compareAndSet(false, true)) {
                    GeckoXAdapter.Companion.addDefaultCDNMultiVersionDomains(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"lf-webcast-gr-sourcecdn.bytegecko.com", "lf-dy-gr-sourcecdn.bytegecko.com", "lf-tt-gr-sourcecdn.bytegecko.com", "lf-hs-gr-sourcecdn.bytegecko.com", "lf-xg-gr-sourcecdn.bytegecko.com", "lf-normal-gr-sourcecdn.bytegecko.com", "lf-ecom-gr-sourcecdn.bytegecko.com"}));
                    ((InterfaceC1482620oZl) Annie.LJIIIZ(InterfaceC1482620oZl.class, "host")).LLII(new InterfaceC1486220ofZ() { // from class: X.0ofr
                        @Override // X.InterfaceC1486220ofZ
                        public final Map LIZ(IHybridComponent.HybridType hybridType, String url, String str2) {
                            Intrinsics.checkNotNullParameter(url, "url");
                            if (hybridType == IHybridComponent.HybridType.H5 && !AnnieConfigSettingKeys.DISABLE_MULTI_VERSION_QUERY.LIZ().booleanValue() && !ResourceLoaderHelper.LJIIIZ(url, hybridType, str2)) {
                                GeckoXAdapter.Companion companion = GeckoXAdapter.Companion;
                                if (companion.isCDNMultiVersionResource(url)) {
                                    return companion.getCDNMultiVersionCommonParams();
                                }
                            }
                            return new LinkedHashMap();
                        }
                    });
                    Annie.LJIIL(InterfaceC1537800q0l.class, new AnnieForestResourceLoader(), "host");
                    Boolean boolLIZ = AnnieConfigSettingKeys.PRE_INIT_FOREST_CLIENT.LIZ();
                    Intrinsics.checkNotNullExpressionValue(boolLIZ, "PRE_INIT_FOREST_CLIENT.value");
                    if (boolLIZ.booleanValue()) {
                        AsyncTaskHook.delegateExecutor(AsyncTask.THREAD_POOL_EXECUTOR).execute(new Runnable() { // from class: X.0pvC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ForestLoader.LIZ();
                            }
                        });
                    }
                }
            }
        });
        C1482800oa3.LIZLLL("annie_protobuf", new InterfaceC1483140oab() { // from class: X.0nQT
            @Override // X.InterfaceC1483140oab
            public final void LIZ() {
                if (!C1438440nQV.LIZ) {
                    C1438440nQV.LIZ = true;
                    Observable observableSubscribeOn = Observable.fromCallable(new Callable() { // from class: X.0nQS
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            ExternalProtobufMessageDefinitions.LIZIZ.LIZ();
                            ExternalProtobufShrinkConfigs.LIZIZ.LIZ();
                            return Unit.INSTANCE;
                        }
                    }).subscribeOn(Schedulers.io());
                    C925940a5t c925940a5t = Functions.LIZLLL;
                    observableSubscribeOn.subscribe(c925940a5t, c925940a5t);
                    Annie.LJIIL(InterfaceC672020QHl.class, new InterfaceC672020QHl() { // from class: X.0nQR
                        @Override // X.InterfaceC672020QHl
                        public final IExternalProtobufDecoder LJJJJLI(JsonObject def) {
                            Intrinsics.checkNotNullParameter(def, "def");
                            return new C1438320nQJ(new ExternalProtobufMessageDefinitions("", def), new ExternalProtobufShrinkConfigs("", new JsonObject()));
                        }

                        @Override // X.InterfaceC672020QHl
                        public final IExternalProtobufDecoder LJJJ(String str2) {
                            Object obj;
                            Object obj2;
                            ExternalProtobufShrinkConfigs externalProtobufShrinkConfigs;
                            Object obj3;
                            ExternalProtobufMessageDefinitions.Companion companion = ExternalProtobufMessageDefinitions.LIZIZ;
                            if (str2 != null) {
                                obj = companion.LIZLLL.get(str2);
                            } else {
                                companion.getClass();
                                obj = null;
                            }
                            Boolean boolLIZ = AnnieConfigSettingKeys.ENABLE_LATCH_PB_COMPLETE.LIZ();
                            Intrinsics.checkNotNullExpressionValue(boolLIZ, "ENABLE_LATCH_PB_COMPLETE.value");
                            if (boolLIZ.booleanValue()) {
                                ExternalProtobufShrinkConfigs.Companion companion2 = ExternalProtobufShrinkConfigs.LIZIZ;
                                if (str2 != null) {
                                    obj3 = companion2.LIZLLL.get(str2);
                                } else {
                                    companion2.getClass();
                                    obj3 = null;
                                }
                                externalProtobufShrinkConfigs = (ExternalProtobufShrinkConfigs) obj3;
                                if (externalProtobufShrinkConfigs == null) {
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    externalProtobufShrinkConfigs = new ExternalProtobufShrinkConfigs(str2, new JsonObject());
                                }
                            } else {
                                ExternalProtobufShrinkConfigs.Companion companion3 = ExternalProtobufShrinkConfigs.LIZIZ;
                                if (str2 != null) {
                                    obj2 = companion3.LIZLLL.get(str2);
                                } else {
                                    companion3.getClass();
                                    obj2 = null;
                                }
                                externalProtobufShrinkConfigs = (ExternalProtobufShrinkConfigs) obj2;
                            }
                            if (obj == null || externalProtobufShrinkConfigs == null) {
                                return null;
                            }
                            return new C1438320nQJ((ExternalProtobufMessageDefinitions) obj, externalProtobufShrinkConfigs);
                        }
                    }, "host");
                }
            }
        });
        builder.LIZ();
        final C1482790oa2 c1482790oa2 = new C1482790oa2("webcast");
        AFLambdaS388S0000000_30 block4 = AFLambdaS388S0000000_30.get$arr$(162);
        Intrinsics.checkNotNullParameter(block4, "block");
        block4.invoke(c1482790oa2.LIZIZ);
        AFLambdaS388S0000000_30 block5 = AFLambdaS388S0000000_30.get$arr$(163);
        Intrinsics.checkNotNullParameter(block5, "block");
        block5.invoke(c1482790oa2.LIZJ);
        final ALambdaS914S0100000_30 aLambdaS914S0100000_302 = new ALambdaS914S0100000_30(interfaceC1481650oYC, 741);
        C1482800oa3.LIZJ(c1482790oa2.LIZ, "annie_lynx", new InterfaceC1483130oaa() { // from class: X.0oa6
            @Override // X.InterfaceC1483130oaa
            public final void LIZ() {
                C1482710oZu c1482710oZu = new C1482710oZu();
                aLambdaS914S0100000_302.invoke(c1482710oZu);
                C1482840oa7.LIZ.put(c1482790oa2.LIZ, c1482710oZu);
            }
        });
        if (c633260Olt.getValue().booleanValue()) {
            final ?? r2 = new InterfaceC1456950nuM() { // from class: X.0nuL
                @Override // X.InterfaceC1456950nuM
                public final AnnieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1 LIZ() {
                    return new AnnieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1(interfaceC1481650oYC);
                }

                @Override // X.InterfaceC1456950nuM
                public final Map<String, String> LIZIZ() {
                    return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("webcast_sdk_version", String.valueOf(C468020IGv.LIZ)));
                }
            };
            C1482800oa3.LIZJ(c1482790oa2.LIZ, "annie_monitor_lynx", new InterfaceC1483130oaa() { // from class: X.0oa8
                @Override // X.InterfaceC1483130oaa
                public final void LIZ() {
                    InterfaceC1456950nuM interfaceC1456950nuM2 = r2;
                    if (interfaceC1456950nuM2 != null) {
                        C1482970oaK.LIZ.put(c1482790oa2.LIZ, interfaceC1456950nuM2);
                    }
                }
            });
        }
        c1482790oa2.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.02jc] */
    public static void LIZJ(InterfaceC1426560n7L jsBridgeService, InterfaceC1481650oYC lynxService, InterfaceC1481660oYD h5Service) {
        IExternalMethodInjector externalMethodInjector;
        IMiddlewareHostApp iMiddlewareHostApp;
        Boolean bool = Boolean.TRUE;
        Intrinsics.checkNotNullParameter(jsBridgeService, "jsBridgeService");
        Intrinsics.checkNotNullParameter(lynxService, "lynxService");
        Intrinsics.checkNotNullParameter(h5Service, "h5Service");
        ALogger.i("AnnieNGInitHelper", "initAnnieEnv start");
        LiveWTO.INSTANCE.ensureTaskReady(10);
        if (ServiceManager.getService(IMiddleWareHostContext.class) == null) {
            ALogger.e("AnnieNGInitHelper", "initAnnieEnv skip by IMiddleWareHostContext is null");
            return;
        }
        LIZIZ(lynxService, bool);
        if (!LIZIZ) {
            LIZIZ = true;
            ALogger.i("AnnieNGInitHelper", "initAnnieEnv, registerService");
            LJFF(h5Service, jsBridgeService, lynxService);
        } else {
            ALogger.i("AnnieNGInitHelper", "initAnnieEnv, skip registerService");
        }
        C1482680oZr.LIZ();
        Annie.LJIIL(InterfaceC1483400ob1.class, new InterfaceC1483400ob1() { // from class: X.0pYG
            @Override // X.InterfaceC1483400ob1
            public final List<InterfaceC1538090q1E> LIZJ() {
                return CollectionsKt__CollectionsJVMKt.listOf(new AnnieWebMonitorCallback());
            }

            @Override // X.InterfaceC1483400ob1
            public final List<IMethodInvocationListener> LIZIZ(View view) {
                WebView webView;
                Intrinsics.checkNotNullParameter(view, "view");
                if ((view instanceof WebView) && (webView = (WebView) view) != null) {
                    return CollectionsKt__CollectionsJVMKt.listOf(new IMethodInvocationListener(webView) { // from class: X.0pXZ
                        public final SoftReference<WebView> LIZ;

                        @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                        public final void onInvoked(String str, String str2) {
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                        public final /* synthetic */ void onRejected(Js2JavaCall js2JavaCall, int i, Object obj) {
                            IMethodInvocationListener.CC.$default$onRejected(this, js2JavaCall, i, obj);
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                        public final void onRejected(String str, String str2, int i) {
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                        public final /* synthetic */ void onRejected(String str, String str2, int i, String str3) {
                            onRejected(str, str2, i);
                        }

                        {
                            Intrinsics.checkNotNullParameter(webView, "webview");
                            this.LIZ = new SoftReference<>(webView);
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                        public final void onInvoked(String str, String str2, TimeLineEventSummary timeLineEventSummary) {
                            WebView webView2 = this.LIZ.get();
                            if (webView2 != null && !TextUtils.isEmpty(str2)) {
                                WebViewMonitorHelper.getInstance().handleJSBInfo(webView2, LIZ(str2, 1, timeLineEventSummary));
                            }
                        }

                        public static C1519810pXk LIZ(String str, int i, TimeLineEventSummary timeLineEventSummary) {
                            List<TimeLineEvent> list;
                            long elapsedTimestamp;
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            C1519810pXk c1519810pXk = new C1519810pXk();
                            c1519810pXk.LIZ = str;
                            c1519810pXk.LIZIZ = i;
                            if (timeLineEventSummary != null) {
                                list = timeLineEventSummary.jsbCallTimeLineEvents;
                            } else {
                                list = null;
                            }
                            if (list != null) {
                                for (TimeLineEvent timeLineEvent : timeLineEventSummary.jsbCallTimeLineEvents) {
                                    if (timeLineEvent != null && Intrinsics.areEqual(TimeLineEvent.Constants.LABEL_CREATE_JAVA_CALL, timeLineEvent.getLabel())) {
                                        elapsedTimestamp = timeLineEvent.getElapsedTimestamp();
                                        break;
                                    }
                                }
                                elapsedTimestamp = 0;
                            } else {
                                elapsedTimestamp = 0;
                            }
                            c1519810pXk.LJFF = elapsedTimestamp;
                            if (elapsedTimestamp != 0) {
                                c1519810pXk.LJI = jElapsedRealtime;
                                c1519810pXk.LJ = jElapsedRealtime - elapsedTimestamp;
                            }
                            return c1519810pXk;
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.IMethodInvocationListener
                        public final void onRejected(String str, String str2, int i, String str3, TimeLineEventSummary timeLineEventSummary) {
                            int i2;
                            WebView webView2 = this.LIZ.get();
                            if (webView2 != null && !TextUtils.isEmpty(str2)) {
                                int i3 = 0;
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            i2 = 0;
                                        } else {
                                            i2 = -3;
                                        }
                                    } else {
                                        i2 = -2;
                                    }
                                } else {
                                    i2 = -1;
                                }
                                WebViewMonitorHelper.getInstance().handleJSBInfo(webView2, LIZ(str2, i2, timeLineEventSummary));
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i == 3) {
                                            i3 = -3;
                                        }
                                    } else {
                                        i3 = -2;
                                    }
                                } else {
                                    i3 = -1;
                                }
                                JSBError jSBError = new JSBError();
                                jSBError.bridgeName = str2;
                                jSBError.errorCode = i3;
                                jSBError.errorMessage = str3;
                                WebViewMonitorHelper.getInstance().handleJSBError(webView2, jSBError);
                            }
                        }
                    });
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC1483400ob1
            public final void LJIIJ(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, int i) {
                WebView webView;
                IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
                if (view instanceof WebView) {
                    webView = (WebView) view;
                } else {
                    webView = null;
                }
                webViewMonitorHelper.customReport(webView, str2, str, jSONObject, jSONObject2, null, jSONObject3, i);
            }
        }, "host");
        if (Intrinsics.areEqual(bool, bool)) {
            LJ();
            if (!LIZ) {
                LIZ = true;
                ((InterfaceC712802jb) Annie.LJIIIZ(InterfaceC712802jb.class, "host")).LJIJJ(new Object() { // from class: X.02jc
                });
                ((ILatchService) Annie.LJIIIZ(ILatchService.class, "host")).initPrefetch();
            }
        }
        if (!LIZLLL && (iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class)) != null) {
            iMiddlewareHostApp.registerLiveLifeCycleListener(new C18567078w() { // from class: X.0oap
                @Override // X.C18567078w, X.InterfaceC1269100j1N
                public final void LJ(boolean z, boolean z2) throws JSONException {
                    if (!z2 && Annie.LIZIZ != z) {
                        Annie.LIZIZ = z;
                        JSBridgeService jSBridgeService = JSBridgeService.INSTANCE;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("active", !z);
                        jSBridgeService.sendEventToAllJsBridges("appStatusChange", jSONObject);
                    }
                }

                @Override // X.C18567078w, android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity p0, Bundle bundle) {
                    IContainer iContainer;
                    HybridFragment hybridFragment;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    Set setEntrySet = AnnieFragmentManager.LIZJ().entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "mFragmentMap.entries");
                    Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.lastOrNull(setEntrySet);
                    if (entry != null && (hybridFragment = (HybridFragment) ((Reference) entry.getValue()).get()) != null) {
                        hybridFragment.realVisibleChange(false);
                    }
                    AnnieX.INSTANCE.getClass();
                    Set setEntrySet2 = AnnieX.LJ().entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet2, "AnnieX.getAllContainer().entries");
                    Map.Entry entry2 = (Map.Entry) CollectionsKt___CollectionsKt.lastOrNull(setEntrySet2);
                    if (entry2 != null && (iContainer = (IContainer) ((Reference) entry2.getValue()).get()) != null) {
                        iContainer.onVisibleChange(false, Boolean.FALSE);
                    }
                }
            });
            LIZLLL = true;
        }
        jsBridgeService.registerDataShare();
        C1482700oZt.LIZIZ.LIZ.getClass();
        if (C1483030oaQ.LIZIZ == null) {
            Observable.fromCallable(new Callable() { // from class: X.0oau
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    C2399231IpK c2399231IpK = new C2399231IpK("", "", "", "", -1, "", GeckoXAdapter.INVALID_BUCKET_ID, GeckoXAdapter.INVALID_BUCKET_ID, "", "", 0, null, "0", "0", "0", "0", "0", new JsonObject(), new JsonObject(), new JsonObject(), new HashMap(), null, new HashMap(), "0", "android", "mobile", 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, "Android", "", "{}", "", "", "", "", 1.0f, "", "0", "", "", "", "", "", "", "", "", "", "", "0", "", "", "", "", 0, 0, "annie", "0", null, 0, null, null, 0L, null, "", "", 0, Annie.getAnnieVersionName(), "webcast", false, "", -1);
                    ((InterfaceC1483340oav) Annie.LJIIIZ(InterfaceC1483340oav.class, "host")).LJJLJ(c2399231IpK);
                    return c2399231IpK;
                }
            }).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.0oZy
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    C2399231IpK value = (C2399231IpK) obj;
                    AnnieEnv annieEnv = AnnieEnv.LIZ;
                    Intrinsics.checkNotNullExpressionValue(value, "value");
                    annieEnv.getClass();
                    AnnieEnv.LJ(value);
                    if (C1483030oaQ.LIZIZ == null) {
                        C1483030oaQ.LIZIZ = value;
                    }
                }
            }, Functions.LIZLLL);
        }
        jsBridgeService.initTTLiveSdkJsb();
        IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
        if (iMiddleWareHostContext != null) {
            iMiddleWareHostContext.initHostJsbRegister();
        }
        XBridgeMixRevealManager xBridgeMixRevealManager = XBridgeMixRevealManager.INSTANCE;
        int i = C1484000obz.LIZ;
        IH5AssistService iH5AssistService = (IH5AssistService) ServiceManager.getService(IH5AssistService.class);
        if (iH5AssistService != null) {
            externalMethodInjector = iH5AssistService.getExternalMethodInjector();
        } else {
            externalMethodInjector = null;
        }
        xBridgeMixRevealManager.setExternalMethodInjector(externalMethodInjector);
    }

    public static boolean LIZLLL(InterfaceC1426560n7L jsBridgeService, InterfaceC1481650oYC lynxService, InterfaceC1481660oYD h5Service) {
        IExternalMethodInjector externalMethodInjector;
        Intrinsics.checkNotNullParameter(jsBridgeService, "jsBridgeService");
        Intrinsics.checkNotNullParameter(lynxService, "lynxService");
        Intrinsics.checkNotNullParameter(h5Service, "h5Service");
        if (!LIZJ) {
            ALogger.i("AnnieNGInitHelper", "initAnnieXCardEnv, initAnnieXCardLiveEnv");
            if (ServiceManager.getService(IMiddleWareHostContext.class) == null) {
                ALogger.e("AnnieNGInitHelper", "initAnnieXCardLiveEnv skip by IMiddleWareHostContext is null");
                return true ^ new SSettingKey<Boolean>() { // from class: X.0OlW
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue();
            }
            Application applicationLIZ = C442650HHg.LIZ();
            Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
            AnnieGlobalConfig.Builder builder = new AnnieGlobalConfig.Builder(applicationLIZ);
            AFLambdaS388S0000000_30 block = AFLambdaS388S0000000_30.get$arr$(164);
            Intrinsics.checkNotNullParameter(block, "block");
            if (!C1482800oa3.LJI) {
                block.invoke(C1482780oa1.LIZLLL);
            }
            AFLambdaS388S0000000_30 block2 = AFLambdaS388S0000000_30.get$arr$(165);
            Intrinsics.checkNotNullParameter(block2, "block");
            if (!C1482800oa3.LJI) {
                block2.invoke(C1482780oa1.LIZ);
            }
            AFLambdaS388S0000000_30 block3 = AFLambdaS388S0000000_30.get$arr$(166);
            Intrinsics.checkNotNullParameter(block3, "block");
            if (!C1482800oa3.LJI) {
                block3.invoke(C1482780oa1.LIZJ);
            }
            ALambdaS38S0010000_30 aLambdaS38S0010000_30 = new ALambdaS38S0010000_30(true, 8);
            if (!C1482800oa3.LJI) {
                aLambdaS38S0010000_30.invoke(C1482780oa1.LIZIZ);
            }
            C1482800oa3.LIZLLL("annie_lynx", new C1486290ofg(new ALambdaS914S0100000_30(lynxService, 744)));
            builder.initConfig();
            Annie.LJIIL(IAnnieXLiveExtService.class, new C1482670oZq(), "host");
            LJFF(h5Service, jsBridgeService, lynxService);
            try {
                if (new SSettingKey<Boolean>() { // from class: X.0OmO
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    jsBridgeService.registerDataShare();
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.AnnieNGInitHelper", "initAnnieXCardLiveEnv", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LIZJ = true;
        }
        XBridgeMixRevealManager xBridgeMixRevealManager = XBridgeMixRevealManager.INSTANCE;
        if (xBridgeMixRevealManager.getExternalMethodInjector() != null) {
            return true;
        }
        int i = C1484000obz.LIZ;
        IH5AssistService iH5AssistService = (IH5AssistService) ServiceManager.getService(IH5AssistService.class);
        if (iH5AssistService != null) {
            externalMethodInjector = iH5AssistService.getExternalMethodInjector();
        } else {
            externalMethodInjector = null;
        }
        xBridgeMixRevealManager.setExternalMethodInjector(externalMethodInjector);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.0nCx] */
    public static void LJFF(final InterfaceC1481660oYD interfaceC1481660oYD, final InterfaceC1426560n7L interfaceC1426560n7L, final InterfaceC1481650oYC interfaceC1481650oYC) {
        AnnieEnv.LIZLLL(InterfaceC1426770n7g.class, new AnnieAbilityProviderImpl(interfaceC1481660oYD, interfaceC1426560n7L, interfaceC1481650oYC), true, 4);
        AnnieEnv.LIZLLL(InterfaceC1547170qFs.class, new InterfaceC1547170qFs() { // from class: X.0aO3
            @Override // X.InterfaceC1547170qFs
            public final boolean LJJJJL(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                SettingCacheV2.LIZ.getClass();
                return SettingCacheV2.LIZJ().containsKey(key);
            }

            @Override // X.InterfaceC1547170qFs
            public final Object LJLZ(Type type, Object obj, String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(type, "type");
                SettingCacheV2.LIZ.getClass();
                return SettingCacheV2.LJIIIZ(name, obj, type, false, false, false);
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1923607Yp.class, new InterfaceC1923607Yp() { // from class: X.0oZI
            @Override // X.InterfaceC1923607Yp
            public final Map<String, String> LJJLIIIJLJLI() {
                IRoom value;
                String idStr;
                String ownerUserIdString;
                String secUid;
                String log_pb;
                String requestId;
                Map<String, String> value2;
                InterfaceC1725406iX interfaceC1725406iXLIZLLL;
                InterfaceC1162704Zy<Episode> episode;
                Episode value3;
                String str;
                boolean zIsVSRoomEnableSeek;
                IEpisodeExtraInfo iEpisodeExtraInfo;
                Long id;
                Object obj;
                boolean z;
                boolean z2;
                IBaseUser owner;
                String str2;
                String str3;
                IBaseUser owner2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
                InterfaceC1162204Zt<IRoom> room = interfaceC1591810rPsLJ.getRoom();
                if (room != null) {
                    value = room.getValue();
                } else {
                    value = null;
                }
                String str4 = "";
                if (value == null || (idStr = value.getIdStr()) == null) {
                    idStr = "";
                }
                linkedHashMap.put("room_id", idStr);
                if (value == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
                    ownerUserIdString = "";
                }
                linkedHashMap.put("anchor_id", ownerUserIdString);
                if (value == null || (owner2 = value.getOwner()) == null || (secUid = owner2.getSecUid()) == null) {
                    secUid = "";
                }
                linkedHashMap.put("sec_anchor_id", secUid);
                IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
                String currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                if (currentUserIdStr == null) {
                    currentUserIdStr = "";
                }
                linkedHashMap.put("user_id", currentUserIdStr);
                String secUid2 = iMiddlewareUserCenterUser.getCurrentUser().getSecUid();
                if (secUid2 == null) {
                    secUid2 = "";
                }
                linkedHashMap.put("sec_user_id", secUid2);
                if (value == null || (log_pb = value.getLog_pb()) == null) {
                    log_pb = "";
                }
                linkedHashMap.put("log_pb", log_pb);
                if (value == null || (requestId = value.getRequestId()) == null) {
                    requestId = "";
                }
                linkedHashMap.put("request_id", requestId);
                ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                if (filter instanceof IMiddlewarePageFilter) {
                    String str5 = filter.getMap().get("enter_from");
                    if (str5 == null) {
                        str5 = "";
                    }
                    linkedHashMap.put("enter_from", str5);
                    String str6 = filter.getMap().get("source");
                    if (str6 == null) {
                        str6 = "";
                    }
                    linkedHashMap.put("source", str6);
                    String str7 = filter.getMap().get("push_type");
                    if (str7 == null) {
                        str7 = "";
                    }
                    linkedHashMap.put("push_type", str7);
                    String str8 = filter.getMap().get("action_type");
                    if (str8 == null) {
                        str8 = "";
                    }
                    linkedHashMap.put("action_type", str8);
                    String str9 = filter.getMap().get("video_id");
                    if (str9 == null) {
                        str9 = "";
                    }
                    linkedHashMap.put("video_id", str9);
                    String str10 = filter.getMap().get("gd_label");
                    if (str10 == null) {
                        str10 = "";
                    }
                    linkedHashMap.put("gd_label", str10);
                    if (!TextUtils.isEmpty(filter.getMap().get("enter_from_ad_type")) ? (str3 = filter.getMap().get("enter_from_ad_type")) == null : (str3 = filter.getMap().get("enter_from_merge")) == null) {
                        str3 = "";
                    }
                    linkedHashMap.put("enter_from_merge", str3);
                    String str11 = filter.getMap().get("enter_method");
                    if (str11 == null) {
                        str11 = "";
                    }
                    linkedHashMap.put("enter_method", str11);
                }
                ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
                if (filter2 instanceof IMiddlewareRoomFilter) {
                    String str12 = filter2.getMap().get("lottery_id");
                    if (str12 == null) {
                        str12 = "";
                    }
                    linkedHashMap.put("lottery_id", str12);
                    String str13 = filter2.getMap().get("is_fans");
                    if (str13 != null) {
                        str4 = str13;
                    }
                    linkedHashMap.put("is_fans", str4);
                    String str14 = filter2.getMap().get("joint_anchor_id");
                    if (str14 != null) {
                        linkedHashMap.put("from_user_id", str14);
                        linkedHashMap.put("joint_anchor_id", str14);
                    }
                    String str15 = filter2.getMap().get("live_template_type");
                    if (str15 != null) {
                        linkedHashMap.put("live_template_type", str15);
                    }
                }
                if (value != null) {
                    String str16 = "0";
                    if (!value.allowGift()) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("allow_gift", obj);
                    InterfaceC21162017kt interfaceC21162017kt = (InterfaceC21162017kt) C21161317km.a.getService(InterfaceC21162017kt.class);
                    if (interfaceC21162017kt != null && interfaceC21162017kt.LIZJ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    linkedHashMap.put("allow_exchange", C279740Ar3.LIZIZ(z));
                    DesireInfo desireInfo = value.getDesireInfo();
                    if (desireInfo != null && (str2 = desireInfo.desireIdStr) != null) {
                        linkedHashMap.put("desire_id", str2);
                    }
                    if (value.isPaidRoom()) {
                        str16 = ProfileManager.VERSION;
                    }
                    linkedHashMap.put("is_paidlive", str16);
                    IRoom iRoomLIZ = C902440ZLr.LIZ();
                    if (new SSettingKey<Boolean>() { // from class: X.0oZJ
                        {
                            Boolean bool = Boolean.FALSE;
                        }
                    }.getValue().booleanValue() && iRoomLIZ != null && (owner = iRoomLIZ.getOwner()) != null && owner.isEnableShowFansClubReverse()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    IRoomAuthStatus roomAuthStatus = value.getRoomAuthStatus();
                    if (roomAuthStatus != null) {
                        if (roomAuthStatus.getEcomFansClubAuth() == 1 && !z2) {
                            linkedHashMap.put("fansclub_type", "ecom");
                        } else {
                            linkedHashMap.put("fansclub_type", "live");
                        }
                    }
                }
                LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
                linkedHashMap.put("currency_name", liveCoinConfigUtils.getCurrencyDesc());
                linkedHashMap.put("short_currency_name", liveCoinConfigUtils.getCurrency());
                linkedHashMap.put("currency_full_name", liveCoinConfigUtils.getCurrencyFullDesc());
                linkedHashMap.put("point_name", liveCoinConfigUtils.getPoint());
                linkedHashMap.put("recharge_desc", C633220Olp.LIZ());
                if (value != null) {
                    RoomInteractData roomInteractData = value.getRoomInteractData();
                    if (roomInteractData != null && (iEpisodeExtraInfo = roomInteractData.LIZIZ) != null && (id = iEpisodeExtraInfo.getId()) != null) {
                        linkedHashMap.put("vs_episode_id", String.valueOf(id.longValue()));
                    }
                    if (value.isMergeVSRoom()) {
                        linkedHashMap.put("vs_is_merge", ProfileManager.VERSION);
                        if (Intrinsics.areEqual(interfaceC1591810rPsLJ.LJJJJZI(), Boolean.TRUE)) {
                            str = "portrait";
                        } else {
                            str = "landscape";
                        }
                        linkedHashMap.put("vs_screen_type", str);
                        IRoomAuthStatus roomAuthStatus2 = value.getRoomAuthStatus();
                        if (roomAuthStatus2 != null) {
                            zIsVSRoomEnableSeek = roomAuthStatus2.isVSRoomEnableSeek();
                        } else {
                            zIsVSRoomEnableSeek = false;
                        }
                        linkedHashMap.put("can_replay", String.valueOf(zIsVSRoomEnableSeek));
                        linkedHashMap.putAll(AnnieParamUtil.LJIIIIZZ());
                    }
                }
                VSScopeUtil.INSTANCE.getClass();
                if (VSScopeUtil.LIZ && (interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(null)) != null && (episode = ((ReplayDataContext) interfaceC1725406iXLIZLLL).getEpisode()) != null && (value3 = episode.getValue()) != null) {
                    linkedHashMap.putAll(AnonymousClass0758.LIZ(value3).LIZ());
                    String strJg = C07NN.LIZLLL(null).Jg(PaidSceneEnum.PAID_REPLAY_ROOM);
                    if (strJg.length() > 0) {
                        linkedHashMap.put("watch_paidlive_status", strJg);
                    }
                }
                InterfaceC1162204Zt<Map<String, String>> interfaceC1162204ZtK5 = C313670CBe.LJ().k5();
                if (interfaceC1162204ZtK5 != null && (value2 = interfaceC1162204ZtK5.getValue()) != null) {
                    for (Map.Entry<String, String> entry : value2.entrySet()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                if (!TextUtils.isEmpty(LiveAdLog.inst().getCreativeId())) {
                    linkedHashMap.put("creative_id", LiveAdLog.inst().getCreativeId());
                }
                return linkedHashMap;
            }
        }, true, 4);
        AnnieEnv.LIZLLL(IAnnieDialogService.class, new IAnnieDialogService() { // from class: X.06KV
            public boolean LIZ;
            public int LIZIZ;

            @Override // com.bytedance.android.annie.service.dialog.IAnnieDialogService
            public final ILiveAnnieXDialog getIAnnieXLiveDialog() {
                return new LiveAnnieXDialogImpl();
            }

            @Override // com.bytedance.android.annie.service.dialog.IAnnieDialogService
            public void onDismissDialogEvent() {
                Integer numValueOf = Integer.valueOf(this.LIZIZ);
                if (numValueOf.intValue() != 0) {
                    RxBus.LIZJ().LIZ(new C06KR(false, numValueOf.intValue()));
                }
            }

            @Override // com.bytedance.android.annie.service.dialog.IAnnieDialogService
            public void onShowDialogEvent(float f) {
                int i;
                double d = f;
                if (d >= 0.5d) {
                    i = 4;
                } else if (d < 0.5d) {
                    i = 32;
                } else {
                    i = 0;
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf.intValue() != 0) {
                    int iIntValue = numValueOf.intValue();
                    this.LIZIZ = iIntValue;
                    RxBus.LIZJ().LIZ(new C06KR(true, iIntValue));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
            @Override // com.bytedance.android.annie.service.dialog.IAnnieDialogService
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Integer LJJLIIIIJ(java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
                /*
                    r7 = this;
                    java.lang.String r0 = "map"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
                    r5.<init>()
                    com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_USE_PLAYER_BOTTOM_HEIGHT_ENABLE_ONLY_VS r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_USE_PLAYER_BOTTOM_HEIGHT_ENABLE_ONLY_VS
                        static {
                            /*
                                com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_USE_PLAYER_BOTTOM_HEIGHT_ENABLE_ONLY_VS r0 = new com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_USE_PLAYER_BOTTOM_HEIGHT_ENABLE_ONLY_VS
                                r0.<init>()
                                
                                // error: 0x0005: SPUT (r0 I:com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_USE_PLAYER_BOTTOM_HEIGHT_ENABLE_ONLY_VS) com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_USE_PLAYER_BOTTOM_HEIGHT_ENABLE_ONLY_VS.INSTANCE com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_USE_PLAYER_BOTTOM_HEIGHT_ENABLE_ONLY_VS
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_USE_PLAYER_BOTTOM_HEIGHT_ENABLE_ONLY_VS.<clinit>():void");
                        }

                        {
                            /*
                                r3 = this;
                                java.lang.String r2 = "use_player_bottom_height参数只有节目直播间生效"
                                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                                java.lang.String r0 = "live_use_player_bottom_height_enable_only_vs"
                                r3.<init>(r0, r2, r1, r1)
                                return
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_USE_PLAYER_BOTTOM_HEIGHT_ENABLE_ONLY_VS.<init>():void");
                        }
                    }
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    r3 = 0
                    r6 = 1
                    r4 = 0
                    if (r0 == 0) goto L33
                    X.0rPs r0 = X.C313670CBe.LJ()
                    X.04Zt r0 = r0.getRoom()
                    if (r0 == 0) goto La2
                    java.lang.Object r0 = r0.getValue()
                    com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
                    if (r0 == 0) goto La2
                    boolean r0 = r0.isMergeVSRoom()
                    if (r0 != r6) goto La2
                L33:
                    X.0rPs r0 = X.C313670CBe.LJ()
                    X.04Zy r0 = r0.Pa()
                    if (r0 == 0) goto L66
                    java.lang.Object r1 = r0.getValue()
                    X.06KW r1 = (X.C06KW) r1
                    if (r1 == 0) goto L66
                    com.bytedance.ies.sdk.widgets.info.WidgetInfo r0 = r1.LIZIZ()
                    if (r0 == 0) goto L66
                    com.bytedance.ies.sdk.widgets.info.WidgetInfo r2 = r1.LIZ()
                    if (r2 == 0) goto L66
                    int r1 = r0.getContentViewWidth()
                    int r0 = r0.getContentViewHeight()
                    if (r1 < r0) goto L5c
                    r6 = 0
                L5c:
                    r7.LIZ = r6
                    int r0 = r2.getContentViewHeight()
                    java.util.Map r5 = r7.LLIIZ(r0, r8)
                L66:
                    X.06iX r0 = X.C1756906nc.LIZLLL(r3)
                    if (r0 == 0) goto L92
                    com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext r0 = (com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext) r0
                    X.06ep r0 = r0.YQ()
                    if (r0 == 0) goto L92
                    java.lang.Object r1 = r0.getValue()
                    X.06HL r1 = (X.C06HL) r1
                    if (r1 == 0) goto L92
                    com.bytedance.ies.sdk.widgets.info.WidgetInfo r0 = r1.LIZ()
                    if (r0 == 0) goto L92
                    com.bytedance.ies.sdk.widgets.info.WidgetInfo r0 = r1.LIZ()
                    if (r0 == 0) goto La0
                    int r0 = r0.getContentViewHeight()
                L8c:
                    r7.LIZ = r4
                    java.util.Map r5 = r7.LLIIZ(r0, r8)
                L92:
                    java.lang.String r0 = "height_behind_player_widget"
                    java.lang.Object r1 = r5.get(r0)
                    boolean r0 = r1 instanceof java.lang.Integer
                    if (r0 == 0) goto L9f
                    r3 = r1
                    java.lang.Integer r3 = (java.lang.Integer) r3
                L9f:
                    return r3
                La0:
                    r0 = 0
                    goto L8c
                La2:
                    X.04YF r2 = com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext.y8
                    r0 = 0
                    r2.getClass()
                    com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext r0 = X.C04YF.LIZ(r0, r3)
                    boolean r0 = com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper.LIZIZ(r0)
                    if (r0 == 0) goto L66
                    goto L33
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C06KV.LJJLIIIIJ(java.util.Map):java.lang.Integer");
            }

            public final Map LLIIZ(int i, Map map) {
                InterfaceC1725406iX interfaceC1725406iXLIZLLL;
                InterfaceC1162704Zy<Episode> episode;
                Episode value;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!OrientationUtils.LJIIL()) {
                    if (PadConfigUtils.LIZJ() && map.containsKey("margin_bottom")) {
                        Intrinsics.checkNotNull(map.get("margin_bottom"), "null cannot be cast to non-null type kotlin.Int");
                        i -= (int) UtilityKotlinExtentionsKt.LJIIIZ(((Integer) r1).intValue());
                    }
                    if (PadConfigUtils.LIZJ() && (((interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(null)) != null && (episode = ((ReplayDataContext) interfaceC1725406iXLIZLLL).getEpisode()) != null && (value = episode.getValue()) != null && value.isMatchEpisode()) || Intrinsics.areEqual(C313670CBe.LJ().isMatchRoom(), Boolean.TRUE))) {
                        i -= (int) UtilityKotlinExtentionsKt.LJIIIZ(38);
                    }
                    if (i > 0 && !this.LIZ) {
                        linkedHashMap.put("height_behind_player_widget", Integer.valueOf(i));
                    }
                }
                return linkedHashMap;
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1483760obb.class, new InterfaceC1483760obb(interfaceC1481650oYC) { // from class: X.0oYz
            public final InterfaceC1481650oYC LIZ;

            @Override // X.InterfaceC1483760obb
            public final String LJLJLJ() {
                return String.valueOf(C468020IGv.LIZ);
            }

            {
                this.LIZ = interfaceC1481650oYC;
            }

            @Override // X.InterfaceC1483760obb
            public final void LLFF(LynxView lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("injectLynxSoLib===>");
                sb.append(lynxView);
                sb.append(" ;");
                ALogger.i("AnnieNGInitHelper", StringBuilderCache.release(sb));
                ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).loadLynxSoLib(lynxView);
            }

            /* JADX WARN: Removed duplicated region for block: B:51:0x0166  */
            /* JADX WARN: Removed duplicated region for block: B:54:0x0177  */
            @Override // X.InterfaceC1483760obb
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJLIL(X.C2399231IpK r18, android.content.Context r19, java.lang.String r20, boolean r21, java.lang.String r22) {
                /*
                    Method dump skipped, instructions count: 481
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1482140oYz.LJLIL(X.1IpK, android.content.Context, java.lang.String, boolean, java.lang.String):void");
            }
        }, true, 4);
        Annie.LJIIL(IAnnieXLiveExtService.class, new C1482670oZq(), "host");
        AnnieEnv.LIZLLL(InterfaceC839010Woy.class, new InterfaceC839010Woy(interfaceC1481660oYD) { // from class: X.0oYS
            public final InterfaceC1481660oYD LIZ;

            @Override // X.InterfaceC839010Woy
            public final boolean LLIILZL(ViewParent parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                return parentView instanceof LiveVerticalViewPager;
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1481660oYD, "h5Service");
                this.LIZ = interfaceC1481660oYD;
            }

            @Override // X.InterfaceC839010Woy
            public final void LJJIJLIJ(Activity activity, WebView webView, String str, String str2, String str3, String str4, long j) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(webView, "webView");
                if (str != null) {
                    C1606010rmm.LIZIZ.action().webViewDownload(activity, webView, str, str2, str3, str4, j, this.LIZ.LIZLLL(str));
                }
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1429950nCo.class, new InterfaceC1429950nCo() { // from class: X.0oaF
            @Override // X.InterfaceC1429950nCo
            public final void LJJLIIIJ(Environment env, final Function0<Unit> block) {
                Intrinsics.checkNotNullParameter(env, "env");
                Intrinsics.checkNotNullParameter(block, "block");
                env.LJIJJLI = new InterfaceC1520500pYr() { // from class: X.0oaM
                    @Override // X.InterfaceC1520500pYr
                    public final void LIZ() {
                        block.invoke();
                    }
                };
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC20342514c0.class, new AnniePerformanceServiceImpl(), true, 4);
        AnnieEnv.LIZLLL(InterfaceC1423890n32.class, new InterfaceC1423890n32() { // from class: X.0oZz
            @Override // X.InterfaceC1423890n32
            public final void LJJJJJ(JsBridge2 jsBridge2, final Function2<? super String, ? super String, Unit> block) {
                Intrinsics.checkNotNullParameter(jsBridge2, "jsBridge2");
                Intrinsics.checkNotNullParameter(block, "block");
                jsBridge2.LIZ.LJIIIIZZ = new C0IS0() { // from class: X.0IRz
                    @Override // X.C0IS0
                    public final void LIZ(String str, String str2) {
                        if (Intrinsics.areEqual("host", str)) {
                            block.invoke(str, str2);
                        }
                    }
                };
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1482980oaL.class, new InterfaceC1482980oaL() { // from class: X.0oZx
            @Override // X.InterfaceC1482980oaL
            public final Set<String> LJIL() {
                return SetsKt__SetsKt.setOf((Object[]) new String[]{"sendLogV3", "setStorage"});
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC839050Wp2.class, new InterfaceC839050Wp2() { // from class: X.0BUh
            @Override // X.InterfaceC839050Wp2
            public final boolean LJLJL(Context context, Uri uri, View view, JSONObject jSONObject) {
                String sourceBtmToken2Schema;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(uri, "uri");
                IBaseLiveActionHandler iBaseLiveActionHandlerActionHandler = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).actionHandler();
                IMiddlewareHostBusiness iMiddlewareHostBusiness = (IMiddlewareHostBusiness) ServiceManager.getService(IMiddlewareHostBusiness.class);
                if (iMiddlewareHostBusiness != null && (sourceBtmToken2Schema = iMiddlewareHostBusiness.getSourceBtmToken2Schema(view, jSONObject)) != null && sourceBtmToken2Schema.length() != 0) {
                    uri = uri.buildUpon().appendQueryParameter("source_btm_token", sourceBtmToken2Schema).build();
                    Intrinsics.checkNotNullExpressionValue(uri, "build(...)");
                }
                return iBaseLiveActionHandlerActionHandler.handle(context, uri);
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1527570pkG.class, new InterfaceC1527570pkG() { // from class: X.07zC
            @Override // X.InterfaceC1527570pkG
            public final List<Object> LJJII(Context context, String url) {
                List<Object> listEcBehaviorAdd;
                Intrinsics.checkNotNullParameter(url, "url");
                IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
                if (iMiddlewareHostAction != null && (listEcBehaviorAdd = iMiddlewareHostAction.ecBehaviorAdd(context, url)) != null) {
                    return listEcBehaviorAdd;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.InterfaceC1527570pkG
            public final List LLIIII(Context context, C1537920q0x xResourceLoader) {
                List listCreateHostDefinedLynxBehavior;
                Intrinsics.checkNotNullParameter(xResourceLoader, "xResourceLoader");
                IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
                if (iMiddlewareHostAction != null && (listCreateHostDefinedLynxBehavior = iMiddlewareHostAction.createHostDefinedLynxBehavior(context, xResourceLoader)) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listCreateHostDefinedLynxBehavior, 10));
                    for (Object obj : listCreateHostDefinedLynxBehavior) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.lynx.tasm.behavior.Behavior");
                        arrayList.add(obj);
                    }
                    return arrayList;
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }
        }, true, 4);
        LJ();
        AnnieEnv.LIZLLL(InterfaceC1429730nCS.class, new InterfaceC1429730nCS(interfaceC1481650oYC) { // from class: X.0oYI
            public final InterfaceC1481650oYC LIZ;

            {
                this.LIZ = interfaceC1481650oYC;
            }

            @Override // X.InterfaceC1429730nCS
            public final Object LJ(String str, Map data) {
                Intrinsics.checkNotNullParameter(data, "data");
                InterfaceC1481650oYC interfaceC1481650oYC2 = this.LIZ;
                if (interfaceC1481650oYC2 != null) {
                    return interfaceC1481650oYC2.LJ(str, data);
                }
                return null;
            }

            @Override // X.InterfaceC1429730nCS
            public final void LJIIIIZZ(View lynxView, Object data, boolean z) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                Intrinsics.checkNotNullParameter(data, "data");
                InterfaceC1481650oYC interfaceC1481650oYC2 = this.LIZ;
                if (interfaceC1481650oYC2 != null) {
                    interfaceC1481650oYC2.LJIIIIZZ(lynxView, data, z);
                }
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1486210ofY.class, new InterfaceC1486210ofY() { // from class: X.0oax
            @Override // X.InterfaceC1486210ofY
            public final boolean isTTWebView() {
                return ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).isTTWebView();
            }

            @Override // X.InterfaceC1486210ofY
            public final JSONObject LJLJJLL(WebView webView) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).getTTWebViewPerfTiming(webView);
            }

            @Override // X.InterfaceC1486210ofY
            public final void LLIIIZ(WebView webView) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                if (((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).isTTWebView()) {
                    webView.evaluateJavascript("ttwebview:/*enableTTLogEvent*/;", null);
                }
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1483520obD.class, new InterfaceC1483520obD() { // from class: X.0oaC
            @Override // X.InterfaceC1483520obD
            public final void e(String str, Throwable th) {
                ALogger.e(str, th);
            }

            @Override // X.InterfaceC1483520obD
            public final void e(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALogger.e(tag, msg);
            }

            @Override // X.InterfaceC1483520obD
            public final void i(String tag, String msg) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                ALogger.i(tag, msg);
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC937980aPJ.class, new InterfaceC937980aPJ() { // from class: X.0mmq
            @Override // X.InterfaceC937980aPJ
            public final void LJJZZI(String eventName, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(map, "map");
                logV3(eventName, map);
            }

            @Override // X.InterfaceC937980aPJ
            public final void logV3(String eventName, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (StringsKt__StringsJVMKt.startsWith$default(eventName, "livesdk_replay_video", false, 2, null)) {
                    InterfaceC1894107Ng interfaceC1894107NgLJFF = C1756906nc.LJFF();
                    if (interfaceC1894107NgLJFF != null) {
                        interfaceC1894107NgLJFF.sendLog(null, eventName, extra, new Object[0]);
                        return;
                    }
                    return;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(eventName, "vs_", false, 2, null)) {
                    ((ILiveCoreService) ServiceManager.LJIIJ(ILiveCoreService.class)).sendLog(eventName, extra, new Object[0]);
                } else if (new SSettingKey<Boolean>() { // from class: X.0Olb
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    MiddlewareLiveLogger.inst().sendLog(eventName, extra, IRoom.class, C274780Aj3.class);
                } else {
                    MiddlewareLiveLogger.inst().sendLog(eventName, extra, new Object[0]);
                }
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1426800n7j.class, new InterfaceC1426800n7j(interfaceC1426560n7L) { // from class: X.0n7R
            public final InterfaceC1426560n7L LIZ;

            {
                Intrinsics.checkNotNullParameter(interfaceC1426560n7L, "jsBridgeService");
                this.LIZ = interfaceC1426560n7L;
            }

            @Override // X.InterfaceC1426800n7j
            public final void LJLIIL(JSBridgeManager jsBridgeManager, String xBridgeRegisterStrategy) {
                Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
                Intrinsics.checkNotNullParameter(xBridgeRegisterStrategy, "xBridgeRegisterStrategy");
                this.LIZ.registerXBridgeMethods(jsBridgeManager, xBridgeRegisterStrategy);
            }
        }, true, 4);
        AnnieEnv.LIZLLL(C0WD9.class, new C0WD9() { // from class: X.0n8E
            @Override // X.C0WD9
            public final void LLIIJI(ShareInfo shareInfo, FragmentActivity activity) {
                Intrinsics.checkNotNullParameter(shareInfo, "shareInfo");
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (StringsKt__StringsKt.isBlank(shareInfo.getUrl())) {
                    return;
                }
                C20675715oe c20675715oeBuildShareScene = ShareParams.buildShareScene(ShareScene.H5);
                Intrinsics.checkNotNullExpressionValue(c20675715oeBuildShareScene, "buildShareScene(...)");
                String url = shareInfo.getUrl();
                if (!StringsKt__StringsKt.isBlank(url)) {
                    Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
                    builderBuildUpon.appendQueryParameter("__live_platform__", "webcast");
                    url = builderBuildUpon.build().toString();
                    Intrinsics.checkNotNullExpressionValue(url, "toString(...)");
                }
                ILiveMiddlewareShareService iLiveMiddlewareShareService = (ILiveMiddlewareShareService) ServiceManager.LJIIJ(ILiveMiddlewareShareService.class);
                C1873907Fm c1873907Fm = new C1873907Fm(null);
                c20675715oeBuildShareScene.LJIILJJIL = url;
                c20675715oeBuildShareScene.LJIIZILJ = shareInfo.getDescription();
                c20675715oeBuildShareScene.LJIJ = shareInfo.getImage();
                c20675715oeBuildShareScene.LJIILL = shareInfo.getTitle();
                LiveWebShareParams liveWebShareParams = new LiveWebShareParams();
                liveWebShareParams.LJJJLIIL(url);
                liveWebShareParams.LJJJJIZL(shareInfo.getDescription());
                liveWebShareParams.LJJJJJL(shareInfo.getImage());
                liveWebShareParams.LJJJJZ(shareInfo.getTitle());
                c20675715oeBuildShareScene.LJJJJLL = liveWebShareParams;
                c1873907Fm.LIZLLL = c20675715oeBuildShareScene.LIZ();
                c1873907Fm.LIZIZ = activity;
                iLiveMiddlewareShareService.share(c1873907Fm.LIZ(), "AnnieNGInitHelper", LiveShareType.SHARE_DIALOG, null);
            }
        }, true, 4);
        if (ChannelUtils.isPerformanceTest()) {
            C1430020nCv.LIZ.LJLLLLLL(DebugTatPosition.TOP_RIGHT, new Object() { // from class: X.0nCx
            });
        }
        AnnieEnv.LIZLLL(InterfaceC1538370q1g.class, new InterfaceC1538370q1g(interfaceC1481660oYD) { // from class: X.0oYH
            public final InterfaceC1481660oYD LIZ;

            @Override // X.InterfaceC1538370q1g
            public final AnnieFragment LJIJJLI() {
                return this.LIZ.LJI();
            }

            @Override // X.InterfaceC1538370q1g
            public final HybridFragment LLIFFJFJJ() {
                return this.LIZ.LIZJ();
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1481660oYD, "h5Service");
                this.LIZ = interfaceC1481660oYD;
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1483150oac.class, new InterfaceC1483150oac(interfaceC1481650oYC) { // from class: X.0oaP
            public final InterfaceC1481650oYC LIZ;

            {
                this.LIZ = interfaceC1481650oYC;
            }
        }, true, 4);
        AnnieEnv.LIZLLL(IAnnieNetworkService.class, new C1430310nDO(), true, 4);
        AnnieEnv.LIZLLL(InterfaceC1428880nB5.class, new InterfaceC1428880nB5(interfaceC1481650oYC) { // from class: X.0nAx
            public final InterfaceC1481650oYC LIZ;

            {
                this.LIZ = interfaceC1481650oYC;
            }

            @Override // X.InterfaceC1428880nB5
            public final void LLFZ(String str, JSONObject jSONObject) {
                C1548940qIj c1548940qIjLJIILJJIL;
                InterfaceC1481650oYC interfaceC1481650oYC2 = this.LIZ;
                if (interfaceC1481650oYC2 != null && (c1548940qIjLJIILJJIL = interfaceC1481650oYC2.LJIILJJIL()) != null) {
                    c1548940qIjLJIILJJIL.LIZ(null, "hybrid_state_observe_monitor", str, null, null, jSONObject, false);
                }
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1429010nBI.class, new AnnieExternalServiceImpl(), true, 4);
        ALogger.i("AnnieNGInitHelper", "initAnnieEnv, registerService with IFinalGlobalPropsParamsService");
        AnnieEnv.LIZLLL(InterfaceC1483340oav.class, new InterfaceC1483340oav() { // from class: X.0oZe
            @Override // X.InterfaceC1483340oav
            public final void LJJLJ(C2399231IpK param) {
                Intrinsics.checkNotNullParameter(param, "param");
                AnnieParamUtil.LIZ(param);
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1484020oc1.class, new InterfaceC1484020oc1() { // from class: X.0oZv
            @Override // X.InterfaceC1484020oc1
            public final void LJIILL(String str, final InterfaceC1483040oaR interfaceC1483040oaR) {
                C1F5J c1f5jLIZIZ = C1483450ob6.LIZIZ(str);
                if (c1f5jLIZIZ != null) {
                    ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).createRedirectProcessor().LIZ(c1f5jLIZIZ, new InterfaceC19788512Ns() { // from class: X.0oaJ
                        @Override // X.InterfaceC19788512Ns
                        public final void onSuccess(String finalSchema) {
                            Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                            InterfaceC1483040oaR interfaceC1483040oaR2 = interfaceC1483040oaR;
                            if (interfaceC1483040oaR2 != null) {
                                interfaceC1483040oaR2.onSuccess(finalSchema);
                            }
                        }

                        @Override // X.InterfaceC19788512Ns
                        public final void onFail(int i, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            InterfaceC1483040oaR interfaceC1483040oaR2 = interfaceC1483040oaR;
                            if (interfaceC1483040oaR2 != null) {
                                interfaceC1483040oaR2.onFail(i, msg);
                            }
                        }
                    });
                } else {
                    if (interfaceC1483040oaR == null) {
                        return;
                    }
                    interfaceC1483040oaR.onFail(1002, "illegal redirect schema");
                }
            }
        }, true, 4);
        AnnieEnv.LIZLLL(InterfaceC1439980nSz.class, new InterfaceC1439980nSz() { // from class: X.0oaA
            @Override // X.InterfaceC1439980nSz
            public final int getEffectiveConnectionType() {
                return TTNetInit.getEffectiveConnectionType();
            }

            @Override // X.InterfaceC1439980nSz
            public final float LJLLJ() {
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    return iPerformanceManager.getFpsInMin();
                }
                return -1.0f;
            }

            @Override // X.InterfaceC1439980nSz
            public final float getScreenFps() {
                IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
                if (iPerformanceManager != null) {
                    return iPerformanceManager.getFps();
                }
                return -1.0f;
            }
        }, true, 4);
        AnnieEnv.LIZLLL(C1E4Z.class, new AnnieBridgeAsrService(), true, 4);
        AnnieEnv.LIZLLL(InterfaceC1423270n22.class, new C1E4H(), true, 4);
        AnnieEnv.LIZLLL(InterfaceC1423030n1e.class, new InterfaceC1423030n1e() { // from class: X.0nv7
            @Override // X.InterfaceC1423030n1e
            public final void LJJIIJZLJL(Map<String, Object> data) {
                String string;
                IHostUser iHostUserUser;
                Intrinsics.checkNotNullParameter(data, "data");
                ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).appendBcmInfo(data, null, null);
                IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                data.put("is_live_saas", Boolean.FALSE);
                data.put("webcast_version", String.valueOf(C468020IGv.LIZ));
                C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
                String str = "";
                if (c1486130ofQ == null || (iHostUserUser = c1486130ofQ.user()) == null || (string = Long.valueOf(iHostUserUser.hostUserId()).toString()) == null) {
                    string = "";
                }
                data.put("host_uid", string);
                if (iMiddleWareHostContext != null) {
                    data.put("saas_webcast_app_id", Integer.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).appId()));
                    String strEcHostAppId = iMiddleWareHostContext.ecHostAppId();
                    if (strEcHostAppId != null) {
                        str = strEcHostAppId;
                    }
                    data.put("ecom_host_appid", str);
                    data.put("fe_param_extra", iMiddleWareHostContext.getFEParamExtra());
                    if (C633740Omf.LIZ.getValue().booleanValue()) {
                        data.put("effect_sdk_version", iMiddleWareHostContext.getEffectSDKVersion());
                    }
                }
            }

            @Override // X.InterfaceC1423030n1e
            public final void LLFFF(Map<String, Object> data) {
                String string;
                IHostUser iHostUserUser;
                Intrinsics.checkNotNullParameter(data, "data");
                ((IMiddlewareHostBusiness) ServiceManager.LJIIJ(IMiddlewareHostBusiness.class)).appendBcmInfo(data, null, null);
                IMiddleWareHostContext iMiddleWareHostContext = (IMiddleWareHostContext) ServiceManager.getService(IMiddleWareHostContext.class);
                data.put("is_live_saas", Boolean.FALSE);
                data.put("webcast_version", String.valueOf(C468020IGv.LIZ));
                C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
                if (c1486130ofQ == null || (iHostUserUser = c1486130ofQ.user()) == null || (string = Long.valueOf(iHostUserUser.hostUserId()).toString()) == null) {
                    string = "";
                }
                data.put("host_uid", string);
                if (iMiddleWareHostContext != null) {
                    data.put("saas_webcast_app_id", Integer.valueOf(((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).appId()));
                    data.put("ecom_host_appid", iMiddleWareHostContext.ecHostAppId());
                    data.put("fe_param_extra", iMiddleWareHostContext.getFEParamExtra());
                    if (C633740Omf.LIZ.getValue().booleanValue()) {
                        data.put("effect_sdk_version", iMiddleWareHostContext.getEffectSDKVersion());
                    }
                }
            }
        }, true, 4);
        AnnieEnv.LIZLLL(IMixMethodProvider.class, new IMixMethodProvider() { // from class: X.0n6v
            @Override // com.bytedance.android.annie.xbridge.mix.IMixMethodProvider
            public final void registerMethod(JSBridgeManager jsBridgeManager, IHybridComponent hybridComponent) {
                Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
                Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
                ((IJsBridgeAssistService) ServiceManager.LJIIJ(IJsBridgeAssistService.class)).registerSpecialMethod(jsBridgeManager, hybridComponent);
            }
        }, true, 4);
        Lazy lazy = DegradeUtils.LIZ;
        if (!C935510aLK.LIZ.getValue().booleanValue()) {
            Lazy lazy2 = DegradeUtils.LIZ;
            if (lazy2.getValue() != null) {
                IPerformanceStrategyManager iPerformanceStrategyManager = (IPerformanceStrategyManager) lazy2.getValue();
                Intrinsics.checkNotNull(iPerformanceStrategyManager);
                iPerformanceStrategyManager.registerPerformanceStrategyTask(950, new BasePerformanceStrategyTask() { // from class: X.0oZw
                    @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                    public final boolean onTriggerEnhance(int i, Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
                        Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                        Intrinsics.checkNotNullParameter(monitor, "monitor");
                        return false;
                    }

                    @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                    public final void onTriggerOrigin(Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
                        Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                        Intrinsics.checkNotNullParameter(monitor, "monitor");
                        C1415780mpx.LIZIZ(DegradeStatus.liveDegrade);
                    }

                    @Override // com.bytedance.android.livesdkapi.performance.BasePerformanceStrategyTask
                    public final boolean onTriggerDegrade(int i, Map<String, String> basePerformanceInfo, IPerformanceStrategyMonitor monitor) {
                        Intrinsics.checkNotNullParameter(basePerformanceInfo, "basePerformanceInfo");
                        Intrinsics.checkNotNullParameter(monitor, "monitor");
                        C1415780mpx.LIZ(DegradeStatus.liveDegrade, i, 4);
                        return false;
                    }
                });
            }
        }
    }
}
