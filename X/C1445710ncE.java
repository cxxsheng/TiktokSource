package X;

import Y.ADListenerS714S0100000_30;
import Y.AObjectS167S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.LiveCameraResManager;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.model.Challenge;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.business.IHostLiveLocalLife;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdk.room.service.ExternalFunctionInjectorService;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.config.FastStartLiveConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.eventbus.LiveRealStartEvent;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0ncE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445710ncE extends StartLiveWidgetBase {
    public final FastStartLiveConfig F;
    public final TransmitHandler G;
    public int H;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public LiveDialog f3336J;
    public boolean K;
    public boolean L;
    public InterfaceC1417500msj M;
    public final TokenCert N;

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final String Kh() {
        return "h5";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "EnterBroadcastWidget";
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase, X.AbstractC1421000myN, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final boolean Uh() {
        return this.F.isAutoEnterBroadcast();
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final InterfaceC1417500msj Qh() {
        this.M = new InterfaceC1417500msj() { // from class: X.0mvl
            @Override // X.InterfaceC1417500msj
            public final void onCancel() {
            }

            @Override // X.InterfaceC1417500msj
            public final void LIZ() {
                this.LIZ.Hh();
            }

            @Override // X.InterfaceC1417500msj
            public final void LIZIZ(LiveRealStartEvent liveRealStartEvent) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVerifySuccess in ");
                this.LIZ.getClass();
                sb.append("EnterBroadcastWidget");
                ALogger.e("IStartLiveVerifyCallback", StringBuilderCache.release(sb));
                if (liveRealStartEvent != null && liveRealStartEvent.LIZIZ()) {
                    this.LIZ.zh("live_take_page");
                }
            }

            @Override // X.InterfaceC1417500msj
            public final void LIZJ(HashMap<String, String> map) {
                if (Intrinsics.areEqual(map.get("current_type"), "2")) {
                    HashMap<String, String> value = this.LIZ.Oh().fm1().getValue();
                    if (value != null && !value.isEmpty() && !Intrinsics.areEqual(value.get("live_agreement"), "0")) {
                        this.LIZ.Oh().mc1();
                        return;
                    } else {
                        this.LIZ.Oh().fm1().setValue(map);
                        return;
                    }
                }
                this.LIZ.Oh().fm1().setValue(map);
                this.LIZ.Oh().mc1();
            }

            @Override // X.InterfaceC1417500msj
            public final void LIZLLL(C1417240msJ c1417240msJ) {
                Integer numValueOf;
                Integer numValueOf2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVerifySuccess in ");
                this.LIZ.getClass();
                sb.append("EnterBroadcastWidget");
                sb.append(", certstatus = ");
                C1417220msH c1417220msH = c1417240msJ.LIZ;
                Integer numValueOf3 = null;
                if (c1417220msH != null) {
                    numValueOf = Integer.valueOf(c1417220msH.LIZ);
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", manualStatus = ");
                C1417220msH c1417220msH2 = c1417240msJ.LIZ;
                if (c1417220msH2 != null) {
                    numValueOf2 = Integer.valueOf(c1417220msH2.LIZIZ);
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(", ageRange = ");
                C1417220msH c1417220msH3 = c1417240msJ.LIZ;
                if (c1417220msH3 != null) {
                    numValueOf3 = Integer.valueOf(c1417220msH3.LIZJ);
                }
                sb.append(numValueOf3);
                ALogger.e("IStartLiveVerifyCallback", StringBuilderCache.release(sb));
                if (c1417240msJ.LIZ()) {
                    this.LIZ.zh("live_take_page");
                }
            }
        };
        return (InterfaceC1417500msj) C02OF.LIZ(this.M);
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final void Hh() {
        if (this.F.isTransparentPageForSchema()) {
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ((Activity) context).finish();
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final void Fh() {
        ((C639520Ovz) ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).startLiveManager()).LIZ();
        ((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).finishLivePlayActivity();
        C187O.LIZJ().LIZIZ();
        if (this.F.isAutoFinishOnLiveStarted()) {
            super.Fh();
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final String Jh() throws Resources.NotFoundException {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = Oh().vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.ACQUAINTANCE) {
            String string = this.context.getResources().getString(R.string.__res_0x7f1194c2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return super.Jh();
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final String Lh() {
        Integer propsActivityType;
        PreviewSourceParam value = Oh().Vl1().getValue();
        if (value != null && (propsActivityType = value.getPropsActivityType()) != null && propsActivityType.intValue() == 1) {
            return "正在创建直播间";
        }
        return null;
    }

    public final void zi() {
        if (this.context == null || this.L) {
            return;
        }
        this.L = true;
        NewPluginType.LiveResource.preload();
        if (this.f3336J == null) {
            LiveDialog.Builder builder = new LiveDialog.Builder(this.context, 2);
            builder.LIZ.LJIIIIZZ = new ADListenerS714S0100000_30(this, 24);
            this.f3336J = builder.LJII();
        }
        LiveCameraResManager.INST.isLoadedRes.observe(this, new AObjectS167S0100000_30(this, 86));
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws IllegalAccessException, IllegalArgumentException {
        IUser currentUser;
        Integer numLIZ;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        super.onCreate();
        NewBroadcastMonitor.LJII();
        IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
        if (iHostCommerceServiceLive != null) {
            iHostCommerceServiceLive.callInjection();
        }
        ExternalFunctionInjectorService.Companion.getClass();
        C1772406q7.LIZ("EnterBroadcastWidget");
        if (ServiceManager.getService(IHostLiveAd.class) != null) {
            ((IHostLiveAd) ServiceManager.LJIIJ(IHostLiveAd.class)).callInjectMessage();
        }
        if (ServiceManager.getService(IHostLiveLocalLife.class) != null) {
            ((IHostLiveLocalLife) ServiceManager.LJIIJ(IHostLiveLocalLife.class)).callInjectMessage();
        }
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        if ((currentUser instanceof User) && ((User) currentUser).getSecret() == 1) {
            this.K = true;
        }
        if (C197309121o.LJ(this.context, "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION") && (numLIZ = LivePluginProperties.LIVE_PREVIEW_LOCATION_SHOW_STATE.LIZ()) != null && numLIZ.intValue() == 1) {
            Oh().xl1().setValue(Boolean.valueOf(!this.K));
        } else {
            Oh().xl1().setValue(Boolean.FALSE);
        }
    }

    public final boolean v7() throws JSONException {
        NewPluginType newPluginType = NewPluginType.LiveResource;
        boolean zIsInstalled = newPluginType.isInstalled();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInstalled = ");
        sb.append(zIsInstalled);
        ALogger.e("EnterBroadcastWidget", StringBuilderCache.release(sb));
        if (!zIsInstalled) {
            C936910aNa.LJIIIIZZ("ttlive_anchor_plugin_load_all", 1, null);
            if (!NetworkUtils.LJ(this.context)) {
                C1478810oTc.LIZ(this.context, R.string.__res_0x7f11947e);
                Hh();
                return false;
            }
            if (NetworkUtils.LIZIZ(this.context, this.N) == NetworkUtils.NetworkType.MOBILE_2G) {
                C1478810oTc.LIZ(this.context, R.string.__res_0x7f11a7c5);
                Hh();
                return false;
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_take_page_plugin_load");
            long jCurrentTimeMillis = System.currentTimeMillis();
            ALogger.e("EnterBroadcastWidget", "checkInstall");
            newPluginType.checkInstall(this.context, new C1445740ncH(this, jCurrentTimeMillis));
            return zIsInstalled;
        }
        C936910aNa.LJIIIIZZ("ttlive_anchor_plugin_load_all", 0, null);
        newPluginType.load(this.context, true);
        LiveCameraResManager liveCameraResManager = LiveCameraResManager.INST;
        if (liveCameraResManager.isLoadedRes()) {
            liveCameraResManager.loadResources();
            return zIsInstalled;
        }
        zi();
        return false;
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final Bundle Dh(String str) {
        Bundle bundleDh = super.Dh(str);
        if (Oh().Nl1().getValue().intValue() == 1) {
            bundleDh.putBoolean("is_half_screen", true);
        }
        return bundleDh;
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final void Sh(StartLiveViewModel context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.Sh(context);
        Context context2 = this.context;
        Intrinsics.checkNotNullExpressionValue(context2, "context");
        context.ri1(context2, Nh());
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final void si(String str) {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = Oh().vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.ACQUAINTANCE) {
            ToastUtil.centerToast(str);
        } else {
            Oh().mk1();
        }
    }

    public C1445710ncE(FastStartLiveConfig fastStartLiveConfig) {
        Intrinsics.checkNotNullParameter(fastStartLiveConfig, "fastStartLiveConfig");
        this.F = fastStartLiveConfig;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EnterBroadcastWidget_<init>_mainHandler");
        this.G = transmitHandler;
        this.N = TokenCert.Companion.with("bpea-live_start_live_load_resource_enter_broadcast_widget");
    }

    @Override // X.AbstractC1421000myN
    public final void zh(String eventPage) {
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        if (!((IHostAction) ServiceManager.LJIIJ(IHostAction.class)).isLiveInPluginMode() && !(!NewPluginType.LiveResource.isInstalled()) && !v7()) {
            return;
        }
        if (LiveMode.SCREEN_RECORD == Jg().gl1().getValue()) {
            C1448770nhA.LIZJ();
            C1448580ngr.LIZIZ();
        }
        StartLiveViewModel startLiveViewModelOh = Oh();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        startLiveViewModelOh.ri1(context, Nh());
        Oh().mc1();
        ALogger.e("EnterBroadcastWidget", new Throwable("startLive"));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d8  */
    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ji(org.json.JSONObject r7, android.content.Intent r8) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1445710ncE.ji(org.json.JSONObject, android.content.Intent):void");
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final void Bh(ApiServerException exception, String enterFrom, String str) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (this.F.isNeedVerify()) {
            super.Bh(exception, enterFrom, str);
        }
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final void gi(ApiServerException exception, String s, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(s, "s");
        if (!this.F.isNeedVerify()) {
            return;
        }
        if (Oh().Nl1().getValue().intValue() == 1) {
            str2 = "t_wave";
        } else {
            str2 = "";
        }
        super.gi(exception, str2, str);
    }

    @Override // com.bytedance.android.live.broadcast.widget.StartLiveWidgetBase
    public final void ai(String enterFrom, Room room, LiveMode liveMode, Challenge challenge, String category, boolean z) {
        Map<String, String> map;
        LiveCoreSDKData liveCoreSDKData;
        LiveCoreSDKData.Quality defaultQuality;
        String str;
        LiveCoreSDKData liveCoreSDKData2;
        LiveCoreSDKData.Quality defaultQuality2;
        Map<String, String> map2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(category, "category");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_fast_start_live", ProfileManager.VERSION);
        linkedHashMap.put("event_page", this.w);
        if (this.F.getLiveMode() == LiveMode.ACQUAINTANCE) {
            PreviewSourceParam value = Oh().Vl1().getValue();
            if (value != null && (map2 = value.toMap()) != null) {
                linkedHashMap.putAll(map2);
            }
            C2359291HGy.LIZLLL().sendLog("live_take_acquaintance", linkedHashMap, new Object[0]);
            return;
        }
        StreamUrl streamUrl = room.getStreamUrl();
        if (streamUrl != null && (liveCoreSDKData = streamUrl.getLiveCoreSDKData()) != null && (defaultQuality = liveCoreSDKData.getDefaultQuality()) != null && (!TextUtils.isEmpty(defaultQuality.name))) {
            StreamUrl streamUrl2 = room.getStreamUrl();
            if (streamUrl2 == null || (liveCoreSDKData2 = streamUrl2.getLiveCoreSDKData()) == null || (defaultQuality2 = liveCoreSDKData2.getDefaultQuality()) == null || (str = defaultQuality2.name) == null) {
                str = "";
            }
            linkedHashMap.put("resolution", str);
        }
        linkedHashMap.put("continue_status", "fast_start");
        linkedHashMap.put("is_continue_room", "0");
        linkedHashMap.put("room_id", String.valueOf(room.getId()));
        PreviewSourceParam value2 = Oh().Vl1().getValue();
        if (value2 != null && (map = value2.toMap()) != null) {
            linkedHashMap.putAll(map);
        }
        C2359291HGy.LIZLLL().sendLog("live_take", linkedHashMap, new Object[0]);
    }
}
