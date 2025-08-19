package com.bytedance.android.live.browser.jsbridge;

import X.AbstractC1419370mvk;
import X.C1157504Xy;
import X.C1157604Xz;
import X.C1409310mfW;
import X.C1409320mfX;
import X.C1410900mi5;
import X.C1412930mlM;
import X.C1416970mrs;
import X.C1416980mrt;
import X.C1416990mru;
import X.C1417020mrx;
import X.C1417040mrz;
import X.C1418420muD;
import X.C1425430n5W;
import X.C1425440n5X;
import X.C1425590n5m;
import X.C1426120n6d;
import X.C1426200n6l;
import X.C1426240n6p;
import X.C1426880n7r;
import X.C1427030n86;
import X.C1428430nAM;
import X.C1428440nAN;
import X.C1428600nAd;
import X.C1428820nAz;
import X.C1430620nDt;
import X.C1430630nDu;
import X.C1449680nid;
import X.C1451890nmC;
import X.C1455410nrs;
import X.C1457160nuh;
import X.C1457230nuo;
import X.C1459290ny8;
import X.C1480070oVe;
import X.C1481120oXL;
import X.C1713206gZ;
import X.C1782106rg;
import X.C18485075s;
import X.C269480AaV;
import X.C297240BeB;
import X.C297700Bev;
import X.C461750Hww;
import X.C670680QCh;
import X.C785650Ul6;
import X.C921760Zz9;
import X.C945250ab2;
import X.InterfaceC1409360mfb;
import X.InterfaceC1413200mln;
import X.InterfaceC1416960mrr;
import X.InterfaceC1421220myj;
import X.InterfaceC1421980mzx;
import X.InterfaceC1426180n6j;
import X.InterfaceC1426230n6o;
import X.InterfaceC1426920n7v;
import X.InterfaceC1429040nBL;
import X.InterfaceC945780abt;
import Y.AActionS113S1100000_14;
import Y.AActionS204S0300000_30;
import Y.AActionS414S0200000_30;
import Y.AOSubscribeS87S1100000_22;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.data.subscribe.GsonUtil;
import com.bytedance.android.annie.api.data.subscribe.IDataProvider;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.service.bridge.JSBridgeService;
import com.bytedance.android.annie.xbridge.mix.XBridgeMixManager;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.browser.api.UploadApi;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.base.LiveAnchorContractAVRecordResultModel;
import com.bytedance.android.live.browser.jsbridge.newmethods.AlertMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.GetVisualEventTrackingSettingsMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.MeasureTextMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.OpenLiveEffectPanelMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.OpenVerifyMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.RegisterMessageLatchMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.RegisterMessageMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ShowPaidLiveTicketEditPageMethod;
import com.bytedance.android.live.browser.jsbridge.newmethods.ShowStikerMethod;
import com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl;
import com.bytedance.android.live.browser.jsbridge.state.StateObserver;
import com.bytedance.android.live.browser.jsbridge.state.annieStatic.CacheStatus;
import com.bytedance.android.live.browser.jsbridge.state.annieStatic.IllegalKeyException;
import com.bytedance.android.live.browser.jsbridge.state.annieStatic.QueryFailedException;
import com.bytedance.android.live.browser.jsbridge.upload.CropAndUploadEmojiMethod;
import com.bytedance.android.live.browser.jsbridge.widget.BridgeSupportWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.config.LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.IBarrageService;
import com.bytedance.android.livesdk.interactivity.api.IImageRecognitionService;
import com.bytedance.android.livesdk.interactivity.api.IVirtualInteractService;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveShareLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.MessageHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.bytedance.ies.xbridge.XBridge;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XBridgeRegister;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.api.IContainerIDProvider;
import com.bytedance.ies.xbridge.api.INameSpaceProvider;
import com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod;
import com.bytedance.ies.xbridge.event.bridge.XPublishEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XSubscribeEventMethod;
import com.bytedance.ies.xbridge.event.bridge.XUnsubscribeEventMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class JsBridgeAssistService implements IJsBridgeAssistService {
    public final Collection<JsBridgeManager> managerCollection = new CopyOnWriteArraySet();
    public final Collection<AbstractC1419370mvk> mFactoryCollection = new CopyOnWriteArraySet();
    public final Lazy kv$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(253));
    public final Lazy jsbridgemoduleService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(252));
    public final Collection<BaseJSBridgeMethodFactory> mAnnieFactoryCollection = new CopyOnWriteArraySet();
    public final Lazy safeHostList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(254));

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public void initPermissionCheck() {
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public void registerMatchShareMethods() {
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public void registerState() {
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public Collection<AbstractC1419370mvk> getFactoryCollection() {
        return this.mFactoryCollection;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public <T extends LiveRecyclableWidget> Class<T> provideBridgeSupportWidgetClass() {
        return BridgeSupportWidget.class;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public void registerPayBaseMethod() {
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public INetworkExecutor newPrefetchNetworkExecutor() {
        return new PrefetchNetworkExecutorImpl();
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public List<Class<? extends Object>> provideStorageMethods() {
        return new ArrayList();
    }

    private final IJsBridgeModuleService getJsbridgemoduleService() {
        return (IJsBridgeModuleService) this.jsbridgemoduleService$delegate.getValue();
    }

    public final InterfaceC1416960mrr getKv() {
        return (InterfaceC1416960mrr) this.kv$delegate.getValue();
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public List<String> getSafeHostList() {
        return (List) this.safeHostList$delegate.getValue();
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public void initTTLiveSdkJsb() {
        if (!C1426120n6d.LIZ.compareAndSet(false, true) && IConditionCallKt.enableAnnieXLiveMethodFactoryMapFix()) {
            return;
        }
        JSBridgeService.INSTANCE.registerExternalMethodFactory(new BaseJSBridgeMethodFactory() { // from class: X.0mtS
            public final String LIZ = "AnnieJsbRegister";

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final String getBusinessType() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatefulMethod.Provider> provideStatefulSpecifiedMethods(final IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.mapOf(TuplesKt.to("shareViewToPanel", new BaseStatefulMethod.Provider() { // from class: X.0mtT
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1617790s5m(manager);
                    }
                }), TuplesKt.to("shareTicket", new BaseStatefulMethod.Provider() { // from class: X.0mgD
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1409700mg9();
                    }
                }), TuplesKt.to("shareImageUrlToPanel", new BaseStatefulMethod.Provider() { // from class: X.0mtU
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1484710od8();
                    }
                }), TuplesKt.to("openMultiPosterSharePanel", new BaseStatefulMethod.Provider() { // from class: X.0mhG
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1410360mhD();
                    }
                }));
            }
        });
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public void registerDataShare() {
        C1428430nAM.LIZ.LIZJ(new C1428600nAd(0)).subscribe();
        C1428430nAM.LIZIZ(new IDataProvider<JsonObject>() { // from class: X.0nAQ
            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZ(String str) {
                return IDataProvider.CC.$default$getValueByKey(this, str);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ IDataProvider<JsonObject> LJFF() {
                return IDataProvider.CC.$default$toFrozenState(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ char LJI() {
                return IDataProvider.CC.$default$split(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement getValueByKey(String str, String str2) {
                return IDataProvider.CC.$default$getValueByKey(this, str, str2);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final String key() {
                return IStateObservingService.StaticState.Log.LIZIZ.getKeyString();
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final JsonObject LIZJ() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JsonObject jsonObject = new JsonObject();
                C2359291HGy.LIZLLL().getFilter(C274780Aj3.class).filter(linkedHashMap);
                C2359291HGy.LIZLLL().getFilter(Room.class).filter(linkedHashMap);
                C2359291HGy.LIZLLL().getFilter(LiveShareLog.class).filter(linkedHashMap);
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry.getValue() != null) {
                        jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                return jsonObject;
            }
        });
        C1428430nAM.LIZIZ(new IDataProvider<JsonObject>() { // from class: X.0nAP
            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZ(String str) {
                return IDataProvider.CC.$default$getValueByKey(this, str);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ IDataProvider<JsonObject> LJFF() {
                return IDataProvider.CC.$default$toFrozenState(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ char LJI() {
                return IDataProvider.CC.$default$split(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement getValueByKey(String str, String str2) {
                return IDataProvider.CC.$default$getValueByKey(this, str, str2);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final String key() {
                return IStateObservingService.StaticState.AdLog.LIZIZ.getKeyString();
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final JsonObject LIZJ() {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                JsonObject jsonObject = new JsonObject();
                C2359291HGy.LIZLLL().getFilter(LiveAdLog.class).filter(linkedHashMap, LiveAdLog.inst());
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry.getValue() != null) {
                        jsonObject.addProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                return jsonObject;
            }
        });
        C1428430nAM.LIZIZ(new IDataProvider<JsonObject>() { // from class: X.0nB7
            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZ(String str) {
                return IDataProvider.CC.$default$getValueByKey(this, str);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ IDataProvider<JsonObject> LJFF() {
                return IDataProvider.CC.$default$toFrozenState(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ char LJI() {
                return IDataProvider.CC.$default$split(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement getValueByKey(String str, String str2) {
                return IDataProvider.CC.$default$getValueByKey(this, str, str2);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final String key() {
                return IStateObservingService.StaticState.Game.LIZIZ.getKeyString();
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final JsonObject LIZJ() {
                InterfaceC1162704Zy<C1464280o6B> interfaceC1162704ZyJl1;
                C1464280o6B value;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("is_gaming", Integer.valueOf(((IMiddlewareBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).isPlayingGame() ? 1 : 0));
                C1929207aJ c1929207aJ = (C1929207aJ) C183P.LJ(C1929207aJ.class, "InteractGameContext");
                if (c1929207aJ != null && (interfaceC1162704ZyJl1 = c1929207aJ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
                    jsonObject.addProperty("game_id", String.valueOf(value.LJIILL()));
                    jsonObject.addProperty("game_name", String.valueOf(value.LJIILLIIL()));
                }
                return jsonObject;
            }
        });
        C1428430nAM.LIZIZ(new C1428440nAN());
        if (Intrinsics.areEqual(C785650Ul6.LIZ.getValue().LIZIZ(), Boolean.TRUE)) {
            C1428430nAM.LIZIZ(new IDataProvider<JsonObject>() { // from class: X.0nB6
                public static final Set<String> c = SetsKt__SetsKt.setOf((Object[]) new String[]{"user_id", "room_id", "anchor_id"});
                public String a = "";
                public long b;

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final /* synthetic */ JsonElement LIZ(String str) {
                    return IDataProvider.CC.$default$getValueByKey(this, str);
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
                    return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final /* bridge */ /* synthetic */ JsonObject LIZJ() {
                    return null;
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
                    return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final IDataProvider<JsonObject> LJFF() {
                    return this;
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final char LJI() {
                    return ':';
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final String key() {
                    return IStateObservingService.StaticState.Cache.INSTANCE.getKeyString();
                }

                public final JsonElement LJIIIIZZ(String str) {
                    ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                    CacheStatus cacheStatus = CacheStatus.HIT_CACHE;
                    iLiveLoggerLIZLLL.sendLog("livesdk_rd_cache_stat", MapsKt__MapsKt.mapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.valueOf(this.a)), TuplesKt.to("status_code", String.valueOf(cacheStatus.getCode())), TuplesKt.to("cost_time", String.valueOf(System.currentTimeMillis() - this.b))), new Object[0]);
                    return GsonUtil.LIZ.toJsonTree(new C1429130nBU(str, cacheStatus.getCode(), System.currentTimeMillis() - this.b, null));
                }

                public final JsonElement LJII(CacheStatus cacheStatus, String str) {
                    C2359291HGy.LIZLLL().sendLog("livesdk_rd_cache_stat", MapsKt__MapsKt.mapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.valueOf(this.a)), TuplesKt.to("status_code", String.valueOf(cacheStatus.getCode())), TuplesKt.to("cost_time", String.valueOf(System.currentTimeMillis() - this.b))), new Object[0]);
                    return GsonUtil.LIZ.toJsonTree(new C1429130nBU(null, cacheStatus.getCode(), System.currentTimeMillis() - this.b, str));
                }

                /* JADX WARN: Code restructure failed: missing block: B:25:0x0067, code lost:
                
                    if (r4 != null) goto L26;
                 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static java.lang.String LJIIIZ(java.lang.String r4, X.C07Y1 r5) {
                    /*
                        java.lang.String r0 = "{"
                        r3 = 0
                        r2 = 2
                        r1 = 0
                        boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r0, r3, r2, r1)
                        if (r0 == 0) goto L69
                        java.lang.String r0 = "}"
                        boolean r0 = kotlin.text.StringsKt.endsWith$default(r4, r0, r3, r2, r1)
                        if (r0 == 0) goto Lb0
                        int r1 = r4.length()
                        r0 = 1
                        int r1 = r1 - r0
                        java.lang.String r3 = r4.substring(r0, r1)
                        java.lang.String r0 = "substring(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
                        java.lang.String r4 = r5.LIZ(r3)
                        if (r4 == 0) goto L2e
                        boolean r0 = kotlin.text.StringsKt.isBlank(r4)
                        if (r0 == 0) goto L69
                    L2e:
                        java.util.Set<java.lang.String> r0 = X.C1428890nB6.c
                        boolean r0 = r0.contains(r3)
                        java.lang.String r1 = "get query failed"
                        if (r0 == 0) goto Laa
                        int r2 = r3.hashCode()
                        r0 = -147132913(0xfffffffff73aee0f, float:-3.791389E33)
                        if (r2 == r0) goto L87
                        r0 = -41830683(0xfffffffffd81b6e5, float:-2.1552507E37)
                        if (r2 == r0) goto L6a
                        r0 = 1379892991(0x523f7eff, float:2.05617349E11)
                        if (r2 != r0) goto La4
                        java.lang.String r0 = "room_id"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto La4
                        java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                        com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = (com.bytedance.android.livesdkapi.depend.live.ILiveRoomService) r0
                        if (r0 == 0) goto La4
                        com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.getCurrentRoomFromRoomContext()
                        if (r0 == 0) goto La4
                        java.lang.String r4 = r0.getIdStr()
                    L67:
                        if (r4 == 0) goto La4
                    L69:
                        return r4
                    L6a:
                        java.lang.String r0 = "anchor_id"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto La4
                        java.lang.Class<com.bytedance.android.live.room.IRoomService> r0 = com.bytedance.android.live.room.IRoomService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                        com.bytedance.android.livesdkapi.depend.live.ILiveRoomService r0 = (com.bytedance.android.livesdkapi.depend.live.ILiveRoomService) r0
                        if (r0 == 0) goto La4
                        com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r0.getCurrentRoomFromRoomContext()
                        if (r0 == 0) goto La4
                        java.lang.String r4 = r0.getOwnerUserIdString()
                        goto L67
                    L87:
                        java.lang.String r0 = "user_id"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto La4
                        java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
                        com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                        com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
                        if (r0 == 0) goto La4
                        X.0oe3 r0 = r0.user()
                        if (r0 == 0) goto La4
                        java.lang.String r4 = r0.getCurrentUserIdStr()
                        goto L67
                    La4:
                        com.bytedance.android.live.browser.jsbridge.state.annieStatic.QueryFailedException r0 = new com.bytedance.android.live.browser.jsbridge.state.annieStatic.QueryFailedException
                        r0.<init>(r1)
                        throw r0
                    Laa:
                        com.bytedance.android.live.browser.jsbridge.state.annieStatic.QueryFailedException r0 = new com.bytedance.android.live.browser.jsbridge.state.annieStatic.QueryFailedException
                        r0.<init>(r1)
                        throw r0
                    Lb0:
                        com.bytedance.android.live.browser.jsbridge.state.annieStatic.IllegalKeyException r2 = new com.bytedance.android.live.browser.jsbridge.state.annieStatic.IllegalKeyException
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "illegal key "
                        r1.append(r0)
                        r1.append(r4)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        r2.<init>(r0)
                        throw r2
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1428890nB6.LJIIIZ(java.lang.String, X.07Y1):java.lang.String");
                }

                @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
                public final JsonElement getValueByKey(String key, String url) {
                    Object objCreateFailure;
                    Intrinsics.checkNotNullParameter(key, "key");
                    Intrinsics.checkNotNullParameter(url, "url");
                    try {
                        this.b = System.currentTimeMillis();
                        C07Y1 c07y1 = new C07Y1(url);
                        this.a = c07y1.LIZJ().getPath();
                        List<String> listLIZ = C785650Ul6.LIZ.getValue().LIZ();
                        if (listLIZ != null && CollectionsKt___CollectionsKt.indexOf((List<? extends String>) listLIZ, this.a) >= 0) {
                            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) key, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                            Iterator it = listSplit$default.iterator();
                            while (it.hasNext()) {
                                arrayList.add(LJIIIZ((String) it.next(), c07y1));
                            }
                            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SERVER, null, null, 0, null, null, 62, null);
                            Pair pairLIZ = C1477170oQy.LIZ(strJoinToString$default);
                            boolean zBooleanValue = ((Boolean) pairLIZ.getFirst()).booleanValue();
                            String str = (String) pairLIZ.getSecond();
                            if (str == null) {
                                if (zBooleanValue) {
                                    CacheStatus cacheStatus = CacheStatus.MISS_CACHE;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("fail to find ");
                                    sb.append(strJoinToString$default);
                                    return LJII(cacheStatus, StringBuilderCache.release(sb));
                                }
                                CacheStatus cacheStatus2 = CacheStatus.INVALID_CACHE;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("cache invalid ");
                                sb2.append(strJoinToString$default);
                                return LJII(cacheStatus2, StringBuilderCache.release(sb2));
                            }
                            if (str.length() == 0) {
                                CacheStatus cacheStatus3 = CacheStatus.MISS_CACHE;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("fail to find ");
                                sb3.append(strJoinToString$default);
                                return LJII(cacheStatus3, StringBuilderCache.release(sb3));
                            }
                            objCreateFailure = LJIIIIZZ(str);
                        } else {
                            objCreateFailure = LJII(CacheStatus.NOT_IN_ALLOW_LIST, "not in white list");
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.sta3.ann28.cac22", "gvabk", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        if ((thM1869exceptionOrNullimpl instanceof IllegalKeyException) || (thM1869exceptionOrNullimpl instanceof QueryFailedException)) {
                            objCreateFailure = LJII(CacheStatus.ILLEGAL_KEY, thM1869exceptionOrNullimpl.getMessage());
                        } else {
                            objCreateFailure = LJII(CacheStatus.OTHER_ERROR, thM1869exceptionOrNullimpl.getMessage());
                        }
                    }
                    return (JsonElement) objCreateFailure;
                }
            });
        }
        C1428430nAM.LIZIZ(new IDataProvider<JsonObject>() { // from class: X.0nAr
            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* bridge */ /* synthetic */ JsonObject LIZJ() {
                return null;
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final IDataProvider<JsonObject> LJFF() {
                return this;
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ char LJI() {
                return IDataProvider.CC.$default$split(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final String key() {
                return IStateObservingService.StaticState.Storage.LIZIZ.getKeyString();
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final JsonElement LIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                if (!TextUtils.isEmpty(key)) {
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C1621630sBy.LJI(), "js_kv_methods_20191113", 0);
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty(key, sharedPreferences.getString(key, ""));
                    return jsonObject;
                }
                return IDataProvider.CC.$default$getValueByKey(this, key);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final JsonElement getValueByKey(String key, String url) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(url, "url");
                return LIZ(key);
            }
        });
        C1428430nAM.LIZIZ(new IDataProvider<JsonObject>() { // from class: X.0nAt
            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZIZ(String str, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, str, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* bridge */ /* synthetic */ JsonObject LIZJ() {
                return null;
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement LIZLLL(List list, JsonElement jsonElement) {
                return IDataProvider.CC.$default$getValueByKeyParam(this, list, jsonElement);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ IDataProvider<JsonObject> LJFF() {
                return IDataProvider.CC.$default$toFrozenState(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ char LJI() {
                return IDataProvider.CC.$default$split(this);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final /* synthetic */ JsonElement getValueByKey(String str, String str2) {
                return IDataProvider.CC.$default$getValueByKey(this, str, str2);
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final String key() {
                return IStateObservingService.StaticState.Prefetch.LIZIZ.getKeyString();
            }

            @Override // com.bytedance.android.annie.api.data.subscribe.IDataProvider
            public final JsonElement LIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                try {
                    JsonElement jsonElement = C0E5W.LIZLLL.parse(String.valueOf(((InterfaceC712802jb) Annie.LJIIIZ(InterfaceC712802jb.class, "webcast")).getCacheJsonByScheme(key)));
                    Intrinsics.checkNotNullExpressionValue(jsonElement, "parse(...)");
                    return jsonElement;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.sta3.ann28.pre107", "gvabk", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    JsonNull INSTANCE = JsonNull.INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
                    return INSTANCE;
                }
            }
        });
        C1428430nAM.LIZIZ(new C1428820nAz());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public Map<String, Class<? extends XBridgeMethod>> getMethodList() {
        ?? EmptyMap;
        ?? EmptyMap2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (new SSettingKey<Boolean>() { // from class: X.0Onc
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                XBridge xBridge = XBridge.INSTANCE;
                XBridgePlatformType xBridgePlatformType = XBridgePlatformType.LYNX;
                Map<String, Class<? extends XBridgeMethod>> standardMethodList = xBridge.getStandardMethodList(xBridgePlatformType, "DEFAULT");
                if (standardMethodList == null) {
                    standardMethodList = MapsKt__MapsKt.emptyMap();
                }
                Map<String, Class<? extends XBridgeMethod>> methodList = xBridge.getMethodList(xBridgePlatformType, "DEFAULT");
                if (methodList != null) {
                    EmptyMap2 = new LinkedHashMap();
                    for (Map.Entry<String, Class<? extends XBridgeMethod>> entry : methodList.entrySet()) {
                        if (StringsKt__StringsJVMKt.startsWith$default(entry.getKey(), "ttcjpay.", false, 2, null)) {
                            EmptyMap2.put(entry.getKey(), entry.getValue());
                        }
                    }
                } else {
                    EmptyMap2 = MapsKt__MapsKt.emptyMap();
                }
                EmptyMap = MapsKt__MapsKt.plus(standardMethodList, (Map) EmptyMap2);
            } else {
                Map<String, Class<? extends XBridgeMethod>> standardMethodList2 = XBridge.INSTANCE.getStandardMethodList(XBridgePlatformType.LYNX, "DEFAULT");
                EmptyMap = standardMethodList2;
                if (standardMethodList2 == null) {
                    EmptyMap = MapsKt__MapsKt.emptyMap();
                }
            }
            callResult.value = EmptyMap;
        }
        return (Map) callScope.getCallResult().value;
    }

    private final BaseJSBridgeMethodFactory getCompatAnnieMethodRegister(final AbstractC1419370mvk abstractC1419370mvk) {
        return new BaseJSBridgeMethodFactory() { // from class: X.0mvj
            public final String LIZ = "JsBridgeAssistService";

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final String getBusinessType() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, IJavaMethod> provideLegacyCacheableMethods() {
                return abstractC1419370mvk.LIZ();
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatefulMethod.Provider> provideStatefulCacheableMethods() {
                return abstractC1419370mvk.LIZLLL();
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatelessMethod<?, ?>> provideStatelessCacheableMethods() {
                return abstractC1419370mvk.LJI();
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, IJavaMethod> provideLegacyMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return abstractC1419370mvk.LIZIZ(new C1418900muz(manager));
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, IJavaMethod> provideLegacySpecifiedMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return abstractC1419370mvk.LIZJ(new C1418900muz(manager));
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatefulMethod.Provider> provideStatefulMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return abstractC1419370mvk.LJ(new C1418900muz(manager));
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatefulMethod.Provider> provideStatefulSpecifiedMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return abstractC1419370mvk.LJFF(new C1418900muz(manager));
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatelessMethod<?, ?>> provideStatelessMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return abstractC1419370mvk.LJII(new C1418900muz(manager));
            }

            @Override // com.bytedance.android.annie.api.bridge.BaseJSBridgeMethodFactory
            public final Map<String, BaseStatelessMethod<?, ?>> provideStatelessSpecifiedMethods(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return abstractC1419370mvk.LJIIIIZZ(new C1418900muz(manager));
            }
        };
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public InterfaceC1426180n6j getStorageProcessor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new InterfaceC1426180n6j() { // from class: X.0n6c
        };
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public BaseStatefulMethod<?, ?> provideClipMethod(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new C1449680nid(view);
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public BaseStatefulMethod<?, ?> provideRegisterMessageLatchMethod(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new RegisterMessageLatchMethod(dataCenter, null);
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public BaseStatefulMethod<?, ?> provideRegisterWRDSMethod(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new C670680QCh(dataCenter);
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public Map<String, BaseStatefulMethod.Provider> provideRegisterMessageMethodInFeed(final MessageHub messageHub) {
        HashMap map = new HashMap();
        map.put("registerMessageLatch", new BaseStatefulMethod.Provider() { // from class: X.0QFV
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new RegisterMessageLatchMethod(null, messageHub);
            }
        });
        map.put("registerMessage", new BaseStatefulMethod.Provider() { // from class: X.0QCZ
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new RegisterMessageMethod(null, messageHub);
            }
        });
        return map;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public Observable<Unit> registerAnnieFactory(BaseJSBridgeMethodFactory annieFactory) {
        Intrinsics.checkNotNullParameter(annieFactory, "annieFactory");
        if (this.mAnnieFactoryCollection.add(annieFactory)) {
            ((InterfaceC1421980mzx) AnnieEnv.LIZIZ(InterfaceC1421980mzx.class)).registerExternalMethodFactory(annieFactory);
            Observable<Unit> observableDoOnDispose = Observable.create(new ObservableOnSubscribe() { // from class: X.023l
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Unit> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }
            }).doOnDispose(new AActionS414S0200000_30(annieFactory, this, 1));
            Intrinsics.checkNotNull(observableDoOnDispose);
            return observableDoOnDispose;
        }
        Observable<Unit> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023m
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        Intrinsics.checkNotNull(observableCreate);
        return observableCreate;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public Observable<C18485075s> registerJsEventSubscriber(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Observable<C18485075s> observableDoOnDispose = Observable.create(new AOSubscribeS87S1100000_22(objectRef, eventName, 2)).doOnDispose(new AActionS113S1100000_14(objectRef, eventName, 1));
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public Map<String, FragmentStateFulProvider<? extends BaseStatefulMethod<?, ?>>> provideStateFulFragmentMethods(final Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return MapsKt__MapsKt.mapOf(TuplesKt.to("uploadPhoto", new FragmentStateFulProvider<C945250ab2>() { // from class: X.0ab6
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
            public final BaseStatefulMethod<?, ?> provideRealMethod() {
                return new C945250ab2(fragment);
            }

            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
            public final void onActivityResult(int i, int i2, Intent intent) {
                C945250ab2 mRealMethod = getMRealMethod();
                if (mRealMethod != null && mRealMethod.a != null) {
                    if (LIVE_IMAGE_PICKER_PERMISSION_CHECK_ENABLE.INSTANCE.getValue().booleanValue()) {
                        ((C1480900oWz) mRealMethod.a).LJIILJJIL(i, i2, intent);
                    } else {
                        ((C1480900oWz) mRealMethod.a).LJIILIIL(i, i2, intent);
                    }
                }
            }
        }), TuplesKt.to("uploadPicture", new FragmentStateFulProvider<C1459290ny8>() { // from class: X.0n5T
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
            public final BaseStatefulMethod<?, ?> provideRealMethod() {
                return new C1459290ny8(fragment);
            }

            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
            public final void onActivityResult(int i, int i2, Intent intent) {
                C1459290ny8 mRealMethod = getMRealMethod();
                if (mRealMethod != null) {
                    mRealMethod.onActivityResult(i, i2, intent);
                }
            }
        }), TuplesKt.to("uploadVideo", new FragmentStateFulProvider<C1457160nuh>() { // from class: X.0nug
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
            public final BaseStatefulMethod<?, ?> provideRealMethod() {
                return new C1457160nuh(fragment);
            }

            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
            public final void onActivityResult(int i, int i2, Intent intent) throws Throwable {
                final C1457160nuh mRealMethod = getMRealMethod();
                if (mRealMethod != null) {
                    if (9001 == i || 9002 == i) {
                        if (-1 == i2) {
                            if (intent != null && intent.getData() != null) {
                                Fragment fragment2 = mRealMethod.b;
                                if (fragment2 != null) {
                                    FragmentActivity activity = fragment2.getActivity();
                                    if (activity == null) {
                                        mRealMethod.LJIIIIZZ();
                                        return;
                                    }
                                    Uri data = intent.getData();
                                    C0KWB c0kwb = C0KWB.LIZ;
                                    String string = data.toString();
                                    c0kwb.getClass();
                                    String strLIZIZ = C0KWB.LIZIZ(activity, string);
                                    if (TextUtils.isEmpty(strLIZIZ)) {
                                        JSONObject jSONObject = new JSONObject();
                                        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", "file name is empty");
                                        C936910aNa.LJIIIIZZ("ttlive_upload_video_error", 3, jSONObject);
                                        mRealMethod.LJIIIIZZ();
                                        return;
                                    }
                                    File file = new File(strLIZIZ);
                                    if (!file.exists()) {
                                        JSONObject jSONObject2 = new JSONObject();
                                        BaseMonitor.LJIILJJIL(jSONObject2, "error_msg", "file not exist");
                                        C936910aNa.LJIIIIZZ("ttlive_upload_video_error", 5, jSONObject2);
                                        mRealMethod.LJIIIIZZ();
                                        return;
                                    }
                                    mRealMethod.c = ProgressDialog.show(activity, C1621630sBy.LJJIII(R.string.__res_0x7f11b360), C1621630sBy.LJJIII(R.string.__res_0x7f11b35f), true, false);
                                    if (!file.exists()) {
                                        JSONObject jSONObject3 = new JSONObject();
                                        BaseMonitor.LJIILJJIL(jSONObject3, "error_msg", "file not exist");
                                        C936910aNa.LJIIIIZZ("ttlive_upload_video_error", 7, jSONObject3);
                                        mRealMethod.LJIIIIZZ();
                                        return;
                                    }
                                    MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
                                    multipartTypedOutput.addPart("data", new TypedFile("multipart/form-data", file));
                                    final String absolutePath = file.getAbsolutePath();
                                    Single<C941030aUE<UploadResult>> singleUpload = ((UploadApi) LiveClient.get().getService(UploadApi.class)).upload(multipartTypedOutput);
                                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                                    singleUpload.compose(new C945080aal()).subscribe(new SingleObserver<C941030aUE<UploadResult>>() { // from class: X.0nui
                                        @Override // io.reactivex.SingleObserver
                                        public final void onSubscribe(Disposable disposable) {
                                            mRealMethod.a = disposable;
                                        }

                                        @Override // io.reactivex.SingleObserver
                                        public final void onError(Throwable th) throws JSONException {
                                            Context context;
                                            Fragment fragment3 = mRealMethod.b;
                                            if (fragment3 != null && (context = fragment3.getContext()) != null) {
                                                ExceptionUtils.handleException(context, th);
                                            }
                                            JSONObject jSONObject4 = new JSONObject();
                                            BaseMonitor.LJIILJJIL(jSONObject4, "error_msg", th.toString());
                                            C936910aNa.LJIIIIZZ("ttlive_upload_video_error", 21, jSONObject4);
                                            mRealMethod.LJIIIIZZ();
                                        }

                                        /*  JADX ERROR: JadxRuntimeException in pass: ProcessVariables
                                            jadx.core.utils.exceptions.JadxRuntimeException: Method arg registers not loaded: X.0nuk.<init>(int, java.lang.String, java.lang.String, X.0nuj):void, class status: GENERATED_AND_UNLOADED
                                            	at jadx.core.dex.nodes.MethodNode.getArgRegs(MethodNode.java:291)
                                            	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isArgUnused(ProcessVariables.java:146)
                                            	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.lambda$isVarUnused$0(ProcessVariables.java:131)
                                            	at jadx.core.utils.ListUtils.allMatch(ListUtils.java:194)
                                            	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.isVarUnused(ProcessVariables.java:131)
                                            	at jadx.core.dex.visitors.regions.variables.ProcessVariables$1.processBlock(ProcessVariables.java:82)
                                            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:64)
                                            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
                                            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1092)
                                            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
                                            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                                            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
                                            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
                                            	at jadx.core.dex.visitors.regions.variables.ProcessVariables.removeUnusedResults(ProcessVariables.java:73)
                                            	at jadx.core.dex.visitors.regions.variables.ProcessVariables.visit(ProcessVariables.java:48)
                                            */
                                        @Override // io.reactivex.SingleObserver
                                        public final void onSuccess(X.C941030aUE<com.bytedance.android.live.base.model.user.UploadResult> r7) throws org.json.JSONException {
                                            /*
                                                r6 = this;
                                                X.0nE7 r7 = (X.C1430760nE7) r7
                                                X.0nuh r5 = r1
                                                T r2 = r7.data
                                                com.bytedance.android.live.base.model.user.UploadResult r2 = (com.bytedance.android.live.base.model.user.UploadResult) r2
                                                java.lang.String r1 = r2
                                                android.app.ProgressDialog r0 = r5.c
                                                r4 = 0
                                                if (r0 == 0) goto L14
                                                r0.dismiss()
                                                r5.c = r4
                                            L14:
                                                X.0nuk r3 = new X.0nuk     // Catch: java.lang.Exception -> L34
                                                java.lang.String r2 = r2.LIZ()     // Catch: java.lang.Exception -> L34
                                                X.0nuu r0 = X.C1457290nuu.LIZIZ     // Catch: java.lang.Exception -> L34
                                                r0.getClass()     // Catch: java.lang.Exception -> L34
                                                java.lang.String r1 = X.C1457290nuu.LIZ(r1)     // Catch: java.lang.Exception -> L34
                                                r0 = 1
                                                r3.<init>(r0, r2, r1)     // Catch: java.lang.Exception -> L34
                                                com.bytedance.ies.web.jsbridge2.CallContext r1 = r5.d     // Catch: java.lang.Exception -> L34
                                                if (r1 == 0) goto L30
                                                java.lang.String r0 = "H5_uploadVideoStatus"
                                                r1.sendJsEvent(r0, r3)     // Catch: java.lang.Exception -> L34
                                            L30:
                                                r5.finishWithResult(r3)     // Catch: java.lang.Exception -> L34
                                                return
                                            L34:
                                                r4 = move-exception
                                                java.lang.String r3 = "c.b.a.l.bro1.j.up.upl38"
                                                java.lang.String r2 = "oupvisuc1"
                                                java.lang.String r1 = "java/lang/Exception"
                                                java.lang.String r0 = "1"
                                                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                                                org.json.JSONObject r2 = new org.json.JSONObject
                                                r2.<init>()
                                                java.lang.String r1 = "error_msg"
                                                java.lang.String r0 = r4.toString()
                                                com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r2, r1, r0)
                                                java.lang.String r1 = "ttlive_upload_video_error"
                                                r0 = 31
                                                X.C936910aNa.LJIIIIZZ(r1, r0, r2)
                                                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                                                return
                                            */
                                            throw new UnsupportedOperationException("Method not decompiled: X.C1457170nui.onSuccess(java.lang.Object):void");
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                        } else if (-1 != i2) {
                            JSONObject jSONObject4 = new JSONObject();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("resultCode error: ");
                            sb.append(i2);
                            BaseMonitor.LJIILJJIL(jSONObject4, "error_msg", StringBuilderCache.release(sb));
                            C936910aNa.LJIIIIZZ("ttlive_upload_video_error", 1, jSONObject4);
                        }
                        mRealMethod.LJIIIIZZ();
                    }
                }
            }
        }), TuplesKt.to("upload", new FragmentStateFulProvider<C1481120oXL>() { // from class: X.0n6m
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
            public final BaseStatefulMethod<?, ?> provideRealMethod() {
                return new C1481120oXL(fragment);
            }

            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
            public final void onActivityResult(int i, int i2, Intent intent) throws Throwable {
                C1481120oXL mRealMethod = getMRealMethod();
                if (mRealMethod != null) {
                    mRealMethod.onActivityResult(i, i2, intent);
                }
            }
        }), TuplesKt.to("live.anchorContractAVRecord", new FragmentStateFulProvider<C1457230nuo>() { // from class: X.0num
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
            public final BaseStatefulMethod<?, ?> provideRealMethod() {
                return new C1457230nuo(fragment);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v2, types: [X.0nun] */
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
            public final void onActivityResult(int i, int i2, Intent intent) {
                C1457230nuo mRealMethod = getMRealMethod();
                if (mRealMethod != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onActivityResult,requestCode :");
                    sb.append(i);
                    sb.append(",resultCode:");
                    sb.append(i2);
                    ALogger.i("LiveAnchorContractAvRecordMethod", StringBuilderCache.release(sb));
                    if (10000 == i) {
                        if (-1 != i2) {
                            ALogger.i("LiveAnchorContractAvRecordMethod", "onActivityResult,取消操作");
                            LiveAnchorContractAVRecordResultModel liveAnchorContractAVRecordResultModel = new LiveAnchorContractAVRecordResultModel();
                            liveAnchorContractAVRecordResultModel.LIZ(LiveAnchorContractAVRecordResultModel.Code.Success);
                            liveAnchorContractAVRecordResultModel.LIZJ(3);
                            liveAnchorContractAVRecordResultModel.LIZLLL("取消操作");
                            mRealMethod.finishWithResult(liveAnchorContractAVRecordResultModel);
                            return;
                        }
                        if (intent != null) {
                            String stringExtra = intent.getStringExtra("uri");
                            String stringExtra2 = intent.getStringExtra("local_url");
                            String stringExtra3 = intent.getStringExtra("local_img");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("uri:");
                            sb2.append(stringExtra);
                            sb2.append(",localUrl:");
                            sb2.append(stringExtra);
                            sb2.append(",localImg:");
                            sb2.append(stringExtra3);
                            ALogger.i("LiveAnchorContractAvRecordMethod", StringBuilderCache.release(sb2));
                            if (stringExtra != null && stringExtra.length() != 0 && stringExtra2 != null && stringExtra2.length() != 0 && stringExtra3 != null && stringExtra3.length() != 0) {
                                try {
                                    ?? r2 = new Object() { // from class: X.0nun

                                        @SerializedName("uri")
                                        public String LIZ;

                                        @SerializedName("localUrl")
                                        public String LIZIZ;

                                        @SerializedName("frameBase64")
                                        public String LIZJ;

                                        @SerializedName("localImg")
                                        public String LIZLLL;

                                        public final void LIZ(String str) {
                                            this.LIZLLL = str;
                                        }

                                        public final void LIZIZ(String str) {
                                            this.LIZIZ = str;
                                        }

                                        public final void LIZJ(String str) {
                                            this.LIZ = str;
                                        }
                                    };
                                    r2.LIZJ(stringExtra);
                                    C1457290nuu.LIZIZ.getClass();
                                    r2.LIZIZ(C1457290nuu.LIZ(stringExtra2));
                                    r2.LIZ(C1457290nuu.LIZ(stringExtra3));
                                    LiveAnchorContractAVRecordResultModel liveAnchorContractAVRecordResultModel2 = new LiveAnchorContractAVRecordResultModel();
                                    liveAnchorContractAVRecordResultModel2.LIZ(LiveAnchorContractAVRecordResultModel.Code.Success);
                                    liveAnchorContractAVRecordResultModel2.LIZJ(1);
                                    liveAnchorContractAVRecordResultModel2.LIZLLL("成功");
                                    liveAnchorContractAVRecordResultModel2.LIZIZ(r2);
                                    mRealMethod.finishWithResult(liveAnchorContractAVRecordResultModel2);
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.ba.LiveAnchorContractAvRecordMethod", "oupvisuc1", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    return;
                                }
                            }
                            LiveAnchorContractAVRecordResultModel liveAnchorContractAVRecordResultModel3 = new LiveAnchorContractAVRecordResultModel();
                            liveAnchorContractAVRecordResultModel3.LIZ(LiveAnchorContractAVRecordResultModel.Code.Success);
                            liveAnchorContractAVRecordResultModel3.LIZJ(2);
                            liveAnchorContractAVRecordResultModel3.LIZLLL("uri is null");
                            mRealMethod.finishWithResult(liveAnchorContractAVRecordResultModel3);
                            return;
                        }
                        LiveAnchorContractAVRecordResultModel liveAnchorContractAVRecordResultModel4 = new LiveAnchorContractAVRecordResultModel();
                        liveAnchorContractAVRecordResultModel4.LIZ(LiveAnchorContractAVRecordResultModel.Code.Success);
                        liveAnchorContractAVRecordResultModel4.LIZJ(2);
                        liveAnchorContractAVRecordResultModel4.LIZLLL("data is null");
                        mRealMethod.finishWithResult(liveAnchorContractAVRecordResultModel4);
                    }
                }
            }
        }), TuplesKt.to("cropAndUploadEmoji", new FragmentStateFulProvider<CropAndUploadEmojiMethod>() { // from class: X.0n9R
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
            public final BaseStatefulMethod<?, ?> provideRealMethod() {
                return new CropAndUploadEmojiMethod(fragment);
            }

            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
            public final void onActivityResult(int i, int i2, Intent intent) {
                C0Q7I c0q7i;
                CropAndUploadEmojiMethod mRealMethod = getMRealMethod();
                if (mRealMethod != null && (c0q7i = mRealMethod.c) != null) {
                    ((C1480900oWz) c0q7i).LJIILIIL(i, i2, intent);
                }
            }
        }), TuplesKt.to("getPicture", new FragmentStateFulProvider<C1451890nmC>() { // from class: X.0n9S
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
            public final BaseStatefulMethod<?, ?> provideRealMethod() {
                return new C1451890nmC(fragment);
            }

            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
            public final void onActivityResult(int i, int i2, Intent intent) {
                C0Q7I c0q7i;
                C1451890nmC mRealMethod = getMRealMethod();
                if (mRealMethod != null && (c0q7i = mRealMethod.b) != null) {
                    ((C1480900oWz) c0q7i).LJIILIIL(i, i2, intent);
                }
            }
        }), TuplesKt.to("getVipPanelCustomBackground", new FragmentStateFulProvider<C1455410nrs>() { // from class: X.0n9Q
            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider
            public final BaseStatefulMethod<?, ?> provideRealMethod() {
                return new C1455410nrs(fragment);
            }

            @Override // com.bytedance.android.annie.api.bridge.FragmentStateFulProvider, com.bytedance.android.annie.api.container.HybridFragment.ILifeCycleListener
            public final void onActivityResult(int i, int i2, Intent intent) {
                C0Q7I c0q7i;
                C1455410nrs mRealMethod = getMRealMethod();
                if (mRealMethod != null && (c0q7i = mRealMethod.b) != null) {
                    ((C1480900oWz) c0q7i).LJIILIIL(i, i2, intent);
                }
            }
        }));
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public Observable<Unit> registerExternalMethodFactory(AbstractC1419370mvk factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        if (this.mFactoryCollection.add(factory)) {
            BaseJSBridgeMethodFactory compatAnnieMethodRegister = getCompatAnnieMethodRegister(factory);
            ((InterfaceC1421980mzx) AnnieEnv.LIZIZ(InterfaceC1421980mzx.class)).registerExternalMethodFactory(compatAnnieMethodRegister);
            for (JsBridgeManager jsBridgeManager : this.managerCollection) {
                jsBridgeManager.getClass();
                if (jsBridgeManager.LJ.add(factory)) {
                    Iterator<T> it = factory.LIZIZ(jsBridgeManager).entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        jsBridgeManager.LJ((String) entry.getKey(), (IJavaMethod) entry.getValue());
                    }
                    Iterator<T> it2 = factory.LJII(jsBridgeManager).entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        jsBridgeManager.LJI((String) entry2.getKey(), (BaseStatelessMethod) entry2.getValue());
                    }
                    Iterator<T> it3 = factory.LJ(jsBridgeManager).entrySet().iterator();
                    while (it3.hasNext()) {
                        Map.Entry entry3 = (Map.Entry) it3.next();
                        jsBridgeManager.LJFF((String) entry3.getKey(), (BaseStatefulMethod.Provider) entry3.getValue());
                    }
                }
            }
            Observable<Unit> observableDoOnDispose = Observable.create(new ObservableOnSubscribe() { // from class: X.023n
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Unit> it4) {
                    Intrinsics.checkNotNullParameter(it4, "it");
                }
            }).doOnDispose(new AActionS204S0300000_30(compatAnnieMethodRegister, this, factory, 0));
            Intrinsics.checkNotNull(observableDoOnDispose);
            return observableDoOnDispose;
        }
        Observable<Unit> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.023o
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Unit> it4) {
                Intrinsics.checkNotNullParameter(it4, "it");
            }
        });
        Intrinsics.checkNotNull(observableCreate);
        return observableCreate;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public InterfaceC1426920n7v getNewCurrentState(String url, IJSBridgeManager jsBridgeManager) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        return new StateObserver();
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public <T> void sendEventToAllJsBridges(String event, T t2) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = this.managerCollection.iterator();
        while (it.hasNext()) {
            ((JsBridgeManager) it.next()).LIZ().LJI(event, t2);
        }
        ((InterfaceC1421980mzx) AnnieEnv.LIZIZ(InterfaceC1421980mzx.class)).sendEventToAllJsBridges(event, t2);
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public void registerSpecialMethod(JSBridgeManager jsBridgeManager, IHybridComponent hybridComponent) {
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
        C1410900mi5 c1410900mi5 = new C1410900mi5(null, hybridComponent);
        jsBridgeManager.registerMethod("connectLongLink", new C1409310mfW(c1410900mi5));
        jsBridgeManager.registerMethod("disconnectLongLink", new C1409320mfX(c1410900mi5));
        jsBridgeManager.registerMethod("registerLongLinkMessageType", new C1412930mlM(c1410900mi5));
        jsBridgeManager.registerMethod("monitorCommerceLotteryNumMsg", new C1427030n86(hybridComponent));
        jsBridgeManager.registerMethod("app.showModal", new BaseStatefulMethod.Provider() { // from class: X.0n6k
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                return new AlertMethod();
            }
        });
        if (C1425590n5m.LIZ.getValue().booleanValue()) {
            jsBridgeManager.registerMethod("setStorage", new BaseStatefulMethod.Provider() { // from class: X.0Bm7
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C297720Bex();
                }
            });
        } else {
            jsBridgeManager.registerMethod("setStorage", new C297700Bev());
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public Map<String, BaseStatelessMethod<?, ?>> provideDefaultStatelessMethods(JsBridge2 jsBridge2, RegisterPolicy registerPolicy) {
        Intrinsics.checkNotNullParameter(registerPolicy, "registerPolicy");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (registerPolicy == RegisterPolicy.DEFAULT || registerPolicy == RegisterPolicy.CACHEABLE) {
            linkedHashMap.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("getXTtToken", new C1418420muD()), TuplesKt.to("sendLogV3", new C921760Zz9()), TuplesKt.to("open_webview_action", new C1417040mrz()), TuplesKt.to("setBannerVisibility", new C1425440n5X()), TuplesKt.to("sendPokemon", new C1426240n6p()), TuplesKt.to("statusNotification", new C1417020mrx()), TuplesKt.to("resetHostVerify", new C1416990mru()), TuplesKt.to("saveLocalData", new C1416970mrs()), TuplesKt.to("openCashVerify", new C1416980mrt()), TuplesKt.to("addRedDot", new C1480070oVe()), TuplesKt.to("openPanel", new C1430630nDu()), TuplesKt.to("fansClubMsgGuide", new C1425430n5W()), TuplesKt.to("openFaceStickerPanel", new ShowStikerMethod()), TuplesKt.to("webcastBroadcast", new C1426200n6l()), TuplesKt.to("__getCurrentState", new C1426880n7r()), TuplesKt.to("GetMaixuRoomStatus", new C1713206gZ()), TuplesKt.to("getMaixuRoomStatus", new C1713206gZ()), TuplesKt.to("isInstalledApp", new C461750Hww()), TuplesKt.to("liveDownloadMedia", new C1430620nDt()), TuplesKt.to("bindSourceParams", new C269480AaV()), TuplesKt.to("reportStarEvent", new C1782106rg()), TuplesKt.to("shareScreen", ((ILiveShareService) ServiceManager.LJIIJ(ILiveShareService.class)).getShareScreenMethod()), TuplesKt.to("dismissFinishPage", new C297240BeB()), TuplesKt.to("reportAppLog", new C921760Zz9())));
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public void registerXBridgeMethods(final IJSBridgeManager jsBridgeManager, String xBridgeRegisterStrategy) {
        Iterable<Class> iterableListOf;
        Intrinsics.checkNotNullParameter(jsBridgeManager, "jsBridgeManager");
        Intrinsics.checkNotNullParameter(xBridgeRegisterStrategy, "xBridgeRegisterStrategy");
        if (Intrinsics.areEqual(xBridgeRegisterStrategy, "all")) {
            ((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).LIZ();
        }
        final XContextProviderFactory xContextProviderFactory = new XContextProviderFactory();
        xContextProviderFactory.registerWeakHolder(Context.class, jsBridgeManager.getActivity());
        xContextProviderFactory.registerHolder(INameSpaceProvider.class, new INameSpaceProvider() { // from class: X.0n6W
            @Override // com.bytedance.ies.xbridge.api.INameSpaceProvider
            public final String getNameSpace() {
                return "DEFAULT";
            }
        });
        xContextProviderFactory.registerHolder(XBridgeMethod.JsEventDelegate.class, new XBridgeMethod.JsEventDelegate() { // from class: X.0n7Z
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String eventName, XReadableMap xReadableMap) {
                JSONObject jSONObject;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (xReadableMap == null || (jSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap)) == null) {
                    jSONObject = new JSONObject();
                }
                jsBridgeManager.sendJSEvent(eventName, jSONObject);
            }
        });
        xContextProviderFactory.registerHolder(IContainerIDProvider.class, new IContainerIDProvider() { // from class: X.0n5j
            @Override // com.bytedance.ies.xbridge.api.IContainerIDProvider
            public final String provideContainerID() {
                IHybridComponent hybridComponent = jsBridgeManager.getHybridComponent();
                if (hybridComponent != null) {
                    return hybridComponent.containerId();
                }
                return null;
            }
        });
        if (Intrinsics.areEqual(xBridgeRegisterStrategy, "event")) {
            iterableListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{XPublishEventMethod.class, XSubscribeEventMethod.class, XUnsubscribeEventMethod.class});
        } else {
            C1157604Xz.LIZ(XPublishEventMethod.class);
            C1157604Xz.LIZ(XSubscribeEventMethod.class);
            C1157604Xz.LIZ(XUnsubscribeEventMethod.class);
            C1157504Xy.LIZIZ();
            iterableListOf = C1157604Xz.LIZ;
        }
        Map<String, BaseStatefulMethod.Provider> dynamicXBridge = XBridgeMixManager.INSTANCE.getDynamicXBridge();
        if (dynamicXBridge != null) {
            for (Map.Entry<String, BaseStatefulMethod.Provider> entry : dynamicXBridge.entrySet()) {
                jsBridgeManager.registerMethod(entry.getKey(), entry.getValue());
            }
        }
        XBridgeRegister xBridgeRegister = new XBridgeRegister();
        for (Class cls : iterableListOf) {
            try {
                Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<out com.bytedance.ies.xbridge.XBridgeMethod>");
                final XBridgeMethod xBridgeMethod = (XBridgeMethod) cls.newInstance();
                xBridgeRegister.LIZJ(new InterfaceC1426230n6o() { // from class: X.0n5n
                    @Override // X.InterfaceC1426230n6o
                    public final XBridgeMethod provideMethod() {
                        xBridgeMethod.setProviderFactory(xContextProviderFactory);
                        XBridgeMethod xBridgeMethod2 = xBridgeMethod;
                        Intrinsics.checkNotNull(xBridgeMethod2);
                        return xBridgeMethod2;
                    }
                }, xBridgeMethod.getName());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.xbr6", "regxbrfoann", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("XbridgeManager", e);
            }
        }
        for (final Map.Entry<String, InterfaceC1426230n6o> entry2 : xBridgeRegister.LIZ().entrySet()) {
            final String key = entry2.getKey();
            jsBridgeManager.registerMethod(key, new InterfaceC1409360mfb() { // from class: X.0n6n
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    final String str = key;
                    final Map.Entry<String, InterfaceC1426230n6o> entry3 = entry2;
                    final IJSBridgeManager iJSBridgeManager = jsBridgeManager;
                    return new BaseStatefulMethod<JSONObject, JSONObject>() { // from class: X.0n82
                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void onTerminate() {
                            entry3.getValue().provideMethod().release();
                        }

                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                        public final void invoke(JSONObject jSONObject, CallContext context) throws JSONException {
                            IHybridComponent.HybridType hybridType;
                            XBridgePlatformType xBridgePlatformType;
                            JSONObject params = jSONObject;
                            Intrinsics.checkNotNullParameter(params, "params");
                            Intrinsics.checkNotNullParameter(context, "context");
                            if (entry3.getValue().provideMethod() instanceof XCoreBridgeMethod) {
                                XBridgeMethod xBridgeMethodProvideMethod = entry3.getValue().provideMethod();
                                Intrinsics.checkNotNull(xBridgeMethodProvideMethod, "null cannot be cast to non-null type com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod");
                                XContextProviderFactory contextProviderFactory = ((XCoreBridgeMethod) xBridgeMethodProvideMethod).getContextProviderFactory();
                                if (contextProviderFactory != null) {
                                    contextProviderFactory.registerWeakHolder(CallContext.class, context);
                                }
                            }
                            params.put("func", str);
                            XBridgeMethod xBridgeMethodProvideMethod2 = entry3.getValue().provideMethod();
                            C1507500pDt c1507500pDt = new C1507500pDt(params);
                            XBridgeMethod.Callback callback = new XBridgeMethod.Callback() { // from class: X.0n7s
                                @Override // com.bytedance.ies.xbridge.XBridgeMethod.Callback
                                public final void invoke(Map<String, Object> data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    Object obj = data.get("data");
                                    if (obj instanceof Map) {
                                        C1426990n82 c1426990n82 = this.LIZ;
                                        JSONObject jSONObject2 = new JSONObject((Map) obj);
                                        C1157504Xy.LIZ(data.get("code"), jSONObject2);
                                        c1426990n82.finishWithResult(jSONObject2);
                                        return;
                                    }
                                    C1426990n82 c1426990n822 = this.LIZ;
                                    JSONObject jSONObject3 = new JSONObject(data);
                                    C1157504Xy.LIZ(null, jSONObject3);
                                    c1426990n822.finishWithResult(jSONObject3);
                                }
                            };
                            IHybridComponent hybridComponent = iJSBridgeManager.getHybridComponent();
                            if (hybridComponent != null) {
                                hybridType = hybridComponent.hybridType();
                            } else {
                                hybridType = null;
                            }
                            if (hybridType == IHybridComponent.HybridType.LYNX) {
                                xBridgePlatformType = XBridgePlatformType.LYNX;
                            } else {
                                xBridgePlatformType = XBridgePlatformType.WEB;
                            }
                            xBridgeMethodProvideMethod2.handle(c1507500pDt, callback, xBridgePlatformType);
                        }
                    };
                }

                @Override // X.InterfaceC1409360mfb
                public final void release() {
                    entry2.getValue().provideMethod().release();
                }
            });
        }
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public Map<String, BaseStatefulMethod.Provider> provideDefaultStatefulMethods(final JsBridge2 jsBridge2, RegisterPolicy registerPolicy) {
        Intrinsics.checkNotNullParameter(registerPolicy, "registerPolicy");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        RegisterPolicy registerPolicy2 = RegisterPolicy.DEFAULT;
        if (registerPolicy == registerPolicy2 || registerPolicy == RegisterPolicy.SPECIFIED) {
            linkedHashMap.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("requestOrientationPermission", new BaseStatefulMethod.Provider() { // from class: X.0n5i
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1507120pDH(jsBridge2);
                }
            }), TuplesKt.to("monitorCommerceLotteryNumMsg", new C1427030n86(jsBridge2))));
        }
        if (registerPolicy == registerPolicy2 || registerPolicy == RegisterPolicy.CACHEABLE) {
            linkedHashMap.putAll(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("openTimeSchedule", new BaseStatefulMethod.Provider() { // from class: X.0n6U
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1461110o14();
                }
            }), TuplesKt.to("community.liveAppointmentStatus", new BaseStatefulMethod.Provider() { // from class: X.0ajl
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C950620ajh();
                }
            }), TuplesKt.to("checkDesktopGuideCanShow", new BaseStatefulMethod.Provider() { // from class: X.0mne
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                    if (iHostBusiness != null) {
                        return iHostBusiness.getCanShowMethod();
                    }
                    return null;
                }
            }), TuplesKt.to("ug.requestShowDesktopGuide", new BaseStatefulMethod.Provider() { // from class: X.0mnc
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                    if (iHostBusiness != null) {
                        return iHostBusiness.getRequestShowMethod();
                    }
                    return null;
                }
            }), TuplesKt.to("vibrate", new BaseStatefulMethod.Provider() { // from class: X.0n6F
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C07NF();
                }
            }), TuplesKt.to("showLeaveRoomDialog", new BaseStatefulMethod.Provider() { // from class: X.0n5v
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1426630n7S();
                }
            }), TuplesKt.to("showPaidLiveTicketEditPage", new BaseStatefulMethod.Provider() { // from class: X.0n62
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new ShowPaidLiveTicketEditPageMethod();
                }
            }), TuplesKt.to("observeShakeMobile", new BaseStatefulMethod.Provider() { // from class: X.0n6S
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1507110pDG();
                }
            }), TuplesKt.to("openZmCert", new BaseStatefulMethod.Provider() { // from class: X.0mq9
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1415880mq7();
                }
            }), TuplesKt.to("openHostVerify", new BaseStatefulMethod.Provider() { // from class: X.0mnH
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new OpenVerifyMethod();
                }
            }), TuplesKt.to("liveLoading", new BaseStatefulMethod.Provider() { // from class: X.07LH
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C07LG();
                }
            }), TuplesKt.to("webcastAlertModal", new BaseStatefulMethod.Provider() { // from class: X.0n5w
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1456890nuG();
                }
            }), TuplesKt.to("setFansStatus", new BaseStatefulMethod.Provider() { // from class: X.0mrc
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1416790mra();
                }
            }), TuplesKt.to("setAppointmentStatus", new BaseStatefulMethod.Provider() { // from class: X.0aTv
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C940740aTl();
                }
            }), TuplesKt.to("startAnimationEvent", new BaseStatefulMethod.Provider() { // from class: X.0778
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new AnonymousClass0771();
                }
            }), TuplesKt.to("preloadReplay", new BaseStatefulMethod.Provider() { // from class: X.0aDn
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C930800aDj();
                }
            }), TuplesKt.to("authorization", new BaseStatefulMethod.Provider() { // from class: X.0Bm1
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C300130Biq();
                }
            }), TuplesKt.to("commercialComponentOperation", new BaseStatefulMethod.Provider() { // from class: X.0n64
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1426810n7k();
                }
            }), TuplesKt.to("createChatGroup", new BaseStatefulMethod.Provider() { // from class: X.0C2u
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C311450C2q();
                }
            }), TuplesKt.to("getPersonCardInfo", new BaseStatefulMethod.Provider() { // from class: X.0n6A
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1425850n6C();
                }
            }), TuplesKt.to("openTicketPriceInputPanel", new BaseStatefulMethod.Provider() { // from class: X.0mjV
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1411740mjR();
                }
            }), TuplesKt.to("format.openSchema", new BaseStatefulMethod.Provider() { // from class: X.0mgJ
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1409780mgH();
                }
            }), TuplesKt.to("format.sendLog", new BaseStatefulMethod.Provider() { // from class: X.0mkM
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1412290mkK();
                }
            }), TuplesKt.to("refreshActivityBannerNumber", new BaseStatefulMethod.Provider() { // from class: X.0mhr
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1410740mhp();
                }
            }), TuplesKt.to("setMemoryByContainer", new BaseStatefulMethod.Provider() { // from class: X.0mhd
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1410600mhb();
                }
            }), TuplesKt.to("openFansGroupSettingDirect", new BaseStatefulMethod.Provider() { // from class: X.0mrl
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1416870mri();
                }
            }), TuplesKt.to("alert", new BaseStatefulMethod.Provider() { // from class: X.0mpj
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1415620mph();
                }
            }), TuplesKt.to("changeVsCameraView", new BaseStatefulMethod.Provider() { // from class: X.0Bm3
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0B2N();
                }
            }), TuplesKt.to("getCurrentCameraId", new BaseStatefulMethod.Provider() { // from class: X.0Bo8
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C303380Bo5();
                }
            }), TuplesKt.to("alertCheckDialog", new BaseStatefulMethod.Provider() { // from class: X.0n5r
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1IE0();
                }
            }), TuplesKt.to("liveSaveHighlightVideo", new BaseStatefulMethod.Provider() { // from class: X.0n5t
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1430590nDq();
                }
            }), TuplesKt.to("openAnchorInputDialog", new BaseStatefulMethod.Provider() { // from class: X.0mfY
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1409270mfS();
                }
            }), TuplesKt.to("openAnchorShowAddDialog", new BaseStatefulMethod.Provider() { // from class: X.0mk0
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1412060mjx();
                }
            }), TuplesKt.to("live.operateInteractPlugin", new BaseStatefulMethod.Provider() { // from class: X.0n3o
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1424340n3l();
                }
            }), TuplesKt.to("adLiveUpdateFeed", new BaseStatefulMethod.Provider() { // from class: X.0mft
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1409530mfs();
                }
            }), TuplesKt.to("sendAdLog", new BaseStatefulMethod.Provider() { // from class: X.0mmN
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1413530mmK();
                }
            }), TuplesKt.to("sendThirdTrack", new BaseStatefulMethod.Provider() { // from class: X.0mnZ
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1414280mnX();
                }
            }), TuplesKt.to("adInfo", new BaseStatefulMethod.Provider() { // from class: X.0n3D
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1423970n3A();
                }
            }), TuplesKt.to("openOutSitePushAuthPanel", new BaseStatefulMethod.Provider() { // from class: X.06oI
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1761006oH();
                }
            }), TuplesKt.to("getClientSetting", new BaseStatefulMethod.Provider() { // from class: X.0mqx
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1416350mqs();
                }
            }), TuplesKt.to("showToast", new BaseStatefulMethod.Provider() { // from class: X.0n16
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1422670n14();
                }
            }), TuplesKt.to("sendCommerceEvent", new BaseStatefulMethod.Provider() { // from class: X.0Bp7
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C303990Bp4();
                }
            }), TuplesKt.to("measureText", new BaseStatefulMethod.Provider() { // from class: X.0Blw
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new MeasureTextMethod();
                }
            }), TuplesKt.to("showCarnivalTrayContent", new BaseStatefulMethod.Provider() { // from class: X.06gl
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((IBarrageService) ServiceManager.LJIIJ(IBarrageService.class)).createShowCarnivalTrayContentMethod();
                }
            }), TuplesKt.to("showCarnivalRedPacketEgg", new BaseStatefulMethod.Provider() { // from class: X.06gn
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((IBarrageService) ServiceManager.LJIIJ(IBarrageService.class)).createShowCarnivalRedPacketEggMethod();
                }
            }), TuplesKt.to("imageRecognition", new BaseStatefulMethod.Provider() { // from class: X.0n5b
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((IImageRecognitionService) ServiceManager.LJIIJ(IImageRecognitionService.class)).createImageRecognitionMethod();
                }
            }), TuplesKt.to("createActor", new BaseStatefulMethod.Provider() { // from class: X.0n5d
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((IVirtualInteractService) ServiceManager.LJIIJ(IVirtualInteractService.class)).getCreateActorMethod();
                }
            }), TuplesKt.to("interactionCommand", new BaseStatefulMethod.Provider() { // from class: X.0n5f
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((IVirtualInteractService) ServiceManager.LJIIJ(IVirtualInteractService.class)).getInteractionCommandMethod();
                }
            }), TuplesKt.to("getStarInfo", new BaseStatefulMethod.Provider() { // from class: X.0n6O
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C302610Bmq();
                }
            }), TuplesKt.to("getStarInfo", new BaseStatefulMethod.Provider() { // from class: X.0n6P
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C302610Bmq();
                }
            }), TuplesKt.to("openExplainCardSettingDialog", new BaseStatefulMethod.Provider() { // from class: X.0mjY
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1411800mjX();
                }
            }), TuplesKt.to("notifyClearMountData", new BaseStatefulMethod.Provider() { // from class: X.0mn9
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1414030mn8();
                }
            }), TuplesKt.to("showAnchorColumnPosterDialog", new BaseStatefulMethod.Provider() { // from class: X.0mgQ
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1409830mgM();
                }
            }), TuplesKt.to("openLiveEffectPanel", new BaseStatefulMethod.Provider() { // from class: X.0n5G
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new OpenLiveEffectPanelMethod();
                }
            }), TuplesKt.to("updateLivePanelEffect", new BaseStatefulMethod.Provider() { // from class: X.0n3i
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1424240n3b();
                }
            }), TuplesKt.to("checkEffectInUsed", new BaseStatefulMethod.Provider() { // from class: X.0n2N
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1423450n2K();
                }
            }), TuplesKt.to("closeAnchorStatusCenterPanel", new BaseStatefulMethod.Provider() { // from class: X.0Blx
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C287300B7t();
                }
            }), TuplesKt.to("checkAnchorEffectInUsed", new BaseStatefulMethod.Provider() { // from class: X.0n2R
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1423500n2P();
                }
            }), TuplesKt.to("live.openLiveEffectSelectPanel", new BaseStatefulMethod.Provider() { // from class: X.0mlU
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1412990mlS();
                }
            }), TuplesKt.to("live.updateNotifyGiftMessageChannel", new BaseStatefulMethod.Provider() { // from class: X.0msW
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1417350msU();
                }
            }), TuplesKt.to("live.getLiveEffectInfo", new BaseStatefulMethod.Provider() { // from class: X.0n29
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1423320n27();
                }
            }), TuplesKt.to("canLoadFromLoki", new BaseStatefulMethod.Provider() { // from class: X.0n5y
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1438190nQ6();
                }
            }), TuplesKt.to("live.getInteractToolInfo", new BaseStatefulMethod.Provider() { // from class: X.0n4Z
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1424790n4U();
                }
            }), TuplesKt.to("getRevenueLotteryLogParams", new BaseStatefulMethod.Provider() { // from class: X.0n60
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0CH9();
                }
            }), TuplesKt.to("getDynamicSettings", new BaseStatefulMethod.Provider() { // from class: X.0aSO
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C939870aSM();
                }
            }), TuplesKt.to("getVisualEventTrackingEditor", new BaseStatefulMethod.Provider() { // from class: X.0n66
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1428830nB0();
                }
            }), TuplesKt.to("getVisualEventTrackingSettings", new BaseStatefulMethod.Provider() { // from class: X.0n68
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new GetVisualEventTrackingSettingsMethod();
                }
            }), TuplesKt.to("paidPreviewVisibilityOptions", new BaseStatefulMethod.Provider() { // from class: X.0mlF
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getPaidPreviewVisibilityOptionsMethod();
                }
            }), TuplesKt.to("setMessageBoardData", new BaseStatefulMethod.Provider() { // from class: X.0n6I
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1426780n7h();
                }
            }), TuplesKt.to("openVSMessageBoardInputPanel", new BaseStatefulMethod.Provider() { // from class: X.0n6K
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1427070n8A();
                }
            }), TuplesKt.to("getMessageBoardData", new BaseStatefulMethod.Provider() { // from class: X.0n6M
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1615950s2o();
                }
            }), TuplesKt.to("streamBottomOffset", new BaseStatefulMethod.Provider() { // from class: X.0msa
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1417390msY();
                }
            }), TuplesKt.to("getMuteStatus", new BaseStatefulMethod.Provider() { // from class: X.0mp8
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1415250mp6();
                }
            }), TuplesKt.to("openPaidRightsFullView", new BaseStatefulMethod.Provider() { // from class: X.06mv
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1751306mi();
                }
            }), TuplesKt.to("openPanelInRoom", new BaseStatefulMethod.Provider() { // from class: X.0mfp
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1409490mfo();
                }
            }), TuplesKt.to("getLiveFoldState", new BaseStatefulMethod.Provider() { // from class: X.0PDk
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0PDM();
                }
            }), TuplesKt.to("getCurrentDegradeInfo", new BaseStatefulMethod.Provider() { // from class: X.0mot
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1415100mor();
                }
            }), TuplesKt.to("createVipEmojiByTemplate", new BaseStatefulMethod.Provider() { // from class: X.0Blo
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C301890Blg();
                }
            }), TuplesKt.to("requestPinWidget", new BaseStatefulMethod.Provider() { // from class: X.0mgW
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1409910mgU();
                }
            }), TuplesKt.to("checkWidgetInstallation", new BaseStatefulMethod.Provider() { // from class: X.0Bmn
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C302540Bmj();
                }
            }), TuplesKt.to("closeShelfManagementPage", new BaseStatefulMethod.Provider() { // from class: X.0Blz
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C301880Blf();
                }
            }), TuplesKt.to("adTrackInfoFromCid", new BaseStatefulMethod.Provider() { // from class: X.0BmH
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C302210BmC();
                }
            }), TuplesKt.to("isHomeSideBarSupport", new BaseStatefulMethod.Provider() { // from class: X.0PDo
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C645520PDn();
                }
            }), TuplesKt.to("isBizEntryInHomeSideBar", new BaseStatefulMethod.Provider() { // from class: X.0miw
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1411400mit();
                }
            }), TuplesKt.to("sendSubscribeEmoji", new BaseStatefulMethod.Provider() { // from class: X.0mkQ
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1412330mkO();
                }
            }), TuplesKt.to("gcpLoadPerfAddExtraParams", new BaseStatefulMethod.Provider() { // from class: X.0mkI
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1412250mkG();
                }
            }), TuplesKt.to("gcpLoadPerfFinishLoadWithError", new BaseStatefulMethod.Provider() { // from class: X.0mj8
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1411530mj6();
                }
            }), TuplesKt.to("gcpLoadPerfLoad", new BaseStatefulMethod.Provider() { // from class: X.0mjF
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1411600mjD();
                }
            }), TuplesKt.to("urgeGiftSend", new BaseStatefulMethod.Provider() { // from class: X.0PKs
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C647360PKp();
                }
            }), TuplesKt.to("exposeAccurateExperiment", new BaseStatefulMethod.Provider() { // from class: X.0msh
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1417450mse();
                }
            }), TuplesKt.to("openLiveMicroApp", new BaseStatefulMethod.Provider() { // from class: X.0mkX
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1412390mkU();
                }
            }), TuplesKt.to("sendLiveMicroAppLog", new BaseStatefulMethod.Provider() { // from class: X.0mkZ
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1412380mkT();
                }
            }), TuplesKt.to("live.startDiscoveryService", new BaseStatefulMethod.Provider() { // from class: X.0n1y
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C1423200n1v();
                }
            }), TuplesKt.to("live.stopDiscoveryService", new BaseStatefulMethod.Provider() { // from class: X.0BpI
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C304100BpF();
                }
            }), TuplesKt.to("community.openAnchorInteractPluginLynxContainer", new BaseStatefulMethod.Provider() { // from class: X.0PDf
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0PDP();
                }
            }), TuplesKt.to("community.closeAnchorInteractPluginLynxContainer", new BaseStatefulMethod.Provider() { // from class: X.0PDg
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0PDO();
                }
            }), TuplesKt.to("community.updateAnchorInteractPluginLynxContainer", new BaseStatefulMethod.Provider() { // from class: X.0PDh
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0PDV();
                }
            }), TuplesKt.to("live.createQuestionContainer", new BaseStatefulMethod.Provider() { // from class: X.0PDi
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0PDZ();
                }
            }), TuplesKt.to("live.destroyQuestionContainer", new BaseStatefulMethod.Provider() { // from class: X.0PDe
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0PDY();
                }
            }), TuplesKt.to("live.getStreamTimeStamp", new BaseStatefulMethod.Provider() { // from class: X.0PF3
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    return new C0PF1();
                }
            })));
        }
        if (jsBridge2 != null) {
            C1410900mi5 c1410900mi5 = new C1410900mi5(jsBridge2, null);
            linkedHashMap.put("connectLongLink", new C1409310mfW(c1410900mi5));
            linkedHashMap.put("disconnectLongLink", new C1409320mfX(c1410900mi5));
            linkedHashMap.put("registerLongLinkMessageType", new C1412930mlM(c1410900mi5));
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public InterfaceC945780abt createJsBridgeManager(Activity activity, AbstractBridge bridgeImpl, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bridgeImpl, "bridgeImpl");
        InterfaceC1421220myj middlewareJsBridgeManager = getJsbridgemoduleService().createJsbridgeManager();
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 753);
        Intrinsics.checkNotNullParameter(middlewareJsBridgeManager, "middlewareJsBridgeManager");
        JsBridgeManager jsBridgeManager = new JsBridgeManager(middlewareJsBridgeManager, activity, i, aLambdaS914S0100000_30);
        jsBridgeManager.LIZLLL(activity, bridgeImpl);
        this.managerCollection.add(jsBridgeManager);
        return jsBridgeManager;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public InterfaceC945780abt createJsBridgeManager(InterfaceC1413200mln container, AbstractBridge bridgeImpl, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bridgeImpl, "bridgeImpl");
        JsBridgeManager jsBridgeManager = new JsBridgeManager(getJsbridgemoduleService().createJsbridgeManager(), container, bridgeImpl, i, new ALambdaS914S0100000_30(this, 754));
        this.managerCollection.add(jsBridgeManager);
        return jsBridgeManager;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public InterfaceC945780abt createJsBridgeManager(Activity activity, WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(webViewClient, "webViewClient");
        Intrinsics.checkNotNullParameter(webChromeClient, "webChromeClient");
        InterfaceC1421220myj middlewareJsBridgeManager = getJsbridgemoduleService().createJsbridgeManager();
        ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 751);
        Intrinsics.checkNotNullParameter(middlewareJsBridgeManager, "middlewareJsBridgeManager");
        JsBridgeManager jsBridgeManager = new JsBridgeManager(middlewareJsBridgeManager, activity, i, aLambdaS914S0100000_30);
        jsBridgeManager.LIZJ(activity, webView, webViewClient, webChromeClient);
        this.managerCollection.add(jsBridgeManager);
        return jsBridgeManager;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IJsBridgeAssistService
    public InterfaceC945780abt createJsBridgeManager(InterfaceC1413200mln container, WebView webView, WebViewClient webViewClient, WebChromeClient webChromeClient, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(webViewClient, "webViewClient");
        Intrinsics.checkNotNullParameter(webChromeClient, "webChromeClient");
        JsBridgeManager jsBridgeManager = new JsBridgeManager(getJsbridgemoduleService().createJsbridgeManager(), container, webView, webViewClient, webChromeClient, i, new ALambdaS914S0100000_30(this, 752));
        this.managerCollection.add(jsBridgeManager);
        return jsBridgeManager;
    }
}
