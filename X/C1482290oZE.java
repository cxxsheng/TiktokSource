package X;

import X.C1288310jWM;
import X.C1482290oZE;
import X.C1482350oZK;
import X.C21283018An;
import X.InterfaceC21283418Ar;
import Y.AFunctionS463S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.WebView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.browser.AnnieParamUtil;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.H5Service$provideCalendarMethod$1;
import com.bytedance.android.live.browser.utils.LiveBrowserDomainUtils;
import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import com.bytedance.android.live.browser.webview.IWebViewRecord;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.LiveAnnieFragment;
import com.bytedance.android.live.browser.webview.fragment.LiveAnnieXFragment;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveEventMonitorUtils;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.config.LiveInitSettingKeys;
import com.bytedance.android.livesdk.log.LogValueMapUtil;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.DesireInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor;
import com.bytedance.android.monitorV2.entity.FetchError;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.AFLambdaS364S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0oZE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482290oZE implements InterfaceC1481660oYD {
    public final CopyOnWriteArrayList<DialogFragment> LIZ = new CopyOnWriteArrayList<>();
    public final Map<String, BaseWebDialogFragment> LIZIZ = new LinkedHashMap();
    public final TokenCert LIZJ;
    public final TokenCert LIZLLL;
    public InterfaceC1426560n7L LJ;

    @Override // X.InterfaceC1481660oYD
    public final LiveAnnieXFragment LIZJ() {
        return new LiveAnnieXFragment();
    }

    @Override // X.InterfaceC1481660oYD
    public final LiveAnnieFragment LJI() {
        return new LiveAnnieFragment();
    }

    @Override // X.InterfaceC1481660oYD
    public final void LIZIZ() {
        C1GYW _livw_webview_monitor_config = LiveInitSettingKeys.get_LIVW_WEBVIEW_MONITOR_CONFIG();
        InterfaceC1482300oZF interfaceC1482300oZF = new InterfaceC1482300oZF() { // from class: X.0pjh
            @Override // X.InterfaceC1482300oZF
            public final void LIZ(WebView webView, String str, String method, int i, String str2) {
                Intrinsics.checkNotNullParameter(method, "method");
            }

            @Override // X.InterfaceC1482300oZF
            public final void LIZJ(IWebViewMonitorHelper.Config config) {
            }

            @Override // X.InterfaceC1482300oZF
            public final void initConfig(C1GXN c1gxn) {
            }

            @Override // X.InterfaceC1482300oZF
            public final IWebViewMonitorHelper.Config LIZIZ() {
                IWebViewMonitorHelper.Config configBuildConfig = WebViewMonitorHelper.getInstance().buildConfig();
                Intrinsics.checkNotNullExpressionValue(configBuildConfig, "buildConfig(...)");
                return configBuildConfig;
            }

            @Override // X.InterfaceC1482300oZF
            public final C1GXN buildConfig() {
                C1GXE.LJII.getClass();
                return new C1GXN();
            }
        };
        if (LiveInitSettingKeys.get_LIVE_WEBVIEW_USE_MONITOR()) {
            interfaceC1482300oZF = new InterfaceC1482300oZF() { // from class: X.0pjf
                public static final boolean LIZIZ;

                @Override // X.InterfaceC1482300oZF
                public final IWebViewMonitorHelper.Config LIZIZ() {
                    IWebViewMonitorHelper.Config configBuildConfig = WebViewMonitorHelper.getInstance().buildConfig();
                    configBuildConfig.setVirtualAID("88888");
                    return configBuildConfig;
                }

                @Override // X.InterfaceC1482300oZF
                public final C1GXN buildConfig() {
                    C1GXE.LJII.getClass();
                    C1GXN c1gxn = new C1GXN();
                    c1gxn.LIZ = "88888";
                    return c1gxn;
                }

                static {
                    Boolean boolLIZ = AnnieConfigSettingKeys.LIVE_HYBRID_USE_MONITOR_SAMPLE_RATE.LIZ();
                    Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                    LIZIZ = boolLIZ.booleanValue();
                }

                @Override // X.InterfaceC1482300oZF
                public final void LIZJ(IWebViewMonitorHelper.Config config) {
                    WebViewMonitorHelper.getInstance().initConfig(config);
                }

                @Override // X.InterfaceC1482300oZF
                public final void initConfig(C1GXN c1gxn) {
                    C1GXE.LJII.initConfig(c1gxn);
                }

                @Override // X.InterfaceC1482300oZF
                public final void LIZ(WebView webView, String str, String method, int i, String str2) {
                    Intrinsics.checkNotNullParameter(method, "method");
                    Object objValueOf = 0;
                    if (str2 != null) {
                        try {
                            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str2, "InternalErrorCode=", 0, false, 6, (Object) null);
                            String strSubstring = str2.substring(iLastIndexOf$default + 18, StringsKt__StringsKt.indexOf$default((CharSequence) str2, ',', iLastIndexOf$default, false, 4, (Object) null));
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            objValueOf = Integer.valueOf(Integer.parseInt(strSubstring));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.moi.liv342", "trgercodfme", "java/lang/Throwable", ProfileManager.VERSION);
                            Object objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                                objValueOf = objCreateFailure;
                            }
                            objValueOf = (Number) objValueOf;
                        }
                    }
                    if (LIZIZ) {
                        FetchError fetchError = new FetchError();
                        fetchError.url = str;
                        fetchError.LIZ = i;
                        Intrinsics.checkNotNull(objValueOf, "null cannot be cast to non-null type kotlin.Int");
                        fetchError.requestErrorCode = ((Integer) objValueOf).intValue();
                        fetchError.requestErrorMsg = str2;
                        fetchError.method = method;
                        WebViewMonitorHelper.getInstance().handleFetchError(webView, fetchError);
                        return;
                    }
                    C1527180pjd c1527180pjd = new C1527180pjd();
                    c1527180pjd.LIZIZ = str;
                    c1527180pjd.LIZJ = i;
                    Intrinsics.checkNotNull(objValueOf, "null cannot be cast to non-null type kotlin.Int");
                    c1527180pjd.LIZLLL = ((Integer) objValueOf).intValue();
                    c1527180pjd.LJ = str2;
                    c1527180pjd.LIZ = method;
                    C1GXE.LJII.handleFetchError(webView, c1527180pjd);
                }
            };
        }
        IWebViewMonitorHelper.Config configLIZIZ = interfaceC1482300oZF.LIZIZ();
        configLIZIZ.setBid("webcast_cn_container");
        configLIZIZ.setIsNeedMonitor(_livw_webview_monitor_config.LJII());
        configLIZIZ.LIZLLL = LiveInitSettingKeys.get_WEBVIEW_MONITOR_SLARDAR_SWITCH_SET();
        InterfaceC1482300oZF interfaceC1482300oZF2 = C1527210pjg.LIZ;
        if (LiveInitSettingKeys.get_LIVE_WEBVIEW_USE_MONITOR()) {
            interfaceC1482300oZF2 = C1527190pje.LIZ;
        }
        interfaceC1482300oZF2.LIZJ(configLIZIZ);
    }

    @Override // X.InterfaceC1481660oYD
    public final void LJII() {
        Iterator<DialogFragment> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().dismissAllowingStateLoss();
        }
        this.LIZ.clear();
    }

    public C1482290oZE() {
        TokenCert.Companion companion = TokenCert.Companion;
        this.LIZJ = companion.with("bpea-live_webService_request_calendar_permission");
        this.LIZLLL = companion.with("bpea-live_webService_request_calendar_write_permission");
        BrowserServiceImpl.Companion.getClass();
        C1455140nrR c1455140nrR = (C1455140nrR) BrowserServiceImpl.diComponent;
        c1455140nrR.getClass();
        InterfaceC1426560n7L interfaceC1426560n7L = c1455140nrR.LIZ.LIZJ.get();
        this.LJ = interfaceC1426560n7L;
        InterfaceC1426560n7L interfaceC1426560n7L2 = null;
        if (interfaceC1426560n7L == null) {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeService");
            interfaceC1426560n7L = null;
        }
        interfaceC1426560n7L.registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.0abi
            @Override // X.AbstractC1419370mvk
            public final Map<String, IJavaMethod> LIZIZ(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                C942730aWy c942730aWy = new C942730aWy(new WeakReference(manager.getActivity()));
                c942730aWy.b = new WeakReference<>(manager.LIZ());
                return MapsKt__MapsKt.mapOf(TuplesKt.to("openHotsoon", new C942730aWy(new WeakReference(manager.getActivity()))), TuplesKt.to("openLive", c942730aWy));
            }
        }).subscribe();
        InterfaceC1426560n7L interfaceC1426560n7L3 = this.LJ;
        if (interfaceC1426560n7L3 != null) {
            interfaceC1426560n7L2 = interfaceC1426560n7L3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("jsBridgeService");
        }
        interfaceC1426560n7L2.LIZIZ(C1421400mz1.LIZ).subscribe();
    }

    @Override // X.InterfaceC1481660oYD
    public final void LIZ() {
        InterfaceC1482300oZF interfaceC1482300oZF;
        C1GYW _livw_webview_monitor_config = LiveInitSettingKeys.get_LIVW_WEBVIEW_MONITOR_CONFIG();
        InterfaceC1482300oZF interfaceC1482300oZF2 = C1527210pjg.LIZ;
        if (LiveInitSettingKeys.get_LIVE_WEBVIEW_USE_MONITOR()) {
            interfaceC1482300oZF = C1527190pje.LIZ;
        } else {
            interfaceC1482300oZF = interfaceC1482300oZF2;
        }
        C1GXN c1gxnBuildConfig = interfaceC1482300oZF.buildConfig();
        C936940aNd c936940aNd = new ITTLiveWebViewMonitor() { // from class: X.0aNd
            @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor
            public final void monitorStatusAndDuration(String str, int i, JSONObject jSONObject, JSONObject jSONObject2) {
                InterfaceC936920aNb interfaceC936920aNbLJIIIZ;
                if (!LiveEventMonitorUtils.LIZ(str) && (interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ()) != null) {
                    interfaceC936920aNbLJIIIZ.monitorStatusAndDuration(str, i, jSONObject, jSONObject2);
                }
            }
        };
        c1gxnBuildConfig.LJII = c936940aNd;
        c1gxnBuildConfig.LJI = new C1GXR(c936940aNd);
        c1gxnBuildConfig.LJIILJJIL = _livw_webview_monitor_config.LJII();
        c1gxnBuildConfig.LJIIIIZZ = LiveInitSettingKeys.get_WEBVIEW_MONITOR_SLARDAR_SWITCH_SET();
        c1gxnBuildConfig.LIZIZ = C1GXY.LJJIII();
        c1gxnBuildConfig.LJIIZILJ = _livw_webview_monitor_config.LJI();
        c1gxnBuildConfig.LJIIIZ = _livw_webview_monitor_config.LJFF();
        c1gxnBuildConfig.LJIIJJI = _livw_webview_monitor_config.LIZJ();
        if (LiveInitSettingKeys.get_LIVE_WEBVIEW_USE_MONITOR()) {
            interfaceC1482300oZF2 = C1527190pje.LIZ;
        }
        interfaceC1482300oZF2.initConfig(c1gxnBuildConfig);
    }

    @Override // X.InterfaceC1481660oYD
    public final IWebViewRecord LJFF(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        throw new UnsupportedOperationException("主线直播不支持");
    }

    @Override // X.InterfaceC1481660oYD
    public final C1407970mdM createBrowserFragment(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return new C1407970mdM(bundle);
    }

    @Override // X.InterfaceC1481660oYD
    public final C1407970mdM createSimpleBrowserFragment(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return new C1407970mdM(bundle);
    }

    @Override // X.InterfaceC1481660oYD
    public final boolean LIZLLL(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return InterfaceC919020Zuj.LIZ.getValue().LIZ(url);
    }

    @Override // X.InterfaceC1481660oYD
    public final String appendCommonParams(String str) {
        long id;
        String ownerUserIdString;
        String secUid;
        String log_pb;
        String requestId;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z;
        String str7;
        Map<String, String> value;
        String str8;
        String str9;
        String str10;
        String str11;
        String url = str;
        Intrinsics.checkNotNullParameter(url, "url");
        RoomContext.R9.getClass();
        Room value2 = null;
        RoomContext roomContextLIZ = C04YG.LIZ(0L, null);
        if (roomContextLIZ != null && (value2 = roomContextLIZ.getRoom().getValue()) != null) {
            id = value2.getId();
        } else {
            id = 0;
        }
        String str12 = "0";
        if (value2 == null) {
            ownerUserIdString = "0";
        } else {
            ownerUserIdString = value2.getOwnerUserIdString();
        }
        String str13 = "";
        if (value2 == null) {
            secUid = String.valueOf(ownerUserIdString);
        } else if (value2.getOwner() == null) {
            secUid = "";
        } else {
            secUid = value2.getOwner().getSecUid();
        }
        String currentUserIdStr = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr();
        String secUid2 = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecUid();
        if (value2 == null) {
            log_pb = "";
            requestId = "";
        } else {
            log_pb = value2.getLog_pb();
            requestId = value2.getRequestId();
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (!(filter instanceof C274770Aj2)) {
            str2 = "";
            str3 = "";
            str4 = "";
            str5 = "";
            str6 = "";
        } else {
            AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
            if (!abstractC1816306xC.LIZ.containsKey("enter_from")) {
                str10 = "";
            } else {
                str10 = abstractC1816306xC.LIZ.get("enter_from");
            }
            if (!abstractC1816306xC.LIZ.containsKey("source")) {
                str11 = "";
            } else {
                str11 = abstractC1816306xC.LIZ.get("source");
            }
            if (!abstractC1816306xC.LIZ.containsKey("action_type")) {
                str4 = "";
            } else {
                str4 = abstractC1816306xC.LIZ.get("action_type");
            }
            if (!abstractC1816306xC.LIZ.containsKey("video_id")) {
                str5 = "";
            } else {
                str5 = abstractC1816306xC.LIZ.get("video_id");
            }
            if (!abstractC1816306xC.LIZ.containsKey("gd_label")) {
                str6 = "";
            } else {
                str6 = abstractC1816306xC.LIZ.get("gd_label");
            }
            Map<String, String> map = abstractC1816306xC.LIZ;
            LogValueMapUtil.dataMapping(str10, str11, map);
            str3 = map.get("enter_from_merge");
            str2 = map.get("enter_method");
        }
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter2 instanceof C921690Zz2) {
            str13 = ((AbstractC1816306xC) filter2).LIZ.get("lottery_id");
        }
        Uri uri = Uri.parse(url);
        List list = (List) LiveBrowserDomainUtils.LIZ.getValue();
        if (uri.getHost() != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AnonymousClass0256.LIZ(uri.getHost(), (String) it.next())) {
                    z = true;
                    break;
                }
            }
            z = false;
            HashMap map2 = new HashMap();
            map2.put("url", url);
            map2.put("safeJsbHostList", list);
            C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_webview_jsb_safe_host"), 1, map2);
        } else {
            z = false;
            HashMap map22 = new HashMap();
            map22.put("url", url);
            map22.put("safeJsbHostList", list);
            C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_webview_jsb_safe_host"), 1, map22);
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (z && queryParameterNames != null) {
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            if (!queryParameterNames.contains("room_id") && id != 0) {
                builderBuildUpon.appendQueryParameter("room_id", String.valueOf(id));
            }
            if (!queryParameterNames.contains("anchor_id") && UserIdCompat.CC.isValidUid(ownerUserIdString)) {
                builderBuildUpon.appendQueryParameter("anchor_id", String.valueOf(ownerUserIdString));
            }
            if (!queryParameterNames.contains("sec_anchor_id")) {
                builderBuildUpon.appendQueryParameter("sec_anchor_id", secUid);
            }
            if (!queryParameterNames.contains("user_id")) {
                builderBuildUpon.appendQueryParameter("user_id", String.valueOf(currentUserIdStr));
            }
            if (!queryParameterNames.contains("sec_user_id")) {
                builderBuildUpon.appendQueryParameter("sec_user_id", secUid2);
            }
            if (!queryParameterNames.contains("enter_from_merge")) {
                builderBuildUpon.appendQueryParameter("enter_from_merge", str3);
            }
            if (!queryParameterNames.contains("enter_method")) {
                builderBuildUpon.appendQueryParameter("enter_method", str2);
            }
            if (!queryParameterNames.contains("action_type")) {
                builderBuildUpon.appendQueryParameter("action_type", str4);
            }
            if (!queryParameterNames.contains("log_pb") && !TextUtils.isEmpty(log_pb)) {
                builderBuildUpon.appendQueryParameter("log_pb", log_pb);
            }
            if (!queryParameterNames.contains("request_id") && !TextUtils.isEmpty(requestId)) {
                builderBuildUpon.appendQueryParameter("request_id", requestId);
            }
            if (!queryParameterNames.contains("video_id") && !TextUtils.isEmpty(str5)) {
                builderBuildUpon.appendQueryParameter("video_id", str5);
            }
            if (!queryParameterNames.contains("action_type") && !TextUtils.isEmpty(str4)) {
                builderBuildUpon.appendQueryParameter("action_type", str4);
            }
            if (!queryParameterNames.contains("gd_label") && !TextUtils.isEmpty(str6)) {
                builderBuildUpon.appendQueryParameter("gd_label", str6);
            }
            if (!queryParameterNames.contains("lottery_id") && !TextUtils.isEmpty(str13)) {
                builderBuildUpon.appendQueryParameter("lottery_id", str13);
            }
            if (value2 != null) {
                if (!queryParameterNames.contains("allow_gift")) {
                    if (!value2.allowGift()) {
                        str9 = "0";
                    } else {
                        str9 = ProfileManager.VERSION;
                    }
                    builderBuildUpon.appendQueryParameter("allow_gift", str9);
                }
                if (!queryParameterNames.contains("allow_exchange")) {
                    InterfaceC21162017kt interfaceC21162017kt = (InterfaceC21162017kt) C21161317km.a.getService(InterfaceC21162017kt.class);
                    if (interfaceC21162017kt == null || !interfaceC21162017kt.LIZJ()) {
                        str8 = "0";
                    } else {
                        str8 = ProfileManager.VERSION;
                    }
                    builderBuildUpon.appendQueryParameter("allow_exchange", str8);
                }
                DesireInfo desireInfo = value2.desireInfo;
                if (desireInfo != null && desireInfo.desireIdStr != null && !queryParameterNames.contains("desire_id")) {
                    builderBuildUpon.appendQueryParameter("desire_id", value2.desireInfo.desireIdStr);
                }
                if (!queryParameterNames.contains("is_paidlive")) {
                    if (value2.isPaidRoom()) {
                        str12 = ProfileManager.VERSION;
                    }
                    builderBuildUpon.appendQueryParameter("is_paidlive", str12);
                }
            }
            if (roomContextLIZ != null && (value = roomContextLIZ.Wl1().getValue()) != null) {
                for (Map.Entry<String, String> entry : value.entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
                }
            }
            LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
            builderBuildUpon.appendQueryParameter("currency_name", liveCoinConfigUtils.getCurrencyDesc());
            builderBuildUpon.appendQueryParameter("short_currency_name", liveCoinConfigUtils.getCurrency());
            builderBuildUpon.appendQueryParameter("currency_full_name", liveCoinConfigUtils.getCurrencyFullDesc());
            builderBuildUpon.appendQueryParameter("point_name", liveCoinConfigUtils.getPoint());
            builderBuildUpon.appendQueryParameter("recharge_desc", C633220Olp.LIZ());
            if (value2 != null && value2.isMergeVSRoom()) {
                builderBuildUpon.appendQueryParameter("vs_is_merge", ProfileManager.VERSION);
                if (roomContextLIZ.LJJJJZI().getValue().booleanValue()) {
                    str7 = "portrait";
                } else {
                    str7 = "landscape";
                }
                builderBuildUpon.appendQueryParameter("vs_screen_type", str7);
                for (Map.Entry<String, String> entry2 : AnnieParamUtil.LJIIIIZZ().entrySet()) {
                    builderBuildUpon.appendQueryParameter(entry2.getKey(), entry2.getValue());
                }
            }
            InterfaceC1725406iX interfaceC1725406iXLIZLLL = C1756906nc.LIZLLL(null);
            if (interfaceC1725406iXLIZLLL != null) {
                ReplayDataContext replayDataContext = (ReplayDataContext) interfaceC1725406iXLIZLLL;
                if (replayDataContext.getEpisode().getValue() != null) {
                    for (Map.Entry entry3 : ((HashMap) AnonymousClass0758.LIZ(replayDataContext.getEpisode().getValue()).LIZ()).entrySet()) {
                        builderBuildUpon.appendQueryParameter((String) entry3.getKey(), (String) entry3.getValue());
                    }
                }
            }
            url = builderBuildUpon.build().toString();
        }
        Intrinsics.checkNotNullExpressionValue(url, "appendLiveCommonParam(...)");
        return url;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0oYA] */
    @Override // X.InterfaceC1481660oYD
    public final C1481630oYA LJ(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        return new IFullScreenWebPageBuilder(context, url) { // from class: X.0oYA
            public final Context LIZ;
            public final String LIZIZ;
            public String LIZJ;
            public boolean LIZLLL;
            public boolean LJ;
            public boolean LJFF;
            public String LJI;
            public String LJII;
            public boolean LJIIIIZZ;
            public boolean LJIIIZ;
            public int LJIIJ;
            public boolean LJIIJJI;
            public boolean LJIIL;
            public boolean LJIILIIL;
            public boolean LJIILJJIL;
            public String LJIILL;
            public String LJIILLIIL;
            public boolean LJIIZILJ;
            public boolean LJIJ;
            public boolean LJIJI;
            public InterfaceC1481680oYF LJIJJ;

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setRotate(boolean z) {
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final void jump() {
                Bundle bundle = new Bundle();
                bundle.putBoolean("is_fullscreen", true);
                bundle.putBoolean("hide_nav_bar", this.LIZLLL);
                bundle.putBoolean("hide_status_bar", this.LJ);
                bundle.putBoolean("trans_status_bar", this.LJIILIIL);
                bundle.putBoolean("hide_system_video_poster", this.LJIIIZ);
                bundle.putString(MiPushMessage.KEY_TITLE, this.LIZJ);
                bundle.putBoolean("show_progress", this.LJFF);
                bundle.putBoolean("bundle_user_webview_title", true);
                bundle.putString("status_bar_color", this.LJI);
                bundle.putString("status_bar_bg_color", this.LJII);
                bundle.putInt("bundle_web_view_background_color", C1621630sBy.LJ(R.color.__res_0x7f061cc7));
                bundle.putInt("request_code", this.LJIIJ);
                bundle.putBoolean("show_back", this.LJIIL);
                bundle.putBoolean("enable_share", this.LJIIJJI);
                bundle.putString("is_external_scene", this.LJIILL);
                bundle.putBoolean("is_external_url", this.LJIILJJIL);
                bundle.putString("original_scheme", this.LJIILLIIL);
                bundle.putBoolean("support_exchange_theme", this.LJIIIIZZ);
                bundle.putBoolean("use_annie", this.LJIIZILJ);
                bundle.putBoolean("use_anniex_container", this.LJIJ);
                bundle.putBoolean("disable_bounces", this.LJIJI);
                ((IMiddlewareRoomService) ServiceManager.LJIIJ(IRoomService.class)).setOnNeedMuteAudioFullPage(true);
                ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).openLiveBrowser(this.LIZIZ, bundle, this.LIZ);
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setDisableBounces(boolean z) {
                this.LJIJI = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setEnableShare(boolean z) {
                this.LJIIJJI = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setHideNavBar(boolean z) {
                this.LIZLLL = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setHidePoster(boolean z) {
                this.LJIIIZ = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setHideStatusBar(boolean z) {
                this.LJ = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setRequestCode(int i) {
                this.LJIIJ = i;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setShowBack(boolean z) {
                this.LJIIL = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setShowProgress(boolean z) {
                this.LJFF = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setStatusBarBgColor(String str) {
                this.LJII = str;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setStatusBarTextColor(String str) {
                this.LJI = str;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setSupportExchangeTheme(boolean z) {
                this.LJIIIIZZ = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setTitle(String str) {
                this.LIZJ = str;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setTransparentStatusBar(boolean z) {
                this.LJIILIIL = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setUseAnnie(boolean z) {
                this.LJIIZILJ = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setUseAnnieXContainer(boolean z) {
                this.LJIJ = z;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setOriginalScheme(String oriScheme) {
                Intrinsics.checkNotNullParameter(oriScheme, "oriScheme");
                this.LJIILLIIL = oriScheme;
                return this;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final IFullScreenWebPageBuilder setIsOutUrlAndScene(boolean z, String str) {
                this.LJIILJJIL = z;
                this.LJIILL = str;
                return this;
            }

            {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(url, "url");
                this.LIZ = context;
                this.LIZIZ = url;
                BrowserServiceImpl.Companion.getClass();
                C1455140nrR c1455140nrR = (C1455140nrR) BrowserServiceImpl.diComponent;
                c1455140nrR.getClass();
                InterfaceC1481680oYF interfaceC1481680oYF = c1455140nrR.LIZ.LIZIZ.get();
                Intrinsics.checkNotNullParameter(interfaceC1481680oYF, "<set-?>");
                this.LJIJJ = interfaceC1481680oYF;
            }

            @Override // com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder
            public final void jump(WebHybridParamVo webHybridParamVo, Bundle bundle) {
                Bundle bundle2;
                BaseHybridParamVo commonHybridParam;
                boolean useAnnie;
                if (bundle != null) {
                    bundle2 = new Bundle(bundle);
                } else {
                    bundle2 = new Bundle();
                }
                bundle2.putParcelable("hybrid_web_vo", webHybridParamVo);
                if (webHybridParamVo != null) {
                    commonHybridParam = webHybridParamVo.getCommonHybridParam();
                } else {
                    commonHybridParam = null;
                }
                bundle2.putParcelable("hybrid_pop_vo", commonHybridParam);
                bundle2.putString("original_scheme", this.LJIILLIIL);
                if (webHybridParamVo != null) {
                    useAnnie = webHybridParamVo.getUseAnnie();
                } else {
                    useAnnie = this.LJIIZILJ;
                }
                bundle2.putBoolean("use_annie", useAnnie);
                bundle2.putBoolean("create_by_router", true);
                bundle2.putLong("container_init_start_time", System.currentTimeMillis());
                ((IMiddlewareRoomService) ServiceManager.LJIIJ(IRoomService.class)).setOnNeedMuteAudioFullPage(true);
                ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).openLiveBrowser(this.LIZIZ, bundle2, this.LIZ);
            }
        };
    }

    @Override // X.InterfaceC1481660oYD
    public final String appendFeedCommonParams(String str, IRoom room) {
        long id;
        String ownerUserIdString;
        String secUid;
        String log_pb;
        boolean z;
        String str2;
        String str3;
        String url = str;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(room, "room");
        Room room2 = (Room) ModelUtilsKt.LIZ(Room.class, room);
        if (room2 == null) {
            id = 0;
        } else {
            id = room2.getId();
        }
        String str4 = "0";
        if (room2 == null) {
            ownerUserIdString = "0";
        } else {
            ownerUserIdString = room2.getOwnerUserIdString();
        }
        String requestId = "";
        if (room2 == null) {
            secUid = String.valueOf(ownerUserIdString);
        } else if (room2.getOwner() == null) {
            secUid = "";
        } else {
            secUid = room2.getOwner().getSecUid();
        }
        String currentUserIdStr = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUserIdStr();
        String secUid2 = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getSecUid();
        if (room2 == null) {
            log_pb = "";
        } else {
            log_pb = room2.getLog_pb();
            requestId = room2.getRequestId();
        }
        Uri uri = Uri.parse(url);
        List list = (List) LiveBrowserDomainUtils.LIZ.getValue();
        if (uri.getHost() != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (AnonymousClass0256.LIZ(uri.getHost(), (String) it.next())) {
                    z = true;
                    break;
                }
            }
            z = false;
            HashMap map = new HashMap();
            map.put("url", url);
            map.put("safeJsbHostList", list);
            C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_webview_jsb_safe_host"), 1, map);
        } else {
            z = false;
            HashMap map2 = new HashMap();
            map2.put("url", url);
            map2.put("safeJsbHostList", list);
            C936910aNa.LJII(C1461700o21.LIZIZ("ttlive_webview_jsb_safe_host"), 1, map2);
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (z && queryParameterNames != null) {
            Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
            if (!queryParameterNames.contains("room_id") && id != 0) {
                builderBuildUpon.appendQueryParameter("room_id", String.valueOf(id));
            }
            if (!queryParameterNames.contains("anchor_id") && UserIdCompat.CC.isValidUid(ownerUserIdString)) {
                builderBuildUpon.appendQueryParameter("anchor_id", String.valueOf(ownerUserIdString));
            }
            if (!queryParameterNames.contains("sec_anchor_id")) {
                builderBuildUpon.appendQueryParameter("sec_anchor_id", secUid);
            }
            if (!queryParameterNames.contains("user_id")) {
                builderBuildUpon.appendQueryParameter("user_id", String.valueOf(currentUserIdStr));
            }
            if (!queryParameterNames.contains("sec_user_id")) {
                builderBuildUpon.appendQueryParameter("sec_user_id", secUid2);
            }
            if (!queryParameterNames.contains("log_pb") && !TextUtils.isEmpty(log_pb)) {
                builderBuildUpon.appendQueryParameter("log_pb", log_pb);
            }
            if (!queryParameterNames.contains("request_id") && !TextUtils.isEmpty(requestId)) {
                builderBuildUpon.appendQueryParameter("request_id", requestId);
            }
            if (room2 != null) {
                if (!queryParameterNames.contains("allow_gift")) {
                    if (!room2.allowGift()) {
                        str3 = "0";
                    } else {
                        str3 = ProfileManager.VERSION;
                    }
                    builderBuildUpon.appendQueryParameter("allow_gift", str3);
                }
                if (!queryParameterNames.contains("allow_exchange")) {
                    InterfaceC21162017kt interfaceC21162017kt = (InterfaceC21162017kt) C21161317km.a.getService(InterfaceC21162017kt.class);
                    if (interfaceC21162017kt == null || !interfaceC21162017kt.LIZJ()) {
                        str2 = "0";
                    } else {
                        str2 = ProfileManager.VERSION;
                    }
                    builderBuildUpon.appendQueryParameter("allow_exchange", str2);
                }
                DesireInfo desireInfo = room2.desireInfo;
                if (desireInfo != null && desireInfo.desireIdStr != null && !queryParameterNames.contains("desire_id")) {
                    builderBuildUpon.appendQueryParameter("desire_id", room2.desireInfo.desireIdStr);
                }
                if (!queryParameterNames.contains("is_paidlive")) {
                    if (room2.isPaidRoom()) {
                        str4 = ProfileManager.VERSION;
                    }
                    builderBuildUpon.appendQueryParameter("is_paidlive", str4);
                }
            }
            LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
            builderBuildUpon.appendQueryParameter("currency_name", liveCoinConfigUtils.getCurrencyDesc());
            builderBuildUpon.appendQueryParameter("short_currency_name", liveCoinConfigUtils.getCurrency());
            builderBuildUpon.appendQueryParameter("currency_full_name", liveCoinConfigUtils.getCurrencyFullDesc());
            builderBuildUpon.appendQueryParameter("point_name", liveCoinConfigUtils.getPoint());
            builderBuildUpon.appendQueryParameter("recharge_desc", C633220Olp.LIZ());
            url = builderBuildUpon.build().toString();
        }
        Intrinsics.checkNotNullExpressionValue(url, "appendFeedCommonParam(...)");
        return url;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.live.browser.H5Service$provideCalendarMethod$1] */
    @Override // X.InterfaceC1481660oYD
    public final H5Service$provideCalendarMethod$1 LJIIIIZZ(final Context context, final PublishSubject permissionResponse, final Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionResponse, "permissionResponse");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new BaseStatefulMethod.Provider() { // from class: com.bytedance.android.live.browser.H5Service$provideCalendarMethod$1
            /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.android.live.browser.H5Service$provideCalendarMethod$1$1] */
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                Context context2 = context;
                final PublishSubject<Pair<Integer, int[]>> publishSubject = permissionResponse;
                final Fragment fragment2 = fragment;
                final C1482290oZE c1482290oZE = this;
                return new C21283018An(context2, new InterfaceC21283418Ar() { // from class: com.bytedance.android.live.browser.H5Service$provideCalendarMethod$1.1
                    @Override // X.InterfaceC21283418Ar
                    public final Single<int[]> LIZ() {
                        Single<int[]> singleFirstOrError = publishSubject.filter(new C1482350oZK(AFLambdaS359S0000000_7.get$arr$(41))).map(new AFunctionS463S0100000_30((Function1) AFLambdaS364S0000000_11.get$arr$(2), 25)).firstOrError();
                        Intrinsics.checkNotNullExpressionValue(singleFirstOrError, "firstOrError(...)");
                        try {
                            C1288310jWM.LIZ(fragment2, (String[]) CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_CALENDAR").toArray(new String[0]), c1482290oZE.LIZLLL);
                            return singleFirstOrError;
                        } catch (BPEAException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.H5Service$provideCalendarMethod$1$1", "requestWriteCalendarPermission", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                            ALogger.e("H5SERVICE", e);
                            return singleFirstOrError;
                        }
                    }

                    @Override // X.InterfaceC21283418Ar
                    public final Single<int[]> LIZIZ() {
                        Single<int[]> singleFirstOrError = publishSubject.filter(new C1482350oZK(AFLambdaS359S0000000_7.get$arr$(40))).map(new AFunctionS463S0100000_30((Function1) AFLambdaS364S0000000_11.get$arr$(1), 25)).firstOrError();
                        Intrinsics.checkNotNullExpressionValue(singleFirstOrError, "firstOrError(...)");
                        try {
                            C1288310jWM.LIZ(fragment2, (String[]) CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_CALENDAR", "android.permission.WRITE_CALENDAR"}).toArray(new String[0]), c1482290oZE.LIZJ);
                            return singleFirstOrError;
                        } catch (BPEAException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.H5Service$provideCalendarMethod$1$1", "requestCalendarPermission", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                            ALogger.e("H5SERVICE", e);
                            return singleFirstOrError;
                        }
                    }
                });
            }
        };
    }
}
