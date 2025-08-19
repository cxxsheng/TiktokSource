package com.bytedance.android.live.browser;

import X.AbstractC1419370mvk;
import X.AbstractC1428550nAY;
import X.AbstractC290090BIm;
import X.C02T1;
import X.C04YG;
import X.C1155104Xa;
import X.C1157604Xz;
import X.C1295704vQ;
import X.C1407970mdM;
import X.C1427740n9F;
import X.C1430310nDO;
import X.C1455140nrR;
import X.C1481640oYB;
import X.C1481690oYG;
import X.C1481740oYL;
import X.C1482060oYr;
import X.C1483450ob6;
import X.C1486500og1;
import X.C1487130oh2;
import X.C1527080pjT;
import X.C1527190pje;
import X.C1527210pjg;
import X.C1538790q2M;
import X.C1617300s4z;
import X.C1621630sBy;
import X.C1646530sq8;
import X.C1740906l2;
import X.C1741206l5;
import X.C1741906lC;
import X.C1742006lD;
import X.C18485075s;
import X.C289910BHu;
import X.C548560LWp;
import X.C937270aOA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1302630jtS;
import X.InterfaceC1416290mqm;
import X.InterfaceC1426180n6j;
import X.InterfaceC1426560n7L;
import X.InterfaceC1428410nAK;
import X.InterfaceC1429010nBI;
import X.InterfaceC1429160nBX;
import X.InterfaceC1429450nC0;
import X.InterfaceC1429480nC3;
import X.InterfaceC1455210nrY;
import X.InterfaceC1481650oYC;
import X.InterfaceC1481660oYD;
import X.InterfaceC1481680oYF;
import X.InterfaceC1482300oZF;
import X.InterfaceC343270DRa;
import X.InterfaceC548550LWo;
import X.InterfaceC937930aPE;
import X.InterfaceC945780abt;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.annie.business.AnnieBusinessUtil;
import com.bytedance.android.annie.resource.AnnieGeckoAppRegister;
import com.bytedance.android.annie.resource.AnnieGeckoClient;
import com.bytedance.android.annie.service.business.latch.IAnnieBusinessLatchService;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.gecko.SaaSGeckoAppRegister;
import com.bytedance.android.live.browser.jsbridge.ApiHookImpl;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.service.AnnieExternalServiceImpl;
import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import com.bytedance.android.live.browser.webview.IWebViewRecord;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.lynx.api.AbsJsb2MethodFinder;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.android.live.lynx.api.Jsb2MethodFinder;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.schema.api.WebcastRedirect;
import com.bytedance.android.live.schema.api.WebcastRedirect.WebcastRedirectProcessorImpl;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_LYNX_ADD_COMMON_PARAM;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.ies.bullet.assembler.settings.BulletMixSwitch;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.lynx.tasm.LynxView;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class BrowserServiceImpl implements IBrowserService {
    public static final C1427740n9F Companion = new Object() { // from class: X.0n9F
    };
    public static final InterfaceC1455210nrY diComponent;
    public final Lazy fixLandScale$delegate;
    public InterfaceC1481660oYD h5Service;
    public boolean isUseV2;
    public InterfaceC1426560n7L jsBridgeService;
    public InterfaceC1481650oYC lynxService;
    public InterfaceC1481680oYF prefetchProcessor;
    public InterfaceC548550LWo<IStateObservingService> stateObservingService;
    public final int TYPE_LIVE_BROWSER = 1;
    public final Lazy webcastRedirect$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(228));

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void getHybridCard(Context context, IBrowserService.PageFinishedListener pageFinishedListener, IBrowserService.PageErrorListener pageErrorListener) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void xBridge3Adapter() {
    }

    public final InterfaceC1481680oYF getPrefetchProcessor() {
        return this.prefetchProcessor;
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public void initPrefetch() {
        InterfaceC1481680oYF interfaceC1481680oYF = this.prefetchProcessor;
        if (interfaceC1481680oYF != null) {
            interfaceC1481680oYF.init();
        }
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public AbsJsb2MethodFinder provideJsb2MethodFinder() {
        return new Jsb2MethodFinder();
    }

    private final WebcastRedirect getWebcastRedirect() {
        return (WebcastRedirect) this.webcastRedirect$delegate.getValue();
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public InterfaceC1302630jtS createRedirectProcessor() {
        WebcastRedirect webcastRedirect = getWebcastRedirect();
        webcastRedirect.getClass();
        return webcastRedirect.new WebcastRedirectProcessorImpl(1);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public List<Object> getBehaviorList() {
        return CollectionsKt___CollectionsKt.toMutableList((Collection) getLynxService().getBehaviorList());
    }

    public final InterfaceC1481660oYD getH5Service() {
        InterfaceC1481660oYD interfaceC1481660oYD = this.h5Service;
        if (interfaceC1481660oYD != null) {
            return interfaceC1481660oYD;
        }
        Intrinsics.throwUninitializedPropertyAccessException("h5Service");
        return null;
    }

    public final InterfaceC1426560n7L getJsBridgeService() {
        InterfaceC1426560n7L interfaceC1426560n7L = this.jsBridgeService;
        if (interfaceC1426560n7L != null) {
            return interfaceC1426560n7L;
        }
        Intrinsics.throwUninitializedPropertyAccessException("jsBridgeService");
        return null;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public List<Object> getLiveExportedXElements() {
        return getLynxService().getLiveExportedXElements();
    }

    public final InterfaceC1481650oYC getLynxService() {
        InterfaceC1481650oYC interfaceC1481650oYC = this.lynxService;
        if (interfaceC1481650oYC != null) {
            return interfaceC1481650oYC;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lynxService");
        return null;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public List<Pattern> getOfflinePatterns() {
        List<Pattern> listLIZIZ = C1482060oYr.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(listLIZIZ, "getOfflinePatterns(...)");
        return listLIZIZ;
    }

    public final InterfaceC548550LWo<IStateObservingService> getStateObservingService() {
        InterfaceC548550LWo<IStateObservingService> interfaceC548550LWo = this.stateObservingService;
        if (interfaceC548550LWo != null) {
            return interfaceC548550LWo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stateObservingService");
        return null;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService, com.bytedance.android.live.browser.IBaseBrowserService
    public void initAnnie() {
        AnnieNGInitHelper.LIZJ(getJsBridgeService(), getLynxService(), getH5Service());
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public <T extends LiveRecyclableWidget> Class<T> provideBridgeSupportWidgetClass() {
        return getJsBridgeService().provideBridgeSupportWidgetClass();
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public List<Object> provideLynxLiveBehaviors() {
        return getLynxService().provideLynxLiveBehaviors();
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public <T extends LiveRecyclableWidget> Class<T> provideTestWidgetClass() {
        return getLynxService().LJIIIZ();
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public InterfaceC1482300oZF webViewMonitorHelper() {
        C1527210pjg c1527210pjg = C1527210pjg.LIZ;
        if (LiveInitSettingKeys.get_LIVE_WEBVIEW_USE_MONITOR()) {
            return C1527190pje.LIZ;
        }
        return c1527210pjg;
    }

    public final boolean getFixLandScale() {
        Object value = this.fixLandScale$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public void idleInit() {
        if (this.isUseV2) {
            getH5Service().LIZIZ();
        } else {
            getH5Service().LIZ();
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public boolean initAnnieXCardLiveEnv() {
        return AnnieNGInitHelper.LIZLLL(getJsBridgeService(), getLynxService(), getH5Service());
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public void initRedirectProcessor() {
        WebcastRedirect webcastRedirect = getWebcastRedirect();
        webcastRedirect.getClass();
        webcastRedirect.new WebcastRedirectProcessorImpl(1).LIZ(C1483450ob6.LIZ, null);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void initAnnieGecko() {
        AnnieNGInitHelper.LIZIZ(getLynxService(), Boolean.TRUE);
        AnnieEnv.LIZLLL(InterfaceC1429010nBI.class, new AnnieExternalServiceImpl(), true, 4);
        AnnieEnv.LIZLLL(IAnnieNetworkService.class, new C1430310nDO(), true, 4);
        Single.fromCallable(new Callable() { // from class: X.0q4n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Map<String, ? extends Object> mapMapOf;
                C1540290q4m c1540290q4m = new C1540290q4m();
                c1540290q4m.LIZ = "saas";
                c1540290q4m.LIZIZ = true;
                C635370OpI c635370OpI = new SSettingKey<Boolean>() { // from class: X.0OpI
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                };
                Boolean value = c635370OpI.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                c1540290q4m.LIZLLL = value.booleanValue();
                int iLIZ = C461001k5.LIZ();
                if (iLIZ > 0) {
                    mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ecomSaaSVersion", Integer.valueOf(iLIZ)));
                } else {
                    mapMapOf = null;
                }
                c1540290q4m.LIZJ = mapMapOf;
                if (C1482800oa3.LJI) {
                    new AnnieGeckoClient(c1540290q4m);
                } else {
                    C1484260ocP.LIZIZ("AnnieResourceInterceptor", "annie env not init", false);
                }
                GeckoGlobalManager.inst().registerGecko(new AnnieGeckoAppRegister());
                if (c635370OpI.getValue().booleanValue()) {
                    GeckoGlobalManager.inst().registerGecko(new SaaSGeckoAppRegister());
                }
                return Unit.INSTANCE;
            }
        }).subscribeOn(Schedulers.io()).subscribe();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0n9F] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0nrz] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0nsQ] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ns0] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0nry] */
    static {
        C1481690oYG c1481690oYG = new C1481690oYG();
        if (c1481690oYG.LIZ == null) {
            c1481690oYG.LIZ = new Object() { // from class: X.0nry
            };
        }
        if (c1481690oYG.LIZIZ == null) {
            c1481690oYG.LIZIZ = new Object() { // from class: X.0ns0
            };
        }
        if (c1481690oYG.LIZJ == null) {
            c1481690oYG.LIZJ = new Object() { // from class: X.0nsQ
            };
        }
        if (c1481690oYG.LIZLLL == null) {
            c1481690oYG.LIZLLL = new Object() { // from class: X.0nrz
            };
        }
        diComponent = new C1455140nrR(c1481690oYG.LIZ, c1481690oYG.LIZIZ, c1481690oYG.LIZJ, c1481690oYG.LIZLLL);
    }

    public BrowserServiceImpl() {
        InterfaceC548550LWo<IStateObservingService> c548560LWp;
        Boolean _live_hybrid_use_monitor_sample_rate = LiveInitSettingKeys.get_LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE();
        Intrinsics.checkNotNullExpressionValue(_live_hybrid_use_monitor_sample_rate, "get_LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE(...)");
        this.isUseV2 = _live_hybrid_use_monitor_sample_rate.booleanValue();
        this.fixLandScale$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(42));
        C02T1.LIZ.put(InterfaceC1481650oYC.class, new InvocationHandler() { // from class: X.02OT
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dynamic proxy : ");
                sb.append(method.getName());
                sb.append(", args: ");
                sb.append(objArr);
                ALogger.w("Brick", StringBuilderCache.release(sb));
                Class<?> returnType = method.getReturnType();
                if (returnType != Boolean.TYPE && returnType != Boolean.class) {
                    if (returnType != Character.TYPE && returnType != Character.class) {
                        if (returnType != Byte.TYPE && returnType != Byte.class) {
                            if (returnType != Short.TYPE && returnType != Short.class) {
                                if (returnType != Integer.TYPE && returnType != Integer.class) {
                                    if (returnType != Long.TYPE && returnType != Long.class) {
                                        if (returnType != Float.TYPE && returnType != Float.class) {
                                            if (returnType != Double.TYPE && returnType != Double.class) {
                                                return null;
                                            }
                                            return C02OU.LIZ;
                                        }
                                        return C02OU.LIZIZ;
                                    }
                                    return 0L;
                                }
                                return 0;
                            }
                            return (short) 0;
                        }
                        return (byte) 0;
                    }
                    return (char) 0;
                }
                return Boolean.FALSE;
            }
        });
        ServiceManager.registerService(IExternalBrowserService.class, new ExternalBrowserService());
        C1455140nrR c1455140nrR = (C1455140nrR) diComponent;
        setPrefetchProcessor(c1455140nrR.LIZIZ.get());
        setJsBridgeService(c1455140nrR.LIZJ.get());
        setH5Service(c1455140nrR.LJ.get());
        setLynxService(c1455140nrR.LJFF.get());
        InterfaceC343270DRa<IStateObservingService> interfaceC343270DRa = c1455140nrR.LJIIIIZZ;
        if (interfaceC343270DRa instanceof InterfaceC548550LWo) {
            c548560LWp = (InterfaceC548550LWo) interfaceC343270DRa;
        } else {
            interfaceC343270DRa.getClass();
            c548560LWp = new C548560LWp(interfaceC343270DRa);
        }
        setStateObservingService(c548560LWp);
        getJsBridgeService().initPermissionCheck();
        if (this.isUseV2) {
            getH5Service().LIZIZ();
        } else {
            getH5Service().LIZ();
        }
        ServiceManager.registerService(IBrowserService.class, this);
        ServiceManager.registerService(IBaseBrowserService.class, this);
    }

    public final void setPrefetchProcessor(InterfaceC1481680oYF interfaceC1481680oYF) {
        this.prefetchProcessor = interfaceC1481680oYF;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public boolean enableDynamicWebOffline(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void prepareRemoteDebug(String str) {
        getLynxService().LJIIJJI();
    }

    public final void setH5Service(InterfaceC1481660oYD interfaceC1481660oYD) {
        Intrinsics.checkNotNullParameter(interfaceC1481660oYD, "<set-?>");
        this.h5Service = interfaceC1481660oYD;
    }

    public final void setJsBridgeService(InterfaceC1426560n7L interfaceC1426560n7L) {
        Intrinsics.checkNotNullParameter(interfaceC1426560n7L, "<set-?>");
        this.jsBridgeService = interfaceC1426560n7L;
    }

    public final void setLynxService(InterfaceC1481650oYC interfaceC1481650oYC) {
        Intrinsics.checkNotNullParameter(interfaceC1481650oYC, "<set-?>");
        this.lynxService = interfaceC1481650oYC;
    }

    public final void setStateObservingService(InterfaceC548550LWo<IStateObservingService> interfaceC548550LWo) {
        Intrinsics.checkNotNullParameter(interfaceC548550LWo, "<set-?>");
        this.stateObservingService = interfaceC548550LWo;
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public String appendCommonParams(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return getH5Service().appendCommonParams(url);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public InterfaceC1416290mqm createBrowserFragment(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return getH5Service().createBrowserFragment(bundle);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public InterfaceC1416290mqm createSimpleBrowserFragment(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return getH5Service().createSimpleBrowserFragment(bundle);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public String filterRequestUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return ApiHookImpl.LIZ(url);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public Map<String, Object> getCacheByScheme(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC1481680oYF interfaceC1481680oYF = this.prefetchProcessor;
        if (interfaceC1481680oYF != null) {
            return interfaceC1481680oYF.getCacheByScheme(url);
        }
        return null;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public JSONObject getCacheJsonByScheme(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC1481680oYF interfaceC1481680oYF = this.prefetchProcessor;
        if (interfaceC1481680oYF != null) {
            return interfaceC1481680oYF.getCacheJsonByScheme(url);
        }
        return null;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public InterfaceC1426180n6j getStorageProcessor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getJsBridgeService().getStorageProcessor(context);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void prefetch(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC1481680oYF interfaceC1481680oYF = this.prefetchProcessor;
        if (interfaceC1481680oYF != null) {
            interfaceC1481680oYF.prefetch(url);
        }
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public BaseStatefulMethod<?, ?> provideGetLiveNtpTimeMethod(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return getJsBridgeService().provideGetLiveNtpTimeMethod(dataCenter);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public BaseStatefulMethod<?, ?> provideRegisterMessageLatchMethod(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return getJsBridgeService().provideRegisterMessageLatchMethod(dataCenter);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public Map<String, BaseStatefulMethod.Provider> provideRegisterMessageMethodInFeed(MessageHub messageHub) {
        return getJsBridgeService().provideRegisterMessageMethodInFeed(messageHub);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public BaseStatefulMethod<?, ?> provideRegisterWRDSMethod(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return getJsBridgeService().provideRegisterWRDSMethod(dataCenter);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService, com.bytedance.android.live.browser.IBaseBrowserService
    public Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return getJsBridgeService().registerExternalMethodFactory(factory);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public Observable<C18485075s> registerJsEventSubscriber(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return getJsBridgeService().registerJsEventSubscriber(eventName);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public void tryInitEnvIfNeeded(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        getLynxService().tryInitEnvIfNeeded(context);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public void addXBridgeList(ArrayList<Class<? extends Object>> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "arrayList");
        Iterator<Class<? extends Object>> it = arrayList.iterator();
        while (it.hasNext()) {
            Class<? extends Object> next = it.next();
            ArrayList<Class<? extends Object>> arrayList2 = C1157604Xz.LIZ;
            if (!arrayList2.contains(next)) {
                arrayList2.add(next);
            }
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebDialogBuilder buildHostWebDialog(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        C1481640oYB c1481640oYB = new C1481640oYB(url);
        BaseHybridParamVo.HybridType hybridType = BaseHybridParamVo.HybridType.HOST_H5;
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        c1481640oYB.LJJIL = hybridType;
        return c1481640oYB;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebDialogBuilder buildWebDialog(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC1481680oYF interfaceC1481680oYF = this.prefetchProcessor;
        if (interfaceC1481680oYF != null) {
            interfaceC1481680oYF.prefetch(url);
        }
        C1481640oYB c1481640oYB = new C1481640oYB(url);
        BaseHybridParamVo.HybridType hybridType = BaseHybridParamVo.HybridType.H5;
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        c1481640oYB.LJJIL = hybridType;
        return c1481640oYB;
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public void dismissAllWebDialogs(Activity activity) {
        getH5Service().LJII();
        if (!C1155104Xa.LIZ.getValue().booleanValue()) {
            Annie.LIZ(activity);
        } else {
            Annie.LIZ(null);
        }
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public String getRenderUrlByH5Service(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (LIVE_LYNX_ADD_COMMON_PARAM.INSTANCE.getValue().booleanValue()) {
            return getH5Service().appendCommonParams(url);
        }
        return url;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public InterfaceC1428410nAK getStateByKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return getStateObservingService().get().u1().get(key);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public <T> void registerStaticState(Function1<? super DataCenter, ? extends AbstractC1428550nAY<? extends T>> stateCreation) {
        Intrinsics.checkNotNullParameter(stateCreation, "stateCreation");
        getStateObservingService().get().registerStaticState(stateCreation);
    }

    private final Uri addLiveUISpecification(Uri uri) {
        boolean z;
        if (PadConfigUtils.LIZJ() || FoldScreenUtils.LJFF()) {
            boolean z2 = true;
            if (uri.getQueryParameter("margin_bottom") == null) {
                z = true;
            } else {
                z = false;
            }
            if (uri.getQueryParameter("margin_right") != null) {
                z2 = false;
            }
            if (z || z2) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                if (z) {
                    builderBuildUpon.appendQueryParameter("margin_bottom", "20");
                }
                if (z2) {
                    builderBuildUpon.appendQueryParameter("margin_right", "20");
                }
                Uri uriBuild = builderBuildUpon.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                return uriBuild;
            }
            return uri;
        }
        return uri;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public String getWebOriginSchema(Intent intent) {
        BaseHybridParamVo commonHybridParam;
        String str;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            WebHybridParamVo webHybridParamVo = (WebHybridParamVo) extras.getParcelable("hybrid_web_vo");
            if (webHybridParamVo != null && (commonHybridParam = webHybridParamVo.getCommonHybridParam()) != null && (str = commonHybridParam.H) != null) {
                return str;
            }
            if (extras != null) {
                return extras.getString("url");
            }
        }
        return null;
    }

    private final boolean isShowAnimInLandscapeEnable(Uri uri) {
        InterfaceC1162204Zt<Room> room;
        String queryParameter = uri.getQueryParameter("gravity");
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            room.getValue();
        }
        if (C1646530sq8.LIZ.getValue().LJIILIIL()) {
            if (queryParameter == null) {
                return false;
            }
            if ((!Intrinsics.areEqual(queryParameter, "bottom") && !Intrinsics.areEqual(queryParameter, "right") && !Intrinsics.areEqual(queryParameter, "end")) || !OrientationUtils.LJIIL()) {
                return false;
            }
            return true;
        }
        return uri.getBooleanQueryParameter("use_anim_in_landscape", false);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public InterfaceC1416290mqm createAnnieFragmentProxy(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Parcelable commonHybridParam = null;
        try {
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sc.h.hyb33", "convertFullScreenVo", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            C937270aOA.LIZJ("HybridParamHelper", e);
        }
        if (bundle.get("hybrid_web_vo") == null) {
            C937270aOA.LIZLLL("tag_hybrid_parse", "HybridParamHelper->checkFullScreenVo: webHybridParamVo is null");
            WebHybridParamVo webHybridParamVoLJFF = C1481740oYL.LJFF(null, bundle, bundle.getString("url"));
            bundle.putParcelable("hybrid_web_vo", webHybridParamVoLJFF);
            if (webHybridParamVoLJFF != null) {
                commonHybridParam = webHybridParamVoLJFF.getCommonHybridParam();
            }
            bundle.putParcelable("hybrid_pop_vo", commonHybridParam);
        }
        return new C1407970mdM(bundle);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebDialogBuilder generateWebDialogBuilder(String scheme) {
        IWebDialogBuilder iWebDialogBuilderBuildWebDialog;
        IWebDialogBuilder gravity;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        try {
            Uri uri = Uri.parse(scheme);
            String host = uri.getHost();
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter == null) {
                return null;
            }
            if (Intrinsics.areEqual(host, "webcast_lynxview")) {
                iWebDialogBuilderBuildWebDialog = buildLynxDialog(queryParameter, uri.getQueryParameter("fallback_url"), null);
            } else {
                iWebDialogBuilderBuildWebDialog = buildWebDialog(queryParameter);
            }
            UriUtils.optString(uri, "type", "bottom");
            boolean z9 = false;
            if (Intrinsics.areEqual(UriUtils.optString(uri, "gravity", "bottom"), "bottom")) {
                iWebDialogBuilderBuildWebDialog.setRadius(UriUtils.optInteger(uri, "radius", 8), UriUtils.optInteger(uri, "radius", 8), 0, 0);
                gravity = iWebDialogBuilderBuildWebDialog.setGravity(80);
            } else {
                gravity = iWebDialogBuilderBuildWebDialog.setRadius(UriUtils.optInteger(uri, "radius", 8)).setGravity(17);
            }
            IWebDialogBuilder rateHeight = gravity.setHeight(UriUtils.optInteger(uri, "height", 400)).setWidth(UriUtils.optInteger(uri, "width", (int) C1621630sBy.LJJIJ(C1621630sBy.LJJI()))).setMargin(UriUtils.optInteger(uri, "margin", 0)).setHeightPercent(UriUtils.optInteger(uri, "height_percent", 0)).setWidthPercent(UriUtils.optInteger(uri, "width_percent", 0)).setRateHeight(UriUtils.optInteger(uri, "rate_height", -1));
            if (UriUtils.optInteger(uri, "pull_down_indicator_not_show", 1) == 1) {
                z = true;
            } else {
                z = false;
            }
            IWebDialogBuilder pullDownHeight = rateHeight.setPullDownIndicatorNotShow(z).setPullDownHeight(UriUtils.optInteger(uri, "pull_down_height", 0));
            if (UriUtils.optInteger(uri, "show_back", 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            IWebDialogBuilder showBack = pullDownHeight.setShowBack(z2);
            if (UriUtils.optInteger(uri, "show_close", 0) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            IWebDialogBuilder showClose = showBack.setShowClose(z3);
            if (UriUtils.optInteger(uri, "pull_down_close", 0) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            IWebDialogBuilder pullDownClose = showClose.setPullDownClose(z4);
            if (UriUtils.optInteger(uri, "landscape_custom_height", 0) == 1) {
                z5 = true;
            } else {
                z5 = false;
            }
            IWebDialogBuilder landScapeCustomHeight = pullDownClose.setLandScapeCustomHeight(z5);
            if (UriUtils.optInteger(uri, "landscape_custom_width", 0) == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            IWebDialogBuilder lynxThreadStrategy = landScapeCustomHeight.setLandScapeCustomWidth(z6).setLynxThreadStrategy(UriUtils.optInteger(uri, "lynx_thread", 0));
            if (UriUtils.optInteger(uri, "window_floating", 1) == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            IWebDialogBuilder windowFloating = lynxThreadStrategy.setWindowFloating(z7);
            if (UriUtils.optInteger(uri, "abandon_coordinate", 0) == 1) {
                z8 = true;
            } else {
                z8 = false;
            }
            IWebDialogBuilder abandonCoordinate = windowFloating.setAbandonCoordinate(z8);
            if (UriUtils.optInteger(uri, "enable_lynx_bg", 0) == 1) {
                z9 = true;
            }
            return abandonCoordinate.setEnableLynxBackground(z9).setOriginalScheme(scheme);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.bro7", "gewedibui", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.net.Uri] */
    public final Uri getFinalUri(Uri uri) {
        Uri uri2;
        boolean z;
        boolean z2;
        Uri finalUri;
        Intrinsics.checkNotNullParameter(uri, "uri");
        SettingKey<Boolean> settingKey = InterfaceC1429480nC3.LIZ;
        Boolean value = settingKey.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue() && settingKey.getValue().booleanValue()) {
            String strLIZIZ = ProfileManager.VERSION;
            try {
                uri2 = Uri.parse((String) ((HashMap) C1741206l5.LIZ).get(C1740906l2.LIZ(uri)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.deb.moc.pla20.pla91", "gmap3uri", "java/lang/Exception", ProfileManager.VERSION);
                uri2 = null;
            }
            if (uri2 != null) {
                try {
                    Uri.Builder builderBuildUpon = Uri.parse(uri.getQueryParameter("url")).buildUpon();
                    String scheme = uri2.getScheme();
                    boolean z3 = true;
                    if (scheme != null) {
                        if (scheme.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            builderBuildUpon.scheme(scheme);
                        }
                    }
                    String authority = uri2.getAuthority();
                    if (authority != null) {
                        if (authority.length() > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            builderBuildUpon.encodedAuthority(authority);
                        }
                    }
                    String path = uri2.getPath();
                    if (path != null) {
                        if (path.length() <= 0) {
                            z3 = false;
                        }
                        if (z3) {
                            builderBuildUpon.path(path);
                        }
                    }
                    String string = builderBuildUpon.build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    strLIZIZ = C1740906l2.LIZIZ(uri, string);
                    finalUri = strLIZIZ;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.deb.moc.map6", "gfin3uri", "java/lang/Exception", strLIZIZ);
                }
            } else {
                finalUri = uri;
            }
            Intrinsics.checkNotNullParameter(finalUri, "finalUri");
            if (C1742006lD.LIZ == null) {
                C1742006lD.LIZ = new LinkedHashMap();
            }
            Map<String, C1741906lC> map = C1742006lD.LIZ;
            if (map != null) {
                Uri uri3 = Uri.parse(uri.getQueryParameter("url"));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uri.getHost());
                sb.append('/');
                sb.append(uri.getPath());
                sb.append('-');
                sb.append(uri3.getScheme());
                sb.append("://");
                sb.append(uri3.getHost());
                sb.append(uri3.getPath());
                map.put(StringBuilderCache.release(sb), new C1741906lC(uri, finalUri));
            }
            PluginProperty<List<String>> pluginProperty = LivePluginProperties.LIVE_LYNX_PAGE_HISTORY;
            if (pluginProperty.LIZ().size() > 30) {
                List<String> listLIZ = pluginProperty.LIZ();
                listLIZ.removeAll(listLIZ.subList(listLIZ.size() / 2, listLIZ.size() - 1));
            }
            pluginProperty.LIZ().add(uri.toString());
            C289910BHu.LJ(pluginProperty, pluginProperty.LIZ());
            return finalUri;
        }
        return uri;
    }

    public final CommonLifecycle wrapCommonLifecycle(final CommonLifecycle commonLifecycle, final Function1<? super View, Unit> function1) {
        return new CommonLifecycle() { // from class: X.0q2N
            public long LIZ;
            public long LIZIZ;
            public String LIZJ;

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeGlobalPropsInitialize() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onBeforeGlobalPropsInitialize();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeInitialPropsInitialize() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onBeforeInitialPropsInitialize();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeJsbRegister() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onBeforeJsbRegister();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onCardLoadStart() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onCardLoadStart();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerInitEnd() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onContainerInitEnd();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerInitStart() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onContainerInitStart();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onEngineLoadEnd() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onEngineLoadEnd();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onEngineLoadStart() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onEngineLoadStart();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onGlobalPropsInitialized() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onGlobalPropsInitialized();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInitialPropsInitialized() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onInitialPropsInitialized();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onJsbRegistered() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onJsbRegistered();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLynxEnvInitialized() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onLynxEnvInitialized();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareComponentEnd() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onPrepareComponentEnd();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareComponentStart() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onPrepareComponentStart();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareInitDataEnd() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onPrepareInitDataEnd();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateStart() {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onPrepareTemplateStart();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeOpenContainer() {
                this.LIZ = SystemClock.uptimeMillis();
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onBeforeOpenContainer();
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onRelease() {
                IFloatWindowDegradeManager iFloatWindowDegradeManager;
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onRelease();
                }
                String strLIZ = LIZ(this.LIZJ);
                if ((!StringsKt__StringsKt.isBlank(strLIZ)) && (iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class)) != null) {
                    iFloatWindowDegradeManager.checkRecoverForHybrid(strLIZ, "life_release");
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeLynxEnvInitialize(boolean z) {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onBeforeLynxEnvInitialize(z);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateEnd(boolean z) {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onPrepareTemplateEnd(z);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInit(C1538300q1Z annieContext) {
                Intrinsics.checkNotNullParameter(annieContext, "annieContext");
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onInit(annieContext);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                Function1<View, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(view);
                }
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onLoadSuccess(view);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onBeforeCreateRenderData(View hybridView) {
                Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                this.LIZIZ = SystemClock.uptimeMillis();
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onBeforeCreateRenderData(hybridView);
                }
            }

            public static String LIZ(String str) {
                boolean z;
                Object objCreateFailure;
                if (str != null && str.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    try {
                        objCreateFailure = Uri.parse(str).getQueryParameter("url");
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.BrowserServiceImpl$wrapCommonLifecycle$1", "safeGetUrl", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    String str2 = (String) objCreateFailure;
                    if (str2 != null) {
                        return str2;
                    }
                }
                return "";
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadStart(View view, boolean z) {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onLoadStart(view, z);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareTemplateEnd(boolean z, String resFrom) {
                Intrinsics.checkNotNullParameter(resFrom, "resFrom");
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onPrepareTemplateEnd(z, resFrom);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInnerFallback(int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                InterfaceC1481650oYC lynxService = this.getLynxService();
                if (lynxService != null) {
                    lynxService.LJIIL(i, LIZ(this.LIZJ), errorMessage);
                }
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onInnerFallback(i, errorMessage);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onCreateRenderData(View hybridView, Set<String> stateKeys) throws JSONException {
                Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onCreateRenderData(hybridView, stateKeys);
                }
                this.prefetchMonitor(hybridView, stateKeys, SystemClock.uptimeMillis() - this.LIZ, SystemClock.uptimeMillis() - this.LIZIZ);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i, String errorMessage) {
                InterfaceC1481650oYC lynxService;
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                if (i != 100 && (lynxService = this.getLynxService()) != null) {
                    lynxService.LJIIL(i, LIZ(this.LIZJ), errorMessage);
                }
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    return commonLifecycle2.onFallback(i, errorMessage);
                }
                return false;
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onLoadFail(view, str, str2);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle
            public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    return commonLifecycle2.enableInvoke(str, jSONObject, str2);
                }
                return true;
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onContainerError(View view, int i, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onContainerError(view, i, errorMessage);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onAttachView(View view, IHybridComponent.HybridType hybridType, String str) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(hybridType, "hybridType");
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onAttachView(view, hybridType, str);
                }
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onPrepareInitDataStart(String scheme, String fallbackUrl, boolean z) {
                Intrinsics.checkNotNullParameter(scheme, "scheme");
                Intrinsics.checkNotNullParameter(fallbackUrl, "fallbackUrl");
                CommonLifecycle commonLifecycle2 = commonLifecycle;
                if (commonLifecycle2 != null) {
                    commonLifecycle2.onPrepareInitDataStart(scheme, fallbackUrl, z);
                }
                this.LIZJ = scheme;
            }
        };
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public Fragment createLynxFragment(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return createLynxFragment(context, bundle, null);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public <T> void sendEventToAllJsBridges(String event, T t2) {
        Intrinsics.checkNotNullParameter(event, "event");
        getJsBridgeService().sendEventToAllJsBridges(event, t2);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public String appendFeedCommonParams(String url, IRoom room) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(room, "room");
        return getH5Service().appendFeedCommonParams(url, room);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public IFullScreenWebPageBuilder buildFullScreenWebPage(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        C1617300s4z.LIZIZ();
        C1617300s4z.LIZ();
        C1487130oh2.LIZ("full_screen", null);
        return getH5Service().LJ(context, url);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public InterfaceC945780abt createJsBridgeManager(Activity activity, AbstractBridge bridgeImpl) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bridgeImpl, "bridgeImpl");
        return getJsBridgeService().createJsBridgeManager(activity, bridgeImpl);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebViewRecord createWebViewRecord(Activity activity, IBrowserService.PageFinishedListener pageFinishedListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return getH5Service().LJFF(activity);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void enqueueEvent(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        EventCenter.enqueueEvent(new Event(eventName, System.currentTimeMillis(), new DefaultXReadableMapImpl(params)));
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public <T> void registerOrNotifyState(AbstractC290090BIm<T> state, T t2) {
        Intrinsics.checkNotNullParameter(state, "state");
        getStateObservingService().get().v1(state, t2);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void updateAnnieSetting(Context context, JsonObject settings) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        ((InterfaceC937930aPE) AnnieEnv.LIZIZ(InterfaceC937930aPE.class)).LLIIIL(context, settings);
    }

    private final long getUriEncodedStartTimeOrCurrent(Uri uri, Bundle bundle) {
        String queryParameter = uri.getQueryParameter("open_time");
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(queryParameter)) {
            if (queryParameter == null) {
                return 0L;
            }
            return Long.parseLong(queryParameter);
        }
        long j = bundle.getLong("open_time");
        if (j <= 0) {
            return System.currentTimeMillis();
        }
        return j;
    }

    private final String uriAppendParams(Uri uri, HashMap<String, String> map) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        Set<String> setKeySet = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (String str : setKeySet) {
            builderBuildUpon.appendQueryParameter(str, map.get(str));
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public void useOldContainerSchemaMonitor(String url, String tag) throws JSONException {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Uri uri = Uri.parse(url);
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getHost());
        sb.append('/');
        sb.append(uri.getPath());
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, StringBuilderCache.release(sb));
        jSONObject.put("tag", tag);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("url", url);
        LiveTracingMonitor.LIZIZ("ttlive_hybrid_use_old_container", LiveTracingMonitor.EventModule.hybrid, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, "", jSONObject, null, jSONObject2);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void addPrefetchInfoToWeb(Intent intent, HashMap<String, String> fetchInfo) {
        BaseHybridParamVo commonHybridParam;
        String str;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(fetchInfo, "fetchInfo");
        Bundle extras = intent.getExtras();
        Parcelable commonHybridParam2 = null;
        Unit unit = null;
        if (extras != null) {
            WebHybridParamVo webHybridParamVo = (WebHybridParamVo) extras.getParcelable("hybrid_web_vo");
            if (webHybridParamVo != null) {
                BaseHybridParamVo commonHybridParam3 = webHybridParamVo.getCommonHybridParam();
                if (commonHybridParam3 != null) {
                    str = commonHybridParam3.H;
                } else {
                    str = null;
                }
                try {
                    Uri uri = Uri.parse(str);
                    BaseHybridParamVo commonHybridParam4 = webHybridParamVo.getCommonHybridParam();
                    if (commonHybridParam4 != null) {
                        Intrinsics.checkNotNull(uri);
                        commonHybridParam4.H = uriAppendParams(uri, fetchInfo);
                        unit = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.bro7", "apre3itwe", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                extras.putParcelable("hybrid_web_vo", webHybridParamVo);
            } else if (extras != null) {
                String string = extras.getString("url");
                if (string != null) {
                    WebHybridParamVo webHybridParamVoLJFF = C1481740oYL.LJFF(null, extras, string);
                    if (webHybridParamVoLJFF != null && (commonHybridParam = webHybridParamVoLJFF.getCommonHybridParam()) != null) {
                        Uri uriBuild = AnnieHelper.createH5SchemeBuilderByUrl(string).build();
                        Intrinsics.checkNotNull(uriBuild);
                        commonHybridParam.H = uriAppendParams(uriBuild, fetchInfo);
                    }
                    extras.putParcelable("hybrid_web_vo", webHybridParamVoLJFF);
                    if (webHybridParamVoLJFF != null) {
                        commonHybridParam2 = webHybridParamVoLJFF.getCommonHybridParam();
                    }
                    extras.putParcelable("hybrid_pop_vo", commonHybridParam2);
                }
            } else {
                return;
            }
            intent.putExtras(extras);
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebViewRecord createWebViewRecord(Activity activity, IBrowserService.PageFinishedListener pageFinishedListener, IBrowserService.PageErrorListener pageErrorListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return getH5Service().LJFF(activity);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return getHybridCard(context, uri, commonLifecycle, (Bundle) null);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return getHybridFragment(context, uri, commonLifecycle, null);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public Fragment createLynxFragment(Context context, Bundle bundle, C1486500og1 c1486500og1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return getLynxService().createLynxFragment(context, bundle);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public JSONObject readGeckoFile(String pageUrl, String channel, String configName) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(configName, "configName");
        return C1527080pjT.LIZJ(pageUrl, channel, configName);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public JSONObject readGeckoFromChannel(String pageUrl, String channel, String configName) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(configName, "configName");
        return C1527080pjT.LIZLLL(pageUrl, channel, configName);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return showHybridDialog(context, uri, commonLifecycle, null, null);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void stopLynxCast(HybridCard hybridCard, String canvasId, long j) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(hybridCard, "hybridCard");
        Intrinsics.checkNotNullParameter(canvasId, "canvasId");
        View hybridView = hybridCard.getHybridView();
        if ((hybridView instanceof LynxView) && (lynxView = (LynxView) hybridView) != null) {
            getLynxService().LJIJJ(canvasId, j, lynxView);
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebDialogBuilder buildLynxDialog(String url, String str, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (LIVE_LYNX_ADD_COMMON_PARAM.INSTANCE.getValue().booleanValue()) {
            url = getH5Service().appendCommonParams(url);
        }
        InterfaceC1481680oYF interfaceC1481680oYF = this.prefetchProcessor;
        if (interfaceC1481680oYF != null) {
            interfaceC1481680oYF.prefetch(url);
        }
        C1481640oYB c1481640oYB = new C1481640oYB(url, str, jSONObject);
        BaseHybridParamVo.HybridType hybridType = BaseHybridParamVo.HybridType.LYNX;
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        c1481640oYB.LJJIL = hybridType;
        return c1481640oYB;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public long readGeckoFileVersion(String pageUrl, String channel, String configName) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(configName, "configName");
        try {
            ResourceInfo resourceInfoLIZ = C1527080pjT.LIZ(pageUrl, channel, configName);
            if (resourceInfoLIZ != null) {
                return resourceInfoLIZ.getVersion();
            }
            return 0L;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.rea7", "reaconve", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return 0L;
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void openHybridUserProfilePage(Context context, String userId, Map<String, String> data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(data, "data");
        Bundle bundle = new Bundle();
        String value = new SSettingKey<String>() { // from class: X.0OoJ
        }.getValue();
        bundle.putBoolean("use_annie", true);
        String queryParameter = Uri.parse(value).getQueryParameter("url");
        String string = Uri.parse(queryParameter).buildUpon().appendQueryParameter("target_user_open_id", userId).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Intrinsics.checkNotNull(value);
        String strEncode = Uri.encode(queryParameter);
        Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
        String strEncode2 = Uri.encode(string);
        Intrinsics.checkNotNullExpressionValue(strEncode2, "encode(...)");
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(value, strEncode, strEncode2, false, 4, (Object) null);
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null) {
            liveService.handleSchema(context, Uri.parse(strReplace$default));
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public HybridDialog showHybridDialogByGenerate(Context context, String scheme, CommonLifecycle commonLifecycle) {
        Uri.Builder builderCreateH5SchemeBuilderByUrl;
        Uri.Builder builderAppendQueryParameter;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        try {
            Uri uri = Uri.parse(scheme);
            String host = uri.getHost();
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter == null) {
                return null;
            }
            if (Intrinsics.areEqual(host, "webcast_lynxview")) {
                builderCreateH5SchemeBuilderByUrl = AnnieHelper.createLynxSchemeBuilderByUrl(getRenderUrlByH5Service(queryParameter)).appendQueryParameter("fallback_url", uri.getQueryParameter("fallback_url"));
                Intrinsics.checkNotNull(builderCreateH5SchemeBuilderByUrl);
            } else {
                builderCreateH5SchemeBuilderByUrl = AnnieHelper.createH5SchemeBuilderByUrl(queryParameter);
            }
            String strOptString = UriUtils.optString(uri, "type", "");
            if (!Intrinsics.areEqual(strOptString, "")) {
                if (!Intrinsics.areEqual(strOptString, "popup")) {
                    return null;
                }
            } else {
                builderCreateH5SchemeBuilderByUrl = builderCreateH5SchemeBuilderByUrl.appendQueryParameter("type", "popup");
                Intrinsics.checkNotNullExpressionValue(builderCreateH5SchemeBuilderByUrl, "appendQueryParameter(...)");
            }
            String str9 = "0";
            try {
                if (Intrinsics.areEqual(UriUtils.optString(uri, "gravity", "bottom"), "bottom")) {
                    builderAppendQueryParameter = builderCreateH5SchemeBuilderByUrl.appendQueryParameter("radius_top_left", String.valueOf(UriUtils.optInteger(uri, "radius", 8))).appendQueryParameter("radius_top_right", String.valueOf(UriUtils.optInteger(uri, "radius", 8))).appendQueryParameter("radius_bottom_right", "0").appendQueryParameter("radius_bottom_left", "0").appendQueryParameter("gravity", "bottom");
                } else {
                    builderAppendQueryParameter = builderCreateH5SchemeBuilderByUrl.appendQueryParameter("radius", String.valueOf(UriUtils.optInteger(uri, "radius", 8))).appendQueryParameter("gravity", "center");
                }
                Intrinsics.checkNotNull(builderAppendQueryParameter);
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("type", strOptString).appendQueryParameter("height", String.valueOf(UriUtils.optInteger(uri, "height", 400))).appendQueryParameter("width", String.valueOf(UriUtils.optInteger(uri, "width", (int) C1621630sBy.LJJIJ(C1621630sBy.LJJI())))).appendQueryParameter("margin", String.valueOf(UriUtils.optInteger(uri, "margin", 0))).appendQueryParameter("height_percent", String.valueOf(UriUtils.optInteger(uri, "height_percent", 0))).appendQueryParameter("width_percent", String.valueOf(UriUtils.optInteger(uri, "width_percent", 0))).appendQueryParameter("rate_height", String.valueOf(UriUtils.optInteger(uri, "rate_height", -1)));
                if (UriUtils.optInteger(uri, "pull_down_indicator_not_show", 1) != 1) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("pull_down_indicator_not_show", str).appendQueryParameter("pull_down_height", String.valueOf(UriUtils.optInteger(uri, "pull_down_height", 0)));
                if (UriUtils.optInteger(uri, "show_back", 0) != 1) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("show_back", str2);
                if (UriUtils.optInteger(uri, "show_close", 0) != 1) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("show_close", str3);
                if (UriUtils.optInteger(uri, "pull_down_close", 0) != 1) {
                    str4 = "0";
                } else {
                    str4 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("pull_down_close", str4);
                if (UriUtils.optInteger(uri, "landscape_custom_height", 0) != 1) {
                    str5 = "0";
                } else {
                    str5 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("landscape_custom_height", str5);
                if (UriUtils.optInteger(uri, "landscape_custom_width", 0) != 1) {
                    str6 = "0";
                } else {
                    str6 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter8 = builderAppendQueryParameter7.appendQueryParameter("landscape_custom_width", str6).appendQueryParameter("lynx_thread", String.valueOf(UriUtils.optInteger(uri, "lynx_thread", 0)));
                if (UriUtils.optInteger(uri, "window_floating", 1) != 1) {
                    str7 = "0";
                } else {
                    str7 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter9 = builderAppendQueryParameter8.appendQueryParameter("window_floating", str7);
                if (UriUtils.optInteger(uri, "abandon_coordinate", 0) != 1) {
                    str8 = "0";
                } else {
                    str8 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter10 = builderAppendQueryParameter9.appendQueryParameter("abandon_coordinate", str8);
                if (UriUtils.optInteger(uri, "enable_lynx_bg", 0) == 1) {
                    str9 = ProfileManager.VERSION;
                }
                Uri uriBuild = builderAppendQueryParameter10.appendQueryParameter("enable_lynx_bg", str9).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                return showHybridDialog(context, uriBuild, commonLifecycle);
            } catch (Exception e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.bro7", "shydibge", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public void addHybridDebugTool(Context context, ViewGroup viewGroup, String url, boolean z) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(url, "url");
        getLynxService().LJIJ(viewGroup, url);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public HybridCard getHybridCard(Context context, Uri uri, int i, CommonLifecycle commonLifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Bundle bundle = new Bundle();
        bundle.putInt("preset_width_px", i);
        return getHybridCard(context, uri, commonLifecycle, bundle);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public HybridDialog showHybridDialogWithListener(Context context, Uri uri, CommonLifecycle commonLifecycle, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return showHybridDialog(context, uri, commonLifecycle, null, onDismissListener);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public IWebViewRecord createWebViewRecord(Activity activity, String url, IBrowserService.PageFinishedListener pageFinishedListener, IBrowserService.PageErrorListener pageErrorListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC1481680oYF interfaceC1481680oYF = this.prefetchProcessor;
        if (interfaceC1481680oYF != null) {
            interfaceC1481680oYF.prefetch(url);
        }
        return createWebViewRecord(activity, pageFinishedListener, pageErrorListener);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public boolean showLitePage(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle) {
        Boolean boolShowLitePage;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (ServiceManager.getService(IMiddleWareHostContext.class) == null && IConditionCallKt.enableLitePageLiveInitFix()) {
            return false;
        }
        AnnieNGInitHelper.LIZLLL(getJsBridgeService(), getLynxService(), getH5Service());
        IHostAction iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class);
        if (iHostAction == null || (boolShowLitePage = iHostAction.showLitePage(context, uri, commonLifecycle, bundle)) == null) {
            return false;
        }
        return boolShowLitePage.booleanValue();
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public HybridCard getHybridCard(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle) {
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri finalUri = getFinalUri(uri);
        C1617300s4z.LIZIZ();
        C1617300s4z.LIZ();
        C1487130oh2.LIZ("card", null);
        if (bundle != null) {
            bundle2 = new Bundle(bundle);
        } else {
            bundle2 = new Bundle();
        }
        bundle2.putLong("open_time", getUriEncodedStartTimeOrCurrent(uri, bundle2));
        AnnieNGInitHelper.LIZJ(getJsBridgeService(), getLynxService(), getH5Service());
        return Annie.LIZJ(context, finalUri, wrapCommonLifecycle$default(this, commonLifecycle, null, 2, null), bundle2);
    }

    public final void prefetchMonitor(View view, Set<String> stateKeys, long j, long j2) throws JSONException {
        Intrinsics.checkNotNullParameter(stateKeys, "stateKeys");
        if (!((InterfaceC1429160nBX) AnnieEnv.LIZIZ(InterfaceC1429160nBX.class)).LJI(view)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("state_keys", stateKeys.toString());
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("duration", j);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("duration", j2);
        getLynxService().LJIILJJIL().LIZ(view, "prefetch_to_render_monitor", "", jSONObject, jSONObject2, null, true);
        getLynxService().LJIILJJIL().LIZ(view, "create_initial_props_monitor", "", jSONObject, jSONObject3, null, true);
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public HybridFragment getHybridFragment(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri schemaRawUri = getFinalUri(uri);
        AnnieNGInitHelper.LIZJ(getJsBridgeService(), getLynxService(), getH5Service());
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putLong("open_time", getUriEncodedStartTimeOrCurrent(schemaRawUri, bundle));
        CommonLifecycle commonLifecycleWrapCommonLifecycle$default = wrapCommonLifecycle$default(this, commonLifecycle, null, 2, null);
        Intrinsics.checkNotNullParameter(schemaRawUri, "schemaRawUri");
        Annie.LIZ.getClass();
        Uri uriLJIILIIL = Annie.LJIILIIL(schemaRawUri);
        boolean zIsNewAnnie = AnnieBusinessUtil.isNewAnnie(context, uriLJIILIIL, BulletMixSwitch.ContainerType.FULLSCREEN);
        C1538790q2M c1538790q2M = new C1538790q2M(commonLifecycleWrapCommonLifecycle$default);
        try {
            if (!zIsNewAnnie) {
                objCreateFailure = Annie.LJI(context, uriLJIILIIL, c1538790q2M, bundle);
            } else {
                objCreateFailure = Annie.LJFF(context, uriLJIILIIL, c1538790q2M, bundle);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.ann5", "ghyfr", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return (HybridFragment) objCreateFailure;
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            try {
                Annie.LIZIZ(thM1869exceptionOrNullimpl, c1538790q2M);
                if (zIsNewAnnie) {
                    ((IAnnieBusinessLatchService) Annie.LJIIIZ(IAnnieBusinessLatchService.class, "host")).LJJJJZ(uriLJIILIIL);
                } else {
                    ((ILatchService) Annie.LJIIIZ(ILatchService.class, "host")).LJJZ(uriLJIILIIL);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.ann.ann5", "ghyfr", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            AnnieBusinessUtil annieBusinessUtil = AnnieBusinessUtil.INSTANCE;
            String message = thM1869exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "unknown";
            }
            annieBusinessUtil.getClass();
            AnnieBusinessUtil.LIZIZ("Fullscreen", zIsNewAnnie, message, uriLJIILIIL, thM1869exceptionOrNullimpl);
            return null;
        }
        AnnieBusinessUtil.INSTANCE.getClass();
        AnnieBusinessUtil.LIZIZ("Fullscreen", zIsNewAnnie, "hybridFragment is null", uriLJIILIIL, null);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommonLifecycle wrapCommonLifecycle$default(BrowserServiceImpl browserServiceImpl, CommonLifecycle commonLifecycle, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                function1 = null;
            }
            return browserServiceImpl.wrapCommonLifecycle(commonLifecycle, function1);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: wrapCommonLifecycle");
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public IOpenLynxComponent createOpenLynxComponent(Context context, int i, LynxThreadStrategy threadStrategy, C1486500og1 c1486500og1, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(threadStrategy, "threadStrategy");
        return getLynxService().LJIL(context, Integer.valueOf(i), threadStrategy, c1486500og1, str);
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public void reportLynxFetchJsbError(View lynxView, String url, String method, int i, String str) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        InterfaceC1481650oYC lynxService = getLynxService();
        if (lynxService != null) {
            lynxService.reportLynxFetchJsbError(lynxView, url, method, i, str);
        }
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public long startLynxCast(HybridCard hybridCard, String canvasId, Surface surface, int i, int i2) {
        LynxView lynxView;
        Intrinsics.checkNotNullParameter(hybridCard, "hybridCard");
        Intrinsics.checkNotNullParameter(canvasId, "canvasId");
        Intrinsics.checkNotNullParameter(surface, "surface");
        View hybridView = hybridCard.getHybridView();
        if ((hybridView instanceof LynxView) && (lynxView = (LynxView) hybridView) != null) {
            return getLynxService().LJIIZILJ(lynxView, canvasId, surface, i, i2);
        }
        return 0L;
    }

    /* JADX WARN: Type inference failed for: r10v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, androidx.fragment.app.Fragment, com.bytedance.android.annie.api.container.HybridDialog] */
    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public HybridDialog showHybridDialog(Context context, Uri uri, CommonLifecycle commonLifecycle, Bundle bundle, DialogInterface.OnDismissListener onDismissListener) {
        boolean z;
        Activity activityLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Uri uriAddLiveUISpecification = addLiveUISpecification(getFinalUri(uri));
        C1617300s4z.LIZIZ();
        C1617300s4z.LIZ();
        C1487130oh2.LIZ("dialog", null);
        AnnieNGInitHelper.LIZJ(getJsBridgeService(), getLynxService(), getH5Service());
        if (FoldScreenUtils.LJ() && (activityLIZ = C1295704vQ.LIZ(context)) != null && OrientationUtils.LJI(activityLIZ)) {
            z = true;
        } else {
            z = false;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = isShowAnimInLandscapeEnable(uri);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final boolean z2 = z;
        ?? LJIILJJIL = Annie.LJIILJJIL(context, uriAddLiveUISpecification, wrapCommonLifecycle(commonLifecycle, new Function1<View, Unit>() { // from class: com.bytedance.android.live.browser.BrowserServiceImpl.showHybridDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                int iRandom;
                int iLJIIJ;
                Dialog dialog;
                Integer numValueOf;
                int iIntValue;
                View view2 = view;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onloadSuccess, showAnimInLandscape=");
                sb.append(booleanRef.element);
                sb.append(",isFoldFullScreenLand=");
                sb.append(z2);
                ALogger.i("BrowserServiceImpl-showHybridDialog", StringBuilderCache.release(sb));
                if (this.getFixLandScale() && (booleanRef.element || z2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("HybridDialog[");
                    HybridDialog hybridDialog = objectRef2.element;
                    if (hybridDialog != null) {
                        iRandom = hybridDialog.hashCode();
                    } else {
                        iRandom = RangesKt___RangesKt.random(new IntRange(0, 100), Random.Default);
                    }
                    sb2.append(iRandom);
                    sb2.append(']');
                    String strRelease = StringBuilderCache.release(sb2);
                    if (view2 != null && (iIntValue = (numValueOf = Integer.valueOf(view2.getWidth())).intValue()) > 0 && iIntValue < ((int) ((C1621630sBy.LJJI() * 3.0f) / 4))) {
                        iLJIIJ = numValueOf.intValue();
                    } else {
                        iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(375);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onloadSuccess, view=");
                    sb3.append(view2);
                    sb3.append(",targetW=");
                    sb3.append(iLJIIJ);
                    sb3.append(",dialogKey=");
                    sb3.append(objectRef.element);
                    ALogger.i("BrowserServiceImpl-showHybridDialog", StringBuilderCache.release(sb3));
                    HybridDialog hybridDialog2 = objectRef2.element;
                    if (hybridDialog2 != null && (dialog = hybridDialog2.getDialog()) != null) {
                        Ref.ObjectRef<String> objectRef3 = objectRef;
                        MatchRoomLandScapeAnimUtil matchRoomLandScapeAnimUtil = MatchRoomLandScapeAnimUtil.LIZ;
                        String str = objectRef3.element;
                        if (str != null) {
                            strRelease = str;
                        }
                        Integer numValueOf2 = Integer.valueOf(iLJIIJ);
                        matchRoomLandScapeAnimUtil.getClass();
                        MatchRoomLandScapeAnimUtil.LJIJI(strRelease, dialog, numValueOf2);
                    }
                }
                return Unit.INSTANCE;
            }
        }), bundle);
        if (LJIILJJIL == 0) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HybridDialog[");
        sb.append(LJIILJJIL.hashCode());
        sb.append(']');
        ?? Release = StringBuilderCache.release(sb);
        objectRef2.element = LJIILJJIL;
        objectRef.element = Release;
        LJIILJJIL.registerActionListener(new BrowserServiceImpl$showHybridDialog$2$1(uriAddLiveUISpecification, LJIILJJIL, booleanRef, this, Release, onDismissListener, z2));
        return LJIILJJIL;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public InterfaceC1429450nC0 createLynxComponent(Activity activity, int i, String url, boolean z, LynxThreadStrategy threadStrategy, C1486500og1 c1486500og1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(threadStrategy, "threadStrategy");
        createLynxComponent(activity, i, url, threadStrategy, "", c1486500og1);
        return null;
    }

    @Override // com.bytedance.android.live.browser.IBrowserService
    public InterfaceC1429450nC0 createLynxComponent(Activity activity, int i, String url, LynxThreadStrategy threadStrategy, String oriScheme, C1486500og1 c1486500og1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(threadStrategy, "threadStrategy");
        Intrinsics.checkNotNullParameter(oriScheme, "oriScheme");
        getLynxService().LJIILIIL(activity, url, threadStrategy, oriScheme);
        return null;
    }

    @Override // com.bytedance.android.live.browser.IBaseBrowserService
    public void reportCustomV2(View view, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, int i) {
        getLynxService().LJIILJJIL().LIZIZ(view, str, str2, jSONObject, jSONObject2, jSONObject3, jSONObject4, i);
    }
}
