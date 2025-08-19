package com.bytedance.android.live.broadcast.preview;

import X.AbstractC1446310ndC;
import X.C0QAX;
import X.C1445690ncC;
import X.C1445760ncJ;
import X.C1445850ncS;
import X.C1445920ncZ;
import X.C1446140ncv;
import X.C1446190nd0;
import X.C1446210nd2;
import X.C1446220nd3;
import X.C1446240nd5;
import X.C1446260nd7;
import X.C1446390ndK;
import X.C1446400ndL;
import X.C1446430ndO;
import X.C1448580ngr;
import X.C1448770nhA;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C279740Ar3;
import X.C289910BHu;
import X.C303170Bnk;
import X.C917970Zt2;
import X.C936910aNa;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1445660nc9;
import X.InterfaceC1446410ndM;
import X.InterfaceC1447900nfl;
import X.InterfaceC912590ZkM;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.ai.api.IAiService;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.model.BanUserInfoResult;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.api.BanUserInfoApi;
import com.bytedance.android.live.broadcast.preview.api.StartLiveApi;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.BroadcastFullLink;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.ai.LiveAiAsrConfig;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS39S0200100_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class StartLiveViewModelHelper extends PreviewDataContext implements InterfaceC1445660nc9 {
    public final StartLiveViewModel e;
    public C1446400ndL f;
    public boolean g;
    public boolean h;
    public long i;

    @Override // X.InterfaceC1445660nc9
    public final void B51() {
        C1446400ndL c1446400ndL = this.f;
        if (c1446400ndL != null) {
            c1446400ndL.LIZ();
        }
    }

    @Override // X.InterfaceC1445660nc9
    public final void Jh() {
        C1446400ndL c1446400ndL = this.f;
        if (c1446400ndL != null) {
            c1446400ndL.Jh();
        }
    }

    @Override // X.InterfaceC1445660nc9
    public final void mk1() {
        Observable<C941030aUE<BanUserInfoResult>> banUserInfo = ((BanUserInfoApi) LiveBroadcastBaseClient.LIZ(BanUserInfoApi.class)).getBanUserInfo();
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = banUserInfo.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 179), 112), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(47), 112));
        if (disposableSubscribe != null) {
            Zk1(disposableSubscribe);
        }
    }

    @Override // X.InterfaceC1445660nc9
    public final void mc1() {
        LiveMode value;
        int i;
        LiveMode value2;
        BroadcastService broadcastService;
        InterfaceC1447900nfl broadcastCommonService;
        LiveMode liveMode = LiveMode.AUDIO;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = this.e.vl1();
        LiveMode value3 = null;
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (liveMode == value) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
        ILiveUxTracer iLiveUxTracer = (ILiveUxTracer) ServiceManager.LJIIJ(ILiveUxTracer.class);
        HashMap<String, String> value4 = this.e.fm1().getValue();
        if (value4 != null && !value4.isEmpty()) {
            i = 0;
        } else {
            i = 1;
        }
        iLiveUxTracer.setArgument("interrupt_verify", Integer.valueOf(i ^ 1));
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl12 = this.e.vl1();
        if (interfaceC1162204ZtVl12 != null) {
            value2 = interfaceC1162204ZtVl12.getValue();
        } else {
            value2 = null;
        }
        LiveBroadcastBaseMonitor.LIZIZ(value2, "create_interceptor_start", false);
        C1446400ndL c1446400ndL = this.f;
        if (c1446400ndL != null) {
            c1446400ndL.process();
        }
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl13 = this.e.vl1();
        if (interfaceC1162204ZtVl13 != null) {
            value3 = interfaceC1162204ZtVl13.getValue();
        }
        LiveBroadcastBaseMonitor.LIZIZ(value3, "create_interceptor_end", false);
        IService service = ServiceManager.getService(IBroadcastService.class);
        if ((service instanceof BroadcastService) && (broadcastService = (BroadcastService) service) != null && (broadcastCommonService = broadcastService.getBroadcastCommonService()) != null) {
            broadcastCommonService.LIZIZ(false);
        }
    }

    @Override // X.InterfaceC1445660nc9
    public final void u10() {
        this.e.el1().setValue("fetch");
        String strLIZ = LivePluginProperties.LIVE_START_LIVE_MODE_NAME.LIZ();
        String str = LivePluginProperties.LIVE_ANCHOR_RESOLUTION_KEY.LIZ().get(strLIZ);
        if (str == null) {
            str = "";
        }
        AnchorVideoResolutionManager anchorVideoResolutionManager = AnchorVideoResolutionManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("continueRoom ");
        sb.append(strLIZ);
        sb.append(" , lastResolutionKey ");
        sb.append(str);
        sb.append(' ');
        String strRelease = StringBuilderCache.release(sb);
        anchorVideoResolutionManager.getClass();
        AnchorVideoResolutionManager.LJIIZILJ(strRelease);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Disposable disposableSubscribe = ((StartLiveApi) LiveBroadcastBaseClient.LIZ(StartLiveApi.class)).continueRoomWithPb(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(jCurrentTimeMillis, this, 3), 112), new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(this, jCurrentTimeMillis, 4), 112));
        if (disposableSubscribe != null) {
            Zk1(disposableSubscribe);
        }
    }

    public StartLiveViewModelHelper(StartLiveViewModel startLiveViewModel) {
        Intrinsics.checkNotNullParameter(startLiveViewModel, "startLiveViewModel");
        this.e = startLiveViewModel;
    }

    @Override // X.InterfaceC1445660nc9
    public final void ri1(Context context, StartLiveEventViewModel eventViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventViewModel, "eventViewModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initStartLiveInterceptor2 ");
        sb.append(this);
        sb.append(" , eventViewModel ");
        sb.append(eventViewModel);
        ALogger.i("StartLiveViewModelHelper", StringBuilderCache.release(sb));
        this.f = new C1446430ndO().LIZJ(al1(eventViewModel, context, null), new C1446260nd7(context));
    }

    @Override // X.InterfaceC1445660nc9
    public final void uB0(Context context, StartLiveEventViewModel eventViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventViewModel, "eventViewModel");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initStartLiveInterceptor1 ");
        sb.append(this);
        sb.append(" , eventViewModel ");
        sb.append(eventViewModel);
        ALogger.i("StartLiveViewModelHelper", StringBuilderCache.release(sb));
        this.f = new C1446430ndO().LIZJ(al1(eventViewModel, context, Boolean.TRUE), new C1446260nd7(context));
    }

    @Override // X.InterfaceC1445660nc9
    public final boolean jY0(HashMap params, C1446400ndL chain) throws JSONException {
        LiveMode value;
        InterfaceC912590ZkM featureManager;
        String str;
        boolean z;
        Object obj;
        LiveMode value2;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        Object feature;
        String string;
        long j;
        long j2;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl12;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(chain, "chain");
        LiveMode liveMode = LiveMode.SCREEN_RECORD;
        PreviewWidgetContext.H.getClass();
        PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
        LiveMode value3 = null;
        if (previewWidgetContextLIZ != null && (interfaceC1162204ZtGl12 = previewWidgetContextLIZ.gl1()) != null) {
            value = interfaceC1162204ZtGl12.getValue();
        } else {
            value = null;
        }
        if (liveMode == value) {
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject, "uid", currentUserIdStr);
            BaseMonitor.LJIILIIL(jSONObject, "continue_room", C1448770nhA.LJIILJJIL);
            long jUptimeMillis = SystemClock.uptimeMillis();
            C1448770nhA.LJ = jUptimeMillis;
            C936910aNa.LJIIJ("ttlive_anchor_screenshot_track", 20, jUptimeMillis - C1448770nhA.LIZIZ, jSONObject);
            if (C1448770nhA.LJIILJJIL == 0) {
                j = (C1448770nhA.LJ - C1448770nhA.LIZIZ) - (C1448770nhA.LIZLLL - C1448770nhA.LIZJ);
            } else {
                j = C1448770nhA.LJ - C1448770nhA.LIZIZ;
            }
            C936910aNa.LJIIJ("ttlive_anchor_screenshot_track", 202, j, jSONObject);
            String currentUserIdStr2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            JSONObject jSONObject2 = new JSONObject();
            BaseMonitor.LJIILJJIL(jSONObject2, "uid", currentUserIdStr2);
            BaseMonitor.LJIILIIL(jSONObject2, "continue_room", C1448580ngr.LJIILL);
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            C1448580ngr.LJFF = jUptimeMillis2;
            LiveTracingMonitor.EventModule eventModule = C1448580ngr.LIZ;
            LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", eventModule, 20, jUptimeMillis2 - C1448580ngr.LIZJ, jSONObject2);
            if (C1448580ngr.LJIILL == 0) {
                j2 = (C1448580ngr.LJFF - C1448580ngr.LIZJ) - (C1448580ngr.LJ - C1448580ngr.LIZLLL);
            } else {
                j2 = C1448580ngr.LJFF - C1448580ngr.LIZJ;
            }
            LiveTracingMonitor.LJIIIIZZ("ttlive_anchor_gamelive_track", eventModule, 202, j2, jSONObject2);
        }
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService != null) {
            featureManager = iFeatureService.getFeatureManager();
        } else {
            featureManager = null;
        }
        Pair[] pairArr = new Pair[4];
        String str2 = "";
        if (this.e.bl1().getValue().intValue() != 61) {
            str = "";
        } else {
            str = "chorus";
        }
        pairArr[0] = TuplesKt.to("function_type2", str);
        if (featureManager != null && ((Boolean) featureManager.getFeature("clue_tool_selected", Boolean.FALSE)).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        String str3 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("clue_tool_selected", obj);
        IAiService iAiService = (IAiService) ServiceManager.getService(IAiService.class);
        if (iAiService == null || !iAiService.isAnchorAsrEnable()) {
            str3 = "0";
        }
        pairArr[2] = TuplesKt.to("asr_model_available", str3);
        SettingKey<LiveAiAsrConfig> settingKey = C917970Zt2.LJIIIZ;
        String labVersion = settingKey.getValue().getLabVersion();
        if (labVersion != null) {
            str2 = labVersion;
        }
        pairArr[3] = TuplesKt.to("lab_version", str2);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        for (String str4 : settingKey.getValue().LIZLLL()) {
            Object obj2 = new Object();
            if (featureManager != null) {
                feature = featureManager.getFeature(str4, obj2);
            } else {
                feature = null;
            }
            if ((!Intrinsics.areEqual(feature, obj2)) && feature != null && (string = feature.toString()) != null) {
                if (C279740Ar3.LIZ(string, "true", "false")) {
                    string = C279740Ar3.LIZIZ(Boolean.parseBoolean(string));
                }
                mapMutableMapOf.put(str4, string);
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_take_room_start", mapMutableMapOf, new Object[0]);
        BroadcastFullLink broadcastFullLink = BroadcastFullLink.INSTANCE;
        LiveTracingMonitor.EventModule eventModule2 = LiveTracingMonitor.EventModule.OPEN_LIVE;
        Pair[] pairArr2 = new Pair[2];
        PreviewWidgetContext.H.getClass();
        PreviewWidgetContext previewWidgetContextLIZ2 = C303170Bnk.LIZ();
        if (previewWidgetContextLIZ2 != null && (interfaceC1162204ZtGl1 = previewWidgetContextLIZ2.gl1()) != null) {
            value2 = interfaceC1162204ZtGl1.getValue();
        } else {
            value2 = null;
        }
        pairArr2[0] = TuplesKt.to("room_type", value2);
        pairArr2[1] = TuplesKt.to("server_api_name", "/room/create/");
        broadcastFullLink.callServer(eventModule2, broadcastFullLink.asArgs(MapsKt__MapsKt.mutableMapOf(pairArr2), Integer.MIN_VALUE));
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = this.e.vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value3 = interfaceC1162204ZtVl1.getValue();
        }
        LiveBroadcastBaseMonitor.LIZIZ(value3, "create_room_api_start", false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C1445920ncZ.LIZ.getValue().booleanValue() && (this.g || this.h)) {
            if (this.i > 0 && System.currentTimeMillis() - this.i > PageSessionHandleDelay.DEFAULT) {
                ToastUtil.centerToast(R.string.__res_0x7f11afcf);
                this.i = 0L;
            }
            return false;
        }
        this.g = true;
        this.i = System.currentTimeMillis();
        this.e.lm1().setValue(Boolean.TRUE);
        Disposable disposableSubscribe = ((StartLiveApi) LiveBroadcastBaseClient.LIZ(StartLiveApi.class)).createRoomWithPb(params).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS39S0200100_30(this, jCurrentTimeMillis, chain, 1), 112), new AConsumerS117S0100000_30((Function1) new ALambdaS39S0200100_30(this, jCurrentTimeMillis, chain, 2), 112));
        if (disposableSubscribe != null) {
            Zk1(disposableSubscribe);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x028b  */
    @Override // X.InterfaceC1445660nc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ov(final com.bytedance.android.livesdkapi.depend.model.live.Room r26, final X.C1446400ndL r27) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1030
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.preview.StartLiveViewModelHelper.Ov(com.bytedance.android.livesdkapi.depend.model.live.Room, X.0ndL):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [T, java.lang.Boolean] */
    public final ArrayList<InterfaceC1446410ndM> al1(StartLiveEventViewModel eventViewModel, Context context, Boolean bool) {
        FragmentActivity fragmentActivity;
        ArrayList<InterfaceC1446410ndM> arrayList = new ArrayList<>();
        C1446190nd0 c1446190nd0 = new C1446190nd0();
        c1446190nd0.LIZ = this.e;
        arrayList.add(c1446190nd0);
        C1446210nd2 c1446210nd2 = new C1446210nd2();
        StartLiveViewModel viewModel = this.e;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        c1446210nd2.LIZ = viewModel;
        arrayList.add(c1446210nd2);
        C1446240nd5 c1446240nd5 = new C1446240nd5();
        StartLiveViewModel viewModel2 = this.e;
        Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
        Intrinsics.checkNotNullParameter(eventViewModel, "eventViewModel");
        c1446240nd5.LIZIZ = viewModel2;
        c1446240nd5.LIZ = eventViewModel;
        arrayList.add(c1446240nd5);
        Boolean bool2 = Boolean.TRUE;
        LiveMode value = null;
        if (Intrinsics.areEqual(bool, bool2)) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
                C1446390ndK c1446390ndK = new C1446390ndK();
                StartLiveViewModel viewModel3 = this.e;
                Intrinsics.checkNotNullParameter(viewModel3, "viewModel");
                c1446390ndK.LIZ = viewModel3;
                Intrinsics.checkNotNullParameter(context, "context");
                StartLiveAuthorizeService startLiveAuthorizeService = c1446390ndK.LIZIZ;
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                startLiveAuthorizeService.LIZ = fragmentActivity;
                startLiveAuthorizeService.LIZIZ();
                arrayList.add(c1446390ndK);
            }
        }
        arrayList.add(new AbstractC1446310ndC() { // from class: X.07cM
            @Override // X.InterfaceC1446410ndM
            public final void LIZIZ(C1446400ndL c1446400ndL) {
                c1446400ndL.process();
                TTExecutors.getNormalExecutor().submit(new Runnable() { // from class: X.07Bf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC1485280oe3 interfaceC1485280oe3User;
                        getClass();
                        LivePluginProperties.GIFT_LIST_TYPE.LIZ();
                        LivePluginProperties.LIVE_SOUND_EFFECT_SHOW_GUIDE_POPUP.LIZ();
                        LivePluginProperties.LIVE_GROUP_TOOLBAR_RED_DOT_LOCAL_SETTING.LIZ();
                        LivePluginProperties.HAS_SHOW_ANCHOR_BACKTRACK_SETTING_DOT_IN_ROOM.LIZ();
                        LivePluginProperties.LIVE_ANCHOR_BACKTRACK_SWITCH.LIZ();
                        LivePluginProperties.LIVE_GROUP_TOOLBAR_ADMIN_SECOND_REDDOT_LOCAL_SETTING.LIZ();
                        LivePluginProperties.LIVE_BROADCAST_WINDOW_HAS_POPUP.LIZ();
                        LivePluginProperties.LIVE_GAME_TOOLBAR_RED_DOT_LOCAL_SETTING.LIZ();
                        LivePluginProperties.LIVE_ANCHOR_RESOLUTION_ONE_OFF_KEYS.LIZ();
                        C0C07.LLJJL.LIZ();
                        LivePluginProperties.ASSETS_CACHE_LAST_CHECK_TIME.LIZ();
                        LivePluginProperties.ASSETS_CACHE_DATA.LIZ();
                        LivePluginProperties.LIVE_START_SOURCE.LIZ();
                        LivePluginProperties.INTERACT_AUDIENCE_TIPS_SHOW.LIZ();
                        LivePluginProperties.LIVE_PK_TOOLBAR_RED_DOT_LOCAL_SETTING.LIZ();
                        C0C07.LJJLIIIJJIZ.LIZ();
                        C0C07.LJJLIIIJLJLI.LIZ();
                        C0C07.LJJLJLI.LIZ();
                        C0C07.LJJZZI.LIZ();
                        LivePluginProperties.CURRENT_ROOM_START_TIME.LIZ();
                        LivePluginProperties.CURRENT_ROOM_ID.LIZ();
                        LivePluginProperties.DECORATION_CUSTOMIZE_TEXT.LIZ();
                        LivePluginProperties.DECORATION_ANCHOR_ID.LIZ();
                        LivePluginProperties.LANDSCAPE_LOCK_ENABLE.LIZ();
                        LivePluginProperties.COMMERCE_GOODS_PAGE_STATUS.LIZ();
                        InterfaceC1584170rDY.LJI.LIZ();
                        InterfaceC1584170rDY.LIZLLL.LIZ();
                        InterfaceC1584170rDY.LJ.LIZ();
                        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                            String currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
                            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("START_BROAD_TIMES");
                            sb.append(currentUserIdStr);
                            new PluginProperty(StringBuilderCache.release(sb), 0).LIZ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("broadcast_has_used_record");
                            sb2.append(currentUserIdStr);
                            String strRelease = StringBuilderCache.release(sb2);
                            Boolean bool3 = Boolean.FALSE;
                            new PluginProperty(strRelease, bool3).LIZ();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("broadcast_has_used_long_press");
                            sb3.append(currentUserIdStr);
                            new PluginProperty(StringBuilderCache.release(sb3), bool3).LIZ();
                            String uid = interfaceC1485280oe3User.getCurrentUser().getSecUid();
                            Intrinsics.checkNotNullParameter(uid, "uid");
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("has_enter_dou_plus_entry_");
                            sb4.append(uid);
                            new PluginProperty(StringBuilderCache.release(sb4), bool3).LIZ();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("enter_live_room_times_");
                            sb5.append(uid);
                            new PluginProperty(StringBuilderCache.release(sb5), 0L).LIZ();
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("is_first_show_unfold_transform_widget_");
                            sb6.append(uid);
                            new PluginProperty(StringBuilderCache.release(sb6), Boolean.TRUE).LIZ();
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("last_dou_plus_coupon_show_time_");
                            sb7.append(uid);
                            new PluginProperty(StringBuilderCache.release(sb7), 0L).LIZ();
                            StringBuilder sb8 = StringBuilderCache.get();
                            sb8.append("has_dou_plus_popup_show_");
                            sb8.append(uid);
                            new PluginProperty(StringBuilderCache.release(sb8), bool3).LIZ();
                        }
                    }
                });
            }
        });
        C1445760ncJ c1445760ncJ = new C1445760ncJ();
        StartLiveViewModel viewModel4 = this.e;
        Intrinsics.checkNotNullParameter(viewModel4, "viewModel");
        c1445760ncJ.LIZ = viewModel4;
        arrayList.add(c1445760ncJ);
        C1446220nd3 c1446220nd3 = new C1446220nd3();
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = this.e.vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        }
        c1446220nd3.LIZ = value;
        StartLiveViewModel viewModel5 = this.e;
        Intrinsics.checkNotNullParameter(viewModel5, "viewModel");
        c1446220nd3.LIZIZ = viewModel5;
        arrayList.add(c1446220nd3);
        final StartLiveViewModel startLiveViewModel = this.e;
        arrayList.add(new AbstractC1446310ndC(startLiveViewModel) { // from class: X.0ncI
            public final StartLiveViewModel LIZ;
            public final String LIZIZ;

            {
                Intrinsics.checkNotNullParameter(startLiveViewModel, "startLiveViewModel");
                this.LIZ = startLiveViewModel;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PaidLiveCheckInterceptor[");
                sb.append(hashCode());
                sb.append(']');
                this.LIZIZ = StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC1446410ndM
            public final void LIZIZ(C1446400ndL c1446400ndL) {
                LiveMode value2;
                int iIntValue = this.LIZ.Fl1().getValue().intValue();
                long jLongValue = this.LIZ.am1().getValue().longValue();
                InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl12 = this.LIZ.vl1();
                if (interfaceC1162204ZtVl12 != null) {
                    value2 = interfaceC1162204ZtVl12.getValue();
                } else {
                    value2 = null;
                }
                if (iIntValue != 0 && jLongValue != 0 && value2 == LiveMode.VIDEO) {
                    StartLiveViewModel startLiveViewModel2 = this.LIZ;
                    Object value3 = ((InterfaceC1162304Zu) startLiveViewModel2.n4.LIZ(startLiveViewModel2, StartLiveViewModel.B4[87])).getValue();
                    if (value3 != null) {
                        this.LIZ.fl1().setValue(value3);
                    }
                    String value4 = this.LIZ.Dl1().getValue();
                    if (value4 != null) {
                        this.LIZ.cm1().setValue(value4);
                    }
                    this.LIZ.Ml1().setValue(null);
                    String str = this.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("paid live enable。ticketId:");
                    sb.append(jLongValue);
                    ALogger.d(str, StringBuilderCache.release(sb));
                    c1446400ndL.process();
                    return;
                }
                String str2 = this.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("paid live not available, skip。ticketId:");
                sb2.append(jLongValue);
                sb2.append(",liveMode:");
                sb2.append(value2);
                ALogger.d(str2, StringBuilderCache.release(sb2));
                c1446400ndL.process();
            }
        });
        C1445690ncC c1445690ncC = new C1445690ncC();
        StartLiveViewModel viewModel6 = this.e;
        Intrinsics.checkNotNullParameter(viewModel6, "viewModel");
        c1445690ncC.LIZIZ = viewModel6;
        arrayList.add(c1445690ncC);
        if (!Intrinsics.areEqual(C0QAX.LIZ.getValue().LIZ(), bool2)) {
            C1446140ncv c1446140ncv = new C1446140ncv();
            StartLiveViewModel viewModel7 = this.e;
            Intrinsics.checkNotNullParameter(viewModel7, "viewModel");
            c1446140ncv.LIZ = viewModel7;
            arrayList.add(c1446140ncv);
        }
        C1445850ncS c1445850ncS = new C1445850ncS();
        StartLiveViewModel viewModel8 = this.e;
        Intrinsics.checkNotNullParameter(viewModel8, "viewModel");
        c1445850ncS.LIZ = viewModel8;
        arrayList.add(c1445850ncS);
        return arrayList;
    }
}
