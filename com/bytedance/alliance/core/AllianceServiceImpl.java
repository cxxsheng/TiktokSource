package com.bytedance.alliance.core;

import X.C0HAY;
import X.C0HCM;
import X.C0HD7;
import X.C0HLE;
import X.C0HLH;
import X.C0HLJ;
import X.C0HRF;
import X.C0HTH;
import X.C0HW3;
import X.C0HWI;
import X.C0HWL;
import X.C0HWM;
import X.C0HWX;
import X.C0HXE;
import X.C0HXK;
import X.C0HY4;
import X.C0HY5;
import X.C0HYB;
import X.C0HYF;
import X.C0HYQ;
import X.C0HZA;
import X.C438910H2w;
import X.C440770HAa;
import X.C440910HAo;
import X.C441120HBj;
import X.C443700HLh;
import X.C444970HQe;
import X.C446330HVk;
import X.C446340HVl;
import X.C446350HVm;
import X.C446540HWf;
import X.C446590HWk;
import X.C446690HWu;
import X.C446700HWv;
import X.C447170HYq;
import X.C447250HYy;
import X.RunnableC446370HVo;
import X.RunnableC446390HVq;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.core.AllianceServiceImpl;
import com.bytedance.alliance.settings.AllianceOnlineSettings;
import com.bytedance.alliance.settings.AllianceOnlineSettings$$SettingImpl;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.alliance.IAllianceService;
import com.bytedance.android.service.manager.alliance.ICommonInstrumentation;
import com.bytedance.android.service.manager.alliance.IsSupportWakeUp;
import com.bytedance.android.service.manager.alliance.SmpProcessInitCallback;
import com.bytedance.android.service.manager.push.trace.PushTraceExternalService;
import com.bytedance.android.service.manager.push.trace.PushTraceSceneType;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.proxy.ActivityTaskManagerHooker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.text.DateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AllianceServiceImpl implements IAllianceService {
    public static C0HLH sAllianceService = C0HLE.LJJII();

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public ICommonInstrumentation getInstrumentationService() {
        return C443700HLh.LIZ.LJIIIIZZ();
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean allowStartOthersProcessFromSmp() {
        return ((C446590HWk) C443700HLh.LIZ.LIZLLL()).LIZJ;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean hasWaked() {
        return ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).d;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean allowSyncInSmpWhenProcessIsolate() {
        C0HWM c0hwm = (C0HWM) C443700HLh.LIZ.LJIIJJI();
        return c0hwm.LIZLLL(c0hwm.LIZ).allowSyncInSmpWhenProcessIsolate();
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onMainProcessStart() {
        C0HWX c0hwx = C443700HLh.LIZ;
        ((C447170HYq) c0hwx.LJIIL()).LJJIIJ(C0HAY.LIZ);
        ((C0HXE) c0hwx.LIZ()).LJJIIJ("main_launch");
        c0hwx.LIZJ().getClass();
        Application application = C0HAY.LIZ;
        C0HTH.LIZ("AwarenessService", "[onMainProcessStart]");
        if (!ToolUtils.LJJIFFI(application)) {
            C0HTH.LIZ("AwarenessService", "[onMainProcessStart]do nothing because invalid process");
        } else {
            C0HTH.LIZ("AwarenessService", "[onMainProcessStart]invoke tryMarkUserAsActiveStatus");
            C0HYF.LJI(application);
        }
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onInitOnProcessIsolationProtectedMode() {
        C0HZA.LIZIZ("BDAlliance", "onInitOnProcessIsolationProtectedMode");
        Application application = C0HAY.LIZ;
        boolean zLJJIFFI = ToolUtils.LJJIFFI(application);
        boolean zLJJIIZ = ToolUtils.LJJIIZ(application);
        if (zLJJIFFI || zLJJIIZ) {
            C0HWX c0hwx = C443700HLh.LIZ;
            c0hwx.LJIIIZ().getClass();
            if (Build.VERSION.SDK_INT >= 30) {
                C440770HAa.LIZJ().LIZLLL(new RunnableC446390HVq(application));
            }
            c0hwx.LIZ();
            final C0HYF c0hyf = (C0HYF) c0hwx.LIZJ();
            c0hyf.getClass();
            final Application application2 = C0HAY.LIZ;
            C0HTH.LIZ("AwarenessService", "[onProcessInit]");
            if (!ToolUtils.LJJIFFI(application2) && !ToolUtils.LJJIIZ(application2)) {
                C0HTH.LIZ("AwarenessService", "[onProcessInit]do nothing because invalid process");
            } else {
                C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HY7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0HTH.LIZ("AwarenessService", "[onProcessInit]invoke tryMarkUserAsActiveStatus");
                        C0HYF c0hyf2 = c0hyf;
                        Application application3 = application2;
                        c0hyf2.getClass();
                        C0HYF.LJI(application3);
                    }
                });
            }
        }
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onWorkerApplicationStart() throws JSONException {
        PushTraceExternalService pushTraceExternalService = PushServiceManager.get().getPushTraceExternalService();
        PushTraceSceneType pushTraceSceneType = PushTraceSceneType.ALLIANCE_WAKEUP;
        pushTraceExternalService.getTraceScene(pushTraceSceneType).enterNode("alliance_worker_process_start", "The alliance logic on the worker process is triggered");
        C0HLE c0hle = (C0HLE) sAllianceService;
        c0hle.getClass();
        C0HTH.LIZ("BDAlliance", "onWorkerApplicationStart");
        if (c0hle.a == null) {
            c0hle.a = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
        }
        if (TextUtils.isEmpty(C441120HBj.LIZIZ().LIZ())) {
            C0HTH.LIZ("BDAlliance", "onWorkerApplicationStart:did is empty, don't start alliance");
            return;
        }
        if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.isGuestMode()) {
            C0HTH.LIZ("BDAlliance", "onWorkerApplicationStart:cur is guest mode, don't start alliance");
            return;
        }
        ProcessEnum processEnumLJII = ToolUtils.LJII(c0hle.a);
        C0HWX c0hwx = C443700HLh.LIZ;
        boolean zLJLJL = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(c0hle.a).LJLJL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startAlliance on ");
        sb.append(processEnumLJII.processSuffix);
        sb.append(" process, enableAllianceWakeup is ");
        sb.append(zLJLJL);
        C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
        if (zLJLJL) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startAlliance on ");
            sb2.append(processEnumLJII.processSuffix);
            sb2.append(" process: isEnableAllianceWakeup is true");
            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb2));
            C0HYB c0hybLJJIIJ = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(c0hle.a).LJJIIJ();
            if (c0hybLJJIIJ.LIZIZ != null) {
                String strLIZIZ = ((C446340HVl) c0hwx.LJIIJ()).LIZIZ(c0hle.a, c0hybLJJIIJ.LIZIZ);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("rs:");
                sb3.append(strLIZIZ);
                C0HTH.LJ("BDAlliance", StringBuilderCache.release(sb3));
                if (!TextUtils.equals(strLIZIZ, "0")) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("not depths because rs:");
                    sb4.append(strLIZIZ);
                    C0HTH.LJ("BDAlliance", StringBuilderCache.release(sb4));
                }
            } else {
                C0HTH.LJ("BDAlliance", "mDepthsCommonRsConfig is null");
            }
            if (c0hle.c.getAndSet(true)) {
                C0HTH.LIZ("BDAlliance", "has started alliance, ignore");
            } else {
                PushServiceManager.get().getPushTraceExternalService().getTraceScene(pushTraceSceneType).enterNode("alliance_start_wakeup", "Start executing the alliance logic");
                c0hle.b = new C446700HWv(c0hle.a);
                int iNextInt = new Random().nextInt(30) + 30;
                long millis = TimeUnit.SECONDS.toMillis(iNextInt);
                if (PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIsDebugMode) {
                    iNextInt = 5;
                    millis = 5000;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("doStartWakeup delaySecond=");
                sb5.append(iNextInt);
                sb5.append("s, will execute at:");
                sb5.append(DateFormat.getDateTimeInstance().format(new Date(ToolUtils.LJFF() + millis)));
                C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb5));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("delay_second", iNextInt);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.all.co.AllianceApiImpl", "doOnStartWakeUp", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                PushServiceManager.get().getPushTraceExternalService().getTraceScene(PushTraceSceneType.ALLIANCE_WAKEUP).enterNode("alliance_delay_do_wakeup", "延迟执行拉活动作", jSONObject);
                C440770HAa.LIZJ().LJ(new C0HY4(c0hle, jSONObject), millis);
            }
        } else {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("startAlliance on ");
            sb6.append(processEnumLJII.processSuffix);
            sb6.append(" process: isEnableAllianceWakeup is false");
            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb6));
        }
        if (!c0hle.d.getAndSet(true)) {
            return;
        }
        C0HTH.LIZ("BDAlliance", "has started pass though, ignore");
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void doAfterProcessIsolationProtected(Runnable runnable) {
        ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).e = runnable;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void startClientAccountRetryTask(String str) {
        ((C0HXE) C443700HLh.LIZ.LIZ()).LJJIIJ(str);
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean depthsInMainProcess(Context context) {
        return ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(context).LJLJJI();
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean isStartByAlliance(Context context) {
        Boolean boolLJJIII = ((C0HLE) C0HLE.LJJII()).LJJIII(context);
        if (boolLJJIII != null && boolLJJIII.booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onAttachBaseContext(Application application) {
        if (ToolUtils.LJJIIZ(application)) {
            C440770HAa.LIZJ().LIZLLL(new RunnableC446370HVo(application));
        }
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void wakeUpTargetPartner(JSONObject jSONObject) throws JSONException {
        C446690HWu c446690HWu = new C446690HWu();
        c446690HWu.LIZIZ(jSONObject);
        ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJ(4, c446690HWu, null, true);
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public IsSupportWakeUp isSupportWakeUp(Context context) {
        IsSupportWakeUp isSupportWakeUp = new IsSupportWakeUp();
        C0HWX c0hwx = C443700HLh.LIZ;
        isSupportWakeUp.mHasInitEd = c0hwx.LIZJ;
        isSupportWakeUp.mIsSupportWakeUp = ((C0HWM) c0hwx.LJIIJJI()).LIZJ(context).LJLILLLLZI();
        isSupportWakeUp.mIsEnableWakeUp = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(context).LJLJL();
        return isSupportWakeUp;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onBackgroundProcessAlive(String str) {
        AllianceOnlineSettings allianceOnlineSettingsLIZLLL;
        C0HWX c0hwx = C443700HLh.LIZ;
        c0hwx.LJIILIIL().getClass();
        Application application = C0HAY.LIZ;
        if (ToolUtils.LJJIIZ(application)) {
            c0hwx.LJIIJJI().getClass();
            allianceOnlineSettingsLIZLLL = new AllianceOnlineSettings$$SettingImpl(new C0HCM(application, "alliance_sp_online"));
        } else {
            allianceOnlineSettingsLIZLLL = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(application);
        }
        String strLJII = allianceOnlineSettingsLIZLLL.LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onBackgroundProcessAlive]launchComponent:");
        sb.append(str);
        sb.append(" allowTriggerDepthsComponentList:");
        sb.append(strLJII);
        C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(strLJII) && Arrays.asList(strLJII.split(Constants.ACCEPT_TIME_SEPARATOR_SP)).contains(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[onBackgroundProcessAlive]triggerDepths for ");
            sb2.append(str);
            C0HTH.LIZ("WakeUpService", StringBuilderCache.release(sb2));
            try {
                if (ToolUtils.LJJIIZ(application)) {
                    C0HLJ c0hljLJIILIIL = c0hwx.LJIILIIL();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("smp$");
                    sb3.append(str);
                    ((C446540HWf) c0hljLJIILIIL).LJIIL(application, StringBuilderCache.release(sb3), "others_process_alive", null, null);
                } else {
                    String strLJIIJ = ToolUtils.LJIIJ(application);
                    Intent intent = new Intent();
                    intent.setAction("com.bytedance.push.alliance.action.DS_PROCESS");
                    intent.setPackage(application.getPackageName());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strLJIIJ);
                    sb4.append("$");
                    sb4.append(str);
                    intent.putExtra("others_process_alive_component_name", StringBuilderCache.release(sb4));
                    Utils.LJIJ(application, intent);
                }
                C0HTH.LIZ("WakeUpService", "[onBackgroundProcessAlive]finish triggerDepths for " + str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ser.im.WakeUpService", "onBackgroundProcessAlive", "java/lang/Throwable", ProfileManager.VERSION);
                C0HTH.LIZJ("WakeUpService", "[onBackgroundProcessAlive]exception ", th);
            }
        }
    }

    public void startAllianceHook(Context context) {
        C0HWX c0hwx = C443700HLh.LIZ;
        c0hwx.LJIIIIZZ().startInstrumentationMonitor(context);
        if (C0HXK.b == null) {
            synchronized (C0HXK.class) {
                if (C0HXK.b == null) {
                    C0HXK.b = new C0HXK();
                }
            }
        }
        C0HXK c0hxk = C0HXK.b;
        c0hxk.getClass();
        if (ToolUtils.LJJIFFI(context)) {
            C0HY5 c0hy5LIZLLL = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(context).LIZLLL();
            c0hxk.a = c0hy5LIZLLL;
            if (c0hy5LIZLLL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[startHook]enableMonitorStartActivityReturnValue:");
                sb.append(c0hxk.a.a);
                C0HTH.LIZ("AllianceHookerForActivityDepthsMonitor", StringBuilderCache.release(sb));
                if (c0hxk.a.a) {
                    ActivityTaskManagerHooker.getInstance().addMethodInvokeProxy(c0hxk);
                }
            } else {
                C0HTH.LIZ("AllianceHookerForActivityDepthsMonitor", "[startHook]mActivityDepthsSettings is null");
            }
        }
        C447250HYy c447250HYyLJ = C447250HYy.LJ();
        c447250HYyLJ.getClass();
        if (ToolUtils.LJJIFFI(context)) {
            C0HY5 c0hy5LIZLLL2 = ((C0HWM) c0hwx.LJIIJJI()).LIZLLL(context).LIZLLL();
            c447250HYyLJ.c = c0hy5LIZLLL2;
            if (c0hy5LIZLLL2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[startHook]enableMonitorStartActivityReturnValue:");
                sb2.append(c447250HYyLJ.c.a);
                sb2.append(" enableMonitorActivityStartResult：");
                sb2.append(c447250HYyLJ.c.c);
                C0HTH.LIZ("AllianceHookerForOptActivityLifeCycle", StringBuilderCache.release(sb2));
                C0HY5 c0hy5 = c447250HYyLJ.c;
                if (c0hy5.a || c0hy5.c) {
                    c447250HYyLJ.LIZJ();
                    return;
                }
                return;
            }
            C0HTH.LJ("AllianceHookerForOptActivityLifeCycle", "[startHook]mActivityDepthsSettings is null");
        }
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean verifySign(String str, String str2) {
        return C0HRF.LIZ(str, str2);
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public String isRiskDevice(Context context, C446350HVm c446350HVm) {
        return ((C446340HVl) C443700HLh.LIZ.LJIIJ()).LIZIZ(context, c446350HVm);
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void updateSettings(Context context, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sdk_list_strategy");
        if (jSONObjectOptJSONObject != null) {
            C0HTH.LIZ("BDAlliance", "parse NEED_CONNECT_REAL_SDK_SET and NEED_REQUEST_IF_SDK_LIST_IS_EMPTY from SDK_LIST_STRATEGY");
            try {
                jSONObject.put("need_collect_real_sdk_set", jSONObjectOptJSONObject.optBoolean("need_collect_real_sdk_set"));
                jSONObject.put("need_request_if_sdk_list_is_empty", jSONObjectOptJSONObject.optBoolean("need_request_if_sdk_list_is_empty"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.all.co.AllianceServiceImpl", "uset1", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(context).updateSettings(context, jSONObject);
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public boolean isRiskDevice(Context context, boolean z) throws NumberFormatException {
        boolean z2;
        C443700HLh.LIZ.LJIIJ().getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isRsDevice]filterSm:");
        sb.append(z);
        C0HTH.LJ("RsServiceImpl", StringBuilderCache.release(sb));
        boolean zLIZIZ = C446330HVk.LIZIZ(context);
        boolean zLJ = C446330HVk.LJ();
        boolean zLIZ = C444970HQe.LIZ();
        boolean zLIZ2 = C440910HAo.LIZ(context);
        boolean z3 = true;
        boolean zLIZ3 = false;
        if (!zLIZIZ && !zLJ && !zLIZ && !zLIZ2) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z) {
            zLIZ3 = C438910H2w.LIZ(context);
            if (!z2 && zLIZ3) {
                z3 = false;
            }
            z2 = z3;
        }
        if (z2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[isRsDevice]adb:");
            sb2.append(zLIZIZ);
            sb2.append(" debug：");
            sb2.append(zLJ);
            sb2.append(" proxy：");
            sb2.append(zLIZ);
            sb2.append(" usb:");
            sb2.append(zLIZ2);
            sb2.append(" fsSim:");
            sb2.append(z);
            sb2.append(" sim:");
            sb2.append(zLIZ3);
            C0HTH.LJ("RsServiceImpl", StringBuilderCache.release(sb2));
        }
        return z2;
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onApplicationInit(String str, final Context context) {
        C0HZA.LIZIZ("BDAlliance", "onApplicationInit");
        C0HWX c0hwx = C443700HLh.LIZ;
        c0hwx.LJIILL(context);
        ((C446590HWk) c0hwx.LIZLLL()).LIZ = str;
        ((C0HWI) c0hwx.LJI()).LJJII(context, true);
        boolean zLJJIIZ = ToolUtils.LJJIIZ(context);
        if (zLJJIIZ) {
            C0HYQ c0hyqLIZ = C0HYQ.LIZ();
            if (C0HW3.b == null) {
                synchronized (C0HW3.class) {
                    if (C0HW3.b == null) {
                        C0HW3.b = new C0HW3();
                    }
                }
            }
            C0HW3 c0hw3 = C0HW3.b;
            c0hyqLIZ.getClass();
            if (!TextUtils.isEmpty("instrumentation_type_alliance") && c0hw3 != null) {
                ((HashMap) c0hyqLIZ.LIZ).put("instrumentation_type_alliance", c0hw3);
            }
        }
        ((C446590HWk) c0hwx.LIZLLL()).LIZ = str;
        if (zLJJIIZ && ToolUtils.LJIIIIZZ(context).endsWith(":smp")) {
            C440770HAa.LIZJ().LIZLLL(new RunnableC446370HVo(context));
        }
        if (PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCostV2()) {
            C0HD7.LIZ(new Runnable() { // from class: X.0HYM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((C0HLE) AllianceServiceImpl.sAllianceService).LJJIIJ();
                }
            });
        } else {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HYN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((C0HLE) AllianceServiceImpl.sAllianceService).LJJIIJ();
                }
            });
        }
        if (PushCommonSupport.getInstance().getPushConfigurationService().keepOldInitTimeCost()) {
            startAllianceHook(context);
        } else {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HYS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.startAllianceHook(context);
                }
            });
        }
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onEventV3(boolean z, String str, JSONObject jSONObject) {
        ((C0HWL) C443700HLh.LIZ.LJII()).LIZLLL(z, str, jSONObject);
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onEventV3WithHttp(boolean z, String str, JSONObject jSONObject) {
        ((C0HWL) C443700HLh.LIZ.LJII()).LJFF(z, str, jSONObject);
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void reportEventByHttpNow(Context context, String str, JSONObject jSONObject) {
        ((C0HWL) C443700HLh.LIZ.LJII()).LJII(context, str, jSONObject);
    }

    @Override // com.bytedance.android.service.manager.alliance.IAllianceService
    public void onSmpProcessStart(Context context, Object obj, String str, SmpProcessInitCallback smpProcessInitCallback) {
        ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJIIL(context, obj, str, smpProcessInitCallback, null);
    }
}
