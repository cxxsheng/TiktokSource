package X;

import Y.AObjectS105S0000000_10;
import Y.AObjectS137S0000000_46;
import Y.AObjectS301S0100000_10;
import Y.ARunnableS15S0110000_19;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import androidx.core.app.ActivityCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.interfaze.SensorAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy;
import com.bytedance.common.push.interfaze.IHostSysAccountConfig;
import com.bytedance.common.push.interfaze.IHostWidgetService;
import com.bytedance.common.push.interfaze.IInstrumentationListener;
import com.bytedance.common.push.interfaze.IPushCommonConfiguration;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;
import com.bytedance.framwork.core.monitor.MonitorUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.frontier.FrontierStrategy;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.InitOnApplicationOptExperiment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.frontier.ws.WsServiceManager;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener;
import com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener;
import com.ss.android.ugc.aweme.frontier.ws.model.PsmIdentifier;
import com.ss.android.ugc.aweme.frontier.ws.model.WsConnectState;
import com.ss.android.ugc.aweme.frontier.ws.model.WsDataHolder;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.awemepushlib.experiments.PushSdkAnrOptimizeExp;
import com.ss.android.ugc.awemepushlib.experiments.PushUidOptExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Hah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447960Hah {
    public static Boolean LIZ;
    public static C454450HlA LIZIZ;

    public static C447790HaQ LIZJ() {
        C448060Har c448060Har = new C448060Har();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        c448060Har.LIZ = appContextManager.getAppId();
        c448060Har.LJFF = appContextManager.getAppName();
        c448060Har.LJ = appContextManager.getChannel();
        c448060Har.LIZLLL = (int) appContextManager.getUpdateVersionCode();
        c448060Har.LIZIZ = (int) appContextManager.getVersionCode();
        c448060Har.LIZJ = appContextManager.getVersionName();
        C447950Hag c447950Hag = new C447950Hag((Application) appContextManager.getApplicationContext(), c448060Har);
        c447950Hag.LIZIZ = ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS105S0000000_10(2))).booleanValue();
        boolean z = true;
        c447950Hag.LJJ = true;
        c447950Hag.LJJI = "push_sdk";
        c447950Hag.LJIIIIZZ = false;
        c447950Hag.LJIJ = 42000L;
        c447950Hag.LJIIZILJ = true;
        c447950Hag.LIZLLL = ToolUtils.getCurProcessName(appContextManager.getApplicationContext());
        c447950Hag.LJ = new C0HZU("");
        c447950Hag.LJIIL = new C451540HgT();
        InterfaceC448550Hbe interfaceC448550Hbe = new InterfaceC448550Hbe() { // from class: X.0Hbh
        };
        c447950Hag.LJIJJ = interfaceC448550Hbe;
        c447950Hag.LJIJI = interfaceC448550Hbe;
        c447950Hag.LJI = new C0HK3() { // from class: X.0Hkm
            @Override // com.bytedance.common.push.interfaze.IPushCommonEventSender
            public final void onEventV3(String str, JSONObject jSONObject) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.awemepushlib.interaction.PushInitializerHelper", "com.ss.android.ugc.awemepushlib.interaction.PushInitializerHelper$3", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonEventSender
            public void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                C19818512Zg.onEvent(context, str, str2, str3, j, j2, jSONObject);
                C284810AzE c284810AzE = new C284810AzE();
                c284810AzE.LIZ.put("count", String.valueOf(j));
                JSONObject jSONObjectLIZ = c284810AzE.LIZ();
                if (jSONObjectLIZ == null) {
                    jSONObjectLIZ = new JSONObject();
                }
                try {
                    if (!TextUtils.isEmpty("show")) {
                        jSONObjectLIZ.put("service", "show");
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.awe.t.awe8", "mocoml", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                MonitorUtils.monitorCommonLog("log_red_badge", jSONObjectLIZ);
                if (TextUtils.equals(str2, "red_badge") && j > 0) {
                    MobClick mobClickObtain = MobClick.obtain();
                    mobClickObtain.setEventName("red_badge");
                    mobClickObtain.setLabelName("show");
                    mobClickObtain.setValue(String.valueOf(j));
                    MobClickHelper.onEvent(mobClickObtain);
                    C0IJF.LJIIL().LJIIIZ(context, "red_point_count", j);
                }
                try {
                    if (TextUtils.equals(str2, "red_badge")) {
                        C284810AzE c284810AzE2 = new C284810AzE();
                        c284810AzE2.LIZ.put("label", str3);
                        c284810AzE2.LIZ.put("category", str);
                        c284810AzE2.LIZ.put("value", Long.valueOf(j));
                        c284810AzE2.LIZ.put("ext_value", Long.valueOf(j2));
                        if (jSONObject == null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                        c284810AzE2.LIZ.put("ext_json", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        TerminalMonitor.monitorCommonLog(str2, c284810AzE2.LIZ());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.awe.int1.PushInitializerHelper$3", "oe", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        };
        c447950Hag.LJJIIJ = new IPushCommonConfiguration() { // from class: X.0HbP
            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final boolean autoRequestNotificationPermission() {
                return false;
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final SensorAbility getSensorAbility() {
                return null;
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final FrontierStrategy getFrontierMode() {
                return FrontierStrategy.STRATEGY_USE_HOST;
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final InterfaceC449160Hcd getFrontierService() {
                return new InterfaceC449160Hcd() { // from class: X.12kC
                    public static C19883812kD LIZIZ;
                    public static OnMessageReceiveListener LIZJ;

                    @Override // X.InterfaceC449160Hcd
                    public final void LIZ() {
                        LIZJ = null;
                        C19883812kD c19883812kD = LIZIZ;
                        if (c19883812kD != null) {
                            WsServiceManager.INSTANCE.getWsChannelBridgeService().unregisterDataReceiveListener(new PsmIdentifier(1777, 1777), c19883812kD);
                        }
                    }

                    /* JADX WARN: Type inference failed for: r0v4, types: [X.12kD] */
                    @Override // X.InterfaceC449160Hcd
                    public final void LIZIZ(final C449430Hd4 c449430Hd4) {
                        OnMessageReceiveListener onMessageReceiveListener = LIZJ;
                        if (onMessageReceiveListener != null && Intrinsics.areEqual(onMessageReceiveListener, c449430Hd4)) {
                            return;
                        }
                        LIZJ = c449430Hd4;
                        WsServiceManager wsServiceManager = WsServiceManager.INSTANCE;
                        wsServiceManager.getWsChannelBridgeService().registerConnectStateListener(new WsStateListener() { // from class: X.12kB
                            @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsStateListener
                            public final void onReceiveConnectEvent(WsConnectState state) {
                                Intrinsics.checkNotNullParameter(state, "state");
                                OnMessageReceiveListener onMessageReceiveListener2 = c449430Hd4;
                                if (onMessageReceiveListener2 != null) {
                                    onMessageReceiveListener2.onReceiveConnectEvent(state.getConnectEvent(), state.getConnectJson());
                                }
                            }
                        });
                        if (LIZIZ == null) {
                            LIZIZ = new WsDataReceiveListener() { // from class: X.12kD
                                @Override // com.ss.android.ugc.aweme.frontier.ws.callback.WsDataReceiveListener
                                public final void onReceiveMsg(WsDataHolder data) {
                                    Intrinsics.checkNotNullParameter(data, "data");
                                    OnMessageReceiveListener onMessageReceiveListener2 = c449430Hd4;
                                    if (onMessageReceiveListener2 != null) {
                                        onMessageReceiveListener2.onReceiveMsg(data.getWsChannelMsg());
                                    }
                                }
                            };
                        }
                        C19883812kD c19883812kD = LIZIZ;
                        if (c19883812kD != null) {
                            wsServiceManager.getWsChannelBridgeService().registerDataReceiveListenerForTargetData(new PsmIdentifier(1777, 1777), c19883812kD);
                        }
                    }
                };
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final IActualObjGetterForHandlerBeDynamicProxy getActualObjGetterForHandlerBeDynamicProxy() {
                return new IActualObjGetterForHandlerBeDynamicProxy() { // from class: X.0HbQ
                    @Override // com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy
                    public final IBinder getActualBinderWhenHandlerBeDynamicProxy(IBinder iBinder, IActualObjGetterForHandlerBeDynamicProxy iActualObjGetterForHandlerBeDynamicProxy) {
                        return null;
                    }

                    @Override // com.bytedance.common.proxy.IActualObjGetterForHandlerBeDynamicProxy
                    public final IInterface getActualActivityManagerWhenHandlerBeDynamicProxy(IInterface iInterface, IActualObjGetterForHandlerBeDynamicProxy iActualObjGetterForHandlerBeDynamicProxy) {
                        C0HZA.LJI("PushInitializerHelper", "[getActualActivityManagerWhenHandlerBeDynamicProxy]proxy:" + iInterface);
                        if (!Proxy.isProxyClass(iInterface.getClass())) {
                            return iInterface;
                        }
                        try {
                            InvocationHandler invocationHandler = Proxy.getInvocationHandler(iInterface);
                            C0HZA.LJI("PushInitializerHelper", "[getActualActivityManagerWhenHandlerBeDynamicProxy]invocationHandler:" + invocationHandler);
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.route_monitor.impl.route_out.ProxyInvoker");
                            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.isInstance(invocationHandler)) {
                                return iActualObjGetterForHandlerBeDynamicProxy.getActualActivityManagerWhenHandlerBeDynamicProxy((IInterface) C02ZK.LIZLLL(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "mTarget").get(invocationHandler), iActualObjGetterForHandlerBeDynamicProxy);
                            }
                            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.bdauditsdkbase.core.TimonAmsDelegate");
                            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.isInstance(invocationHandler)) {
                                return iActualObjGetterForHandlerBeDynamicProxy.getActualActivityManagerWhenHandlerBeDynamicProxy((IInterface) C02ZK.LIZLLL(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2, "binder").get(invocationHandler), iActualObjGetterForHandlerBeDynamicProxy);
                            }
                            if (invocationHandler instanceof AbstractC447590Ha6) {
                                return iActualObjGetterForHandlerBeDynamicProxy.getActualActivityManagerWhenHandlerBeDynamicProxy((IInterface) C02ZK.LIZLLL(AbstractC447590Ha6.class, "mBase").get(invocationHandler), iActualObjGetterForHandlerBeDynamicProxy);
                            }
                            return C447960Hah.LIZIZ(invocationHandler, invocationHandler.getClass(), iActualObjGetterForHandlerBeDynamicProxy);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.int1.PushInitializerHelper$2$2", "getActualActivityManagerWhenHandlerBeDynamicProxy", "java/lang/Throwable", ProfileManager.VERSION);
                            C0HZA.LJ("PushInitializerHelper", "[getActualActivityManagerWhenHandlerBeDynamicProxy]exception:" + th.getLocalizedMessage());
                            return null;
                        }
                    }
                };
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final IHostSysAccountConfig getHostSysAccountConfig() {
                return new IHostSysAccountConfig() { // from class: X.0HbR
                    @Override // com.bytedance.common.push.interfaze.IHostSysAccountConfig
                    public final String getMainProcessAccountName() {
                        return null;
                    }

                    @Override // com.bytedance.common.push.interfaze.IHostSysAccountConfig
                    public final String getAccountType() {
                        return AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11000b);
                    }
                };
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final boolean fixAssociationStartMonitorServiceAnr() {
                return ABManager.getInstance().getBooleanValue(true, "push_multi_process_sp_opt", 31744, true);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [X.0HlA] */
            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final IHostWidgetService getHostWidgetService() {
                if (C447960Hah.LIZIZ == null) {
                    C447960Hah.LIZIZ = new IHostWidgetService() { // from class: X.0HlA
                        @Override // com.bytedance.common.push.interfaze.IHostWidgetService
                        public final boolean isWidgetUser() {
                            AppWidgetUtils.LIZ.getClass();
                            AppWidgetUtils.LIZIZ().getClass();
                            if (InstallStatusUtil.LJI().size() > 0) {
                                return true;
                            }
                            return false;
                        }

                        @Override // com.bytedance.common.push.interfaze.IHostWidgetService
                        public final boolean updateWidget() {
                            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                            if (applicationContext != null && ToolUtils.isMainProcess(applicationContext)) {
                                C464620I3t.LIZLLL(applicationContext, null);
                                return true;
                            }
                            return true;
                        }
                    };
                }
                return C447960Hah.LIZIZ;
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final String getSessionId() {
                return AccountProxyService.userService().getCurSecUserId();
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final boolean isGuestMode() {
                return ComplianceServiceProvider.businessService().isGuestMode();
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final boolean optAnr() {
                return ((Boolean) PushSdkAnrOptimizeExp.LIZ.getValue()).booleanValue();
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final boolean optUidChangeByHostInvoke() {
                return ((Boolean) PushUidOptExperiment.LIZ.getValue()).booleanValue();
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final boolean optMainProcessInitTimeCost() {
                return C385001Uv.LJ("ab_repo_cold_boot").LIZ("push_init_opt_experiment", "com/ss/android/ugc/awemepushlib/interaction/PushInitOptExperiment", "ExpGroup2", true);
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final boolean optMainProcessInitTimeCostV2() {
                return C385001Uv.LJ("ab_repo_cold_boot").LIZ("push_init_opt_experiment_v2", "com/ss/android/ugc/awemepushlib/interaction/PushInitOptExperimentV2", "default", false);
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final boolean disableAutoStartChildProcess() {
                String str = Build.BRAND;
                if (str != null) {
                    String lowerCase = str.toLowerCase(Locale.getDefault());
                    if (TextUtils.equals(lowerCase, "google") || TextUtils.equals(lowerCase, "android")) {
                        return true;
                    }
                }
                return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS137S0000000_46(4))).booleanValue();
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final boolean enableInstrKa() {
                boolean zBooleanValue = false;
                try {
                    if (C447960Hah.LIZ == null) {
                        Keva repo = Keva.getRepo("im_ka_manager_repo");
                        if (repo != null) {
                            C447960Hah.LIZ = Boolean.valueOf(repo.getBoolean("key_im_widget_alive_switch", false));
                        }
                        if (C447960Hah.LIZ == null) {
                            C447960Hah.LIZ = Boolean.FALSE;
                        }
                    }
                    zBooleanValue = C447960Hah.LIZ.booleanValue();
                    return zBooleanValue;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.awe.int1.pus10", "enaka", "java/lang/Throwable", ProfileManager.VERSION);
                    CrashlyticsWrapper.log(6, "initEnableKaFlag", th.getMessage());
                    return zBooleanValue;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v3, types: [X.0HaA] */
            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final boolean addInstrumentationListener(final IInstrumentationListener iInstrumentationListener) {
                IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("addInstrumentationListener: ");
                sb.append(iRouteMonitorApiLJJJJLL);
                C0HZA.LIZIZ("PushInitializerHelper", StringBuilderCache.release(sb));
                if (iRouteMonitorApiLJJJJLL != 0) {
                    iRouteMonitorApiLJJJJLL.LJJJ(new InterfaceC1254310idW() { // from class: X.0HaA
                        @Override // X.InterfaceC1254310idW
                        public final boolean callActivityOnPause(Activity activity) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[RouteInstrumentation]callActivityOnPause: ");
                            sb2.append(activity);
                            C0HZA.LIZIZ("PushInitializerHelper", StringBuilderCache.release(sb2));
                            return iInstrumentationListener.callActivityOnPause(activity);
                        }

                        @Override // X.InterfaceC1254310idW
                        public final boolean callActivityOnResume(Activity activity) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[RouteInstrumentation]callActivityOnResume: ");
                            sb2.append(activity);
                            C0HZA.LIZIZ("PushInitializerHelper", StringBuilderCache.release(sb2));
                            return iInstrumentationListener.callActivityOnResume(activity);
                        }

                        @Override // X.InterfaceC1254310idW
                        public final boolean callActivityOnStop(Activity activity) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[RouteInstrumentation]callActivityOnStop: ");
                            sb2.append(activity);
                            C0HZA.LIZIZ("PushInitializerHelper", StringBuilderCache.release(sb2));
                            return iInstrumentationListener.callActivityOnStop(activity);
                        }
                    });
                    return true;
                }
                return false;
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final void invokeActivityLifeCycleMethod(Method method, Activity activity) {
                IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("invokeActivityLifeCycleMethod: ");
                sb.append(iRouteMonitorApiLJJJJLL);
                C0HZA.LIZIZ("PushInitializerHelper", StringBuilderCache.release(sb));
                if (iRouteMonitorApiLJJJJLL != null) {
                    iRouteMonitorApiLJJJJLL.LJJIJL(method, activity);
                }
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final void requestPermissions(Activity activity, String[] strArr, int i) {
                ActivityCompat.requestPermissions(activity, strArr, i);
            }

            @Override // com.bytedance.common.push.interfaze.IPushCommonConfiguration
            public final Intent registerReceiver(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
                if (Build.VERSION.SDK_INT >= 33) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter, 2);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, broadcastReceiver, intentFilter);
            }
        };
        c447950Hag.LJIIJ = new C448000Hal();
        c447950Hag.LJIILIIL = new C0HIC() { // from class: X.0Hbg
        };
        AwemePaasTargetUtilsKt.call(new AObjectS301S0100000_10(c447950Hag, 2));
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZJ(1, "red_badger_config", "com/ss/android/ugc/awemepushlib/experiments/RedBadgerConfigExperiment", "ExpGroup2") == 1) {
            C0HKX c0hkx = new C0HKX() { // from class: X.0HAD
                @Override // X.C0HKX
                public final void LIZ(Context context, Map<String, String> map) {
                }

                @Override // X.C0HKX
                public final void LIZIZ() {
                }

                @Override // X.C0HKY
                public final void LIZLLL() {
                }

                @Override // X.C0HKY
                public final void LJFF(Intent intent) {
                }

                @Override // X.C0HKX
                public final void LJI(Context context, JSONObject jSONObject) {
                }

                @Override // X.C0HKY
                public final void LJII(Context context) {
                }

                @Override // X.C0HKX
                public final void onStart() {
                }

                @Override // X.C0HKX
                public final void LIZJ(Context context) {
                    if (!com.ss.android.message.util.ToolUtils.LJJIFFI(context) && com.ss.android.message.util.ToolUtils.LJJIII(context)) {
                        try {
                            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HA5
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ C0HA6 a = C0HA3.LIZ;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C0HBV.LJ(this.a);
                                }
                            });
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.new3.redbadge.RedbadgeService", "initOnApplication", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                }
            };
            if (!c447950Hag.LJFF.contains(c0hkx)) {
                c447950Hag.LJFF.add(c0hkx);
            }
        }
        C447480HZv c447480HZvLJIIIZ = C447480HZv.LJIIIZ();
        if (c447480HZvLJIIIZ != null && !c447950Hag.LJFF.contains(c447480HZvLJIIIZ)) {
            c447950Hag.LJFF.add(c447480HZvLJIIIZ);
        }
        c447950Hag.LJJIIJZLJL = ((Boolean) InitOnApplicationOptExperiment.LIZIZ.getValue()).booleanValue();
        c447950Hag.LJJIIZ = ((Boolean) InitOnApplicationOptExperiment.LIZJ.getValue()).booleanValue();
        c447950Hag.LJJIIZI = ((Boolean) InitOnApplicationOptExperiment.LIZLLL.getValue()).booleanValue();
        c447950Hag.LJJIJ = ((Boolean) InitOnApplicationOptExperiment.LJ.getValue()).booleanValue();
        c447950Hag.LJJIJIIJI = ((Boolean) InitOnApplicationOptExperiment.LJFF.getValue()).booleanValue();
        if (!LandingPageChecker.getInstance().isMainLaunch() || !((Boolean) InitOnApplicationOptExperiment.LJI.getValue()).booleanValue()) {
            z = false;
        }
        c447950Hag.LJJIJIIJIL = z;
        return c447950Hag.LIZ();
    }

    public static void LIZ(Context context, boolean z) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PushInitializerHelper_addAutoSyncAccount");
        transmitHandler.post(new ARunnableS15S0110000_19(context, z, 1));
    }

    public static IInterface LIZIZ(InvocationHandler invocationHandler, Class cls, IActualObjGetterForHandlerBeDynamicProxy iActualObjGetterForHandlerBeDynamicProxy) {
        try {
            C0HZA.LJI("PushInitializerHelper", "[getActualActivityManagerByReflect]invocationHandler:" + invocationHandler + " clazz:" + cls.getName());
            for (Field field : cls.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(invocationHandler);
                if (obj instanceof IInterface) {
                    C0HZA.LJI("PushInitializerHelper", "[getActualActivityManagerByReflect]find IInterface field:" + field.getName());
                    return iActualObjGetterForHandlerBeDynamicProxy.getActualActivityManagerWhenHandlerBeDynamicProxy((IInterface) obj, iActualObjGetterForHandlerBeDynamicProxy);
                }
            }
            Class superclass = cls.getSuperclass();
            if (superclass != null && InvocationHandler.class.isAssignableFrom(superclass)) {
                return LIZIZ(invocationHandler, superclass, iActualObjGetterForHandlerBeDynamicProxy);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.awe.int1.pus10", "gact3acmanbref1", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJ("PushInitializerHelper", "[getActualActivityManagerByReflect]exception:" + th.getLocalizedMessage());
            return null;
        }
    }
}
