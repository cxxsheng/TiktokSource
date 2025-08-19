package X;

import android.content.Context;
import android.content.res.Resources;
import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.openadsdk.playable.ActionProxy;
import com.bytedance.sdk.openadsdk.playable.JsEventProxy;
import com.bytedance.sdk.openadsdk.playable.PlayablePlugin;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.playable.feed.settings.FeedPlayableLynxStuckCheckInfo;
import com.ss.android.ugc.aweme.playable.feed.settings.FeedPlayableStuckCheckInfo;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19JY, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19JY {
    public static final /* synthetic */ int LJ = 0;
    public final Context LIZ;
    public final Function1<AbstractC21558819Ip, Unit> LIZIZ;
    public final PlayablePlugin LIZJ;
    public IKitViewService LIZLLL;

    public final void LIZ() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("viewStatus", false);
            this.LIZJ.sendJsEvent("viewableChange", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.plu.fee252", "seninvie12e", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(Boolean bool) {
        if (bool == null) {
            this.LIZJ.setBackgroundType(0);
        } else if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            this.LIZJ.setBackgroundType(1);
        } else {
            if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                this.LIZJ.setBackgroundType(2);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public final void LIZJ(int i, boolean z) {
        if (this.LIZLLL == null) {
            return;
        }
        this.LIZJ.setViewable(z, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19JY(Context context, String sessionId, final C19JE playablePluginModel, boolean z, String str, String awemeId, final Function1<? super AbstractC21558819Ip, Unit> pluginCallback) throws JSONException {
        boolean z2;
        String string;
        boolean zBooleanValue;
        String strLJIILJJIL;
        Resources resources;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(playablePluginModel, "playablePluginModel");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(pluginCallback, "pluginCallback");
        this.LIZ = context;
        this.LIZIZ = pluginCallback;
        PlayablePlugin playablePluginCreateWithRifle = PlayablePlugin.createWithRifle(this.LIZ, new JsEventProxy() { // from class: X.0qPY
            @Override // com.bytedance.sdk.openadsdk.playable.JsEventProxy
            public final void send(String str2, JSONObject jSONObject) {
                if (TextUtils.isEmpty(str2)) {
                    Logger.throwException(new IllegalArgumentException("playable sdk send empty event name"));
                    str2 = "stub_event";
                } else if (str2 == null) {
                    return;
                }
                IKitViewService iKitViewService = this.LIZ.LIZLLL;
                if (iKitViewService != null) {
                    iKitViewService.sendEvent(str2, jSONObject);
                }
            }
        }, new ActionProxy(playablePluginModel, pluginCallback) { // from class: X.19J2
            public final C19JE LIZ;
            public final Function1<AbstractC21558819Ip, Unit> LIZIZ;

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final boolean shouldInterceptSensor() {
                return true;
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void jssdkLoadFinish() {
                this.LIZIZ.invoke(C19JF.LIZ);
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void longPressPanel() {
                this.LIZIZ.invoke(C19JG.LIZ);
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playablePlayFinish() {
                this.LIZIZ.invoke(C19JH.LIZ);
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableTransformModuleChangeColor() {
                this.LIZIZ.invoke(C19JI.LIZ);
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableTransformModuleHighlight() {
                this.LIZIZ.invoke(C19JJ.LIZ);
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableTransformModuleShow() {
                this.LIZIZ.invoke(C19JK.LIZ);
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x0084  */
            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.sdk.openadsdk.playable.NetType getNetType() {
                /*
                    r3 = this;
                    com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
                    android.content.Context r2 = r0.getApplicationContext()
                    com.bytedance.bpea.cert.token.TokenCert$Companion r1 = com.bytedance.bpea.cert.token.TokenCert.Companion
                    java.lang.String r0 = "bpea-aweme_playable_FeedPlayableActionProxy"
                    com.bytedance.bpea.cert.token.TokenCert r0 = r1.with(r0)
                    java.lang.String r2 = com.ss.android.common.util.NetworkUtils.getNetworkAccessTypeWithCert(r2, r0)
                    java.lang.String r0 = "getNetworkAccessTypeWithCert(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                    int r1 = r2.hashCode()
                    r0 = -1068855134(0xffffffffc04a90a2, float:-3.1650777)
                    if (r1 == r0) goto L79
                    r0 = 1653(0x675, float:2.316E-42)
                    if (r1 == r0) goto L6e
                    r0 = 1684(0x694, float:2.36E-42)
                    if (r1 == r0) goto L63
                    r0 = 1715(0x6b3, float:2.403E-42)
                    if (r1 == r0) goto L58
                    r0 = 1746(0x6d2, float:2.447E-42)
                    if (r1 == r0) goto L4d
                    r0 = 3649301(0x37af15, float:5.11376E-39)
                    if (r1 != r0) goto L84
                    java.lang.String r0 = "wifi"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L84
                    com.bytedance.sdk.openadsdk.playable.NetType r2 = com.bytedance.sdk.openadsdk.playable.NetType.TYPE_WIFI
                L3f:
                    boolean r0 = X.C19IA.LIZ
                    java.lang.String r1 = r2.toString()
                    java.lang.String r0 = "toString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    X.C19IA.LJJIII = r1
                    return r2
                L4d:
                    java.lang.String r0 = "5g"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L84
                    com.bytedance.sdk.openadsdk.playable.NetType r2 = com.bytedance.sdk.openadsdk.playable.NetType.TYPE_5G
                    goto L3f
                L58:
                    java.lang.String r0 = "4g"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L84
                    com.bytedance.sdk.openadsdk.playable.NetType r2 = com.bytedance.sdk.openadsdk.playable.NetType.TYPE_4G
                    goto L3f
                L63:
                    java.lang.String r0 = "3g"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L84
                    com.bytedance.sdk.openadsdk.playable.NetType r2 = com.bytedance.sdk.openadsdk.playable.NetType.TYPE_3G
                    goto L3f
                L6e:
                    java.lang.String r0 = "2g"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L84
                    com.bytedance.sdk.openadsdk.playable.NetType r2 = com.bytedance.sdk.openadsdk.playable.NetType.TYPE_2G
                    goto L3f
                L79:
                    java.lang.String r0 = "mobile"
                    boolean r0 = r2.equals(r0)
                    if (r0 == 0) goto L84
                    com.bytedance.sdk.openadsdk.playable.NetType r2 = com.bytedance.sdk.openadsdk.playable.NetType.TYPE_MOBILE
                    goto L3f
                L84:
                    com.bytedance.sdk.openadsdk.playable.NetType r2 = com.bytedance.sdk.openadsdk.playable.NetType.TYPE_UNKNOWN
                    goto L3f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19J2.getNetType():com.bytedance.sdk.openadsdk.playable.NetType");
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void onPlayableStuck(JSONObject jSONObject) {
                this.LIZIZ.invoke(new AbstractC21558819Ip() { // from class: X.19JP
                });
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void onUserOpenAdLandPageLinks(JSONObject jSONObject) {
                this.LIZIZ.invoke(new AbstractC21558819Ip() { // from class: X.19JB
                });
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableAlphaPlayerPlay(JSONObject jSONObject) {
                this.LIZIZ.invoke(new C19J0(jSONObject));
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableApplyPermission(JSONObject jSONObject) {
                this.LIZIZ.invoke(new C19J1(jSONObject));
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableClickArea(JSONObject jSONObject) {
                this.LIZIZ.invoke(new AbstractC21558819Ip() { // from class: X.19J9
                });
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableEnterSection(JSONObject jSONObject) {
                this.LIZIZ.invoke(new C19J3(jSONObject));
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableLoadMainScene(boolean z3) {
                this.LIZIZ.invoke(new C19J8(z3));
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableScrollRect(JSONObject jSONObject) {
                this.LIZIZ.invoke(new C19J7(jSONObject));
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableSendClickEvent(JSONObject jSONObject) {
                this.LIZIZ.invoke(new AbstractC21558819Ip() { // from class: X.19JC
                });
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableVideoPreloadTask(JSONObject jSONObject) {
                this.LIZIZ.invoke(new C19J4(jSONObject));
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void playableVideoPreloadTaskCancel(JSONObject jSONObject) {
                this.LIZIZ.invoke(new C19J5(jSONObject));
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void startScreenBlank(int i) {
                this.LIZIZ.invoke(new C19JD(i));
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void onReportEventV1(JSONObject jSONObject) throws JSONException {
                String string2;
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("is_ad_event", 1);
                    jSONObject2.put("ad_extra_data", jSONObject);
                    jSONObject2.put("refer", "playable");
                    jSONObject2.put("value", this.LIZ.LIZIZ);
                    jSONObject2.put("log_extra", this.LIZ.LIZJ);
                    IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                    Long l = this.LIZ.LIZIZ;
                    if (l == null || (string2 = l.toString()) == null) {
                        string2 = "0";
                    }
                    C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("embeded_ad", "playable_track", string2, null, "0", "umeng");
                    c19818112ZcLIZ.LJIIJ(jSONObject2);
                    c19818112ZcLIZ.LJIIIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.f.plu.fee176", "orev1", "java/lang/Exception", ProfileManager.VERSION);
                }
                this.LIZIZ.invoke(new C19J6(jSONObject));
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void onPlayableLoadFaild(int i, String str2) {
                this.LIZIZ.invoke(new AbstractC21558819Ip() { // from class: X.19JA
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(playablePluginModel, "playablePluginModel");
                Intrinsics.checkNotNullParameter(pluginCallback, "pluginCallback");
                this.LIZ = playablePluginModel;
                this.LIZIZ = pluginCallback;
            }

            @Override // com.bytedance.sdk.openadsdk.playable.ActionProxy
            public final void startSensorListen(Context context2, SensorEventListener sensorEventListener, int i, int i2) {
                SensorManager sensorManager;
                Sensor defaultSensor;
                Object systemService = null;
                if (context2 != null) {
                    systemService = context2.getSystemService("sensor");
                }
                if (!(systemService instanceof SensorManager) || (sensorManager = (SensorManager) systemService) == null || (defaultSensor = SensorEntry.Companion.getDefaultSensor(sensorManager, i, TokenCert.Companion.with("bpea-aweme_playable_FeedPlayableActionProxy_device"))) == null) {
                    return;
                }
                if (!HeliosOptimize.shouldSkip(100700, sensorManager)) {
                    Object[] objArr = {sensorEventListener, defaultSensor, Integer.valueOf(i2)};
                    if (!HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                        extraInfo.setHashTokenValue(-369050689);
                        extraInfo.psm = 0;
                        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
                        if (resultPreInvoke.isIntercept()) {
                            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                            return;
                        }
                    }
                }
                sensorManager.registerListener(sensorEventListener, defaultSensor, i2);
            }
        });
        playablePluginCreateWithRifle.setPlayableClick(true);
        playablePluginCreateWithRifle.setDeviceId(DeviceRegisterManager.getDeviceId());
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        playablePluginCreateWithRifle.setAppName(appContextManager.getAppName());
        playablePluginCreateWithRifle.setInnerAppName(appContextManager.getStringAppName());
        playablePluginCreateWithRifle.setAppVersion(String.valueOf(appContextManager.getVersionCode()));
        playablePluginCreateWithRifle.setScreenWidth(ScreenUtils.getScreenWidth(playablePluginCreateWithRifle.getContext()));
        playablePluginCreateWithRifle.setScreenHeight(ScreenUtils.getScreenHeight(playablePluginCreateWithRifle.getContext()));
        Integer numValueOf = Integer.valueOf(ScreenUtils.getScreenHeight(playablePluginCreateWithRifle.getContext()));
        if (numValueOf.intValue() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            float fIntValue = numValueOf.intValue();
            playablePluginCreateWithRifle.setSafeArea((UnitUtils.dp2px(108.0d) - UIUtils.getStatusBarHeight(playablePluginCreateWithRifle.getContext())) / fIntValue, UnitUtils.dp2px(137.0d) / fIntValue);
        }
        Context context2 = playablePluginCreateWithRifle.getContext();
        if (context2 != null && (resources = context2.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null) {
            playablePluginCreateWithRifle.setDensity(displayMetrics.density);
        }
        JSONObject jSONObject = new JSONObject();
        Long l = playablePluginModel.LIZIZ;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        jSONObject.put("cid", string);
        jSONObject.put("log_extra", playablePluginModel.LIZJ);
        playablePluginCreateWithRifle.setAdInfo(jSONObject);
        playablePluginCreateWithRifle.setUrl(playablePluginModel.LIZ);
        if (z) {
            playablePluginCreateWithRifle.setType(1);
            FeedPlayableLynxStuckCheckInfo feedPlayableLynxStuckCheckInfo = FeedPlayableLynxStuckCheckInfo.INSTANCE;
            playablePluginCreateWithRifle.setGlobalCheckJS(feedPlayableLynxStuckCheckInfo.get().getStuck_detect_enable());
            playablePluginCreateWithRifle.setStuckTimeOut(feedPlayableLynxStuckCheckInfo.get().getAndroid_threshold());
            playablePluginCreateWithRifle.checkScreenBlank(feedPlayableLynxStuckCheckInfo.get().getLynx_blank_enable());
            playablePluginCreateWithRifle.setGeckoChannel(str);
            IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
            playablePluginCreateWithRifle.setGeckoKey((iAdLandPagePreloadServiceLJIILL == null || (strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL("playable")) == null) ? "" : strLJIILJJIL);
            ILynxKitService iLynxKitService = (ILynxKitService) ServiceCenter.Companion.instance().get(ILynxKitService.class);
            playablePluginCreateWithRifle.setLynxVersion(iLynxKitService != null ? iLynxKitService.getSdkVersion() : null);
        } else {
            playablePluginCreateWithRifle.setType(0);
            FeedPlayableStuckCheckInfo feedPlayableStuckCheckInfo = FeedPlayableStuckCheckInfo.INSTANCE;
            playablePluginCreateWithRifle.setGlobalCheckJS(feedPlayableStuckCheckInfo.get().getEnable());
            playablePluginCreateWithRifle.setStuckTimeOut(feedPlayableStuckCheckInfo.get().getThreshold());
            playablePluginCreateWithRifle.checkScreenBlank(FeedPlayableLynxStuckCheckInfo.INSTANCE.get().getWeb_blank_enable());
        }
        playablePluginCreateWithRifle.setSceneType(PlayablePlugin.SceneType.FEED_AWEME);
        Boolean bool = playablePluginModel.LIZLLL;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        playablePluginCreateWithRifle.setIsPreRender(zBooleanValue);
        playablePluginCreateWithRifle.setEnterFrom(1);
        playablePluginCreateWithRifle.setBackgroundType(0);
        playablePluginCreateWithRifle.setContainerTime(60L);
        playablePluginCreateWithRifle.setJSTime(60L);
        playablePluginCreateWithRifle.setCardSession(playablePluginCreateWithRifle.getSessionId());
        playablePluginCreateWithRifle.setVideoSession(playablePluginCreateWithRifle.getSessionId());
        playablePluginCreateWithRifle.setAwemeID(awemeId);
        this.LIZJ = playablePluginCreateWithRifle;
    }
}
