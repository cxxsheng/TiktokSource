package X;

import O.O;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.common.MainProcessEventService;
import com.bytedance.common.component.CommonInstrumentation;
import com.bytedance.common.device.DeviceKeyReceiver;
import com.bytedance.common.model.ProcessEnum;
import com.bytedance.common.process.cross.CrossProcessHelper;
import com.bytedance.common.process.cross.IMethodObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.IKADepend;
import com.bytedance.platform.ka.IKaEventCallback;
import com.bytedance.platform.ka.IKeepAlive;
import com.bytedance.platform.ka.KAHelper;
import com.bytedance.platform.ka.KASoLoader;
import com.bytedance.platform.ka.StrategyConfig;
import com.bytedance.platform.ka.UnDeadLog;
import com.bytedance.push.instr.ka.IKASettings;
import com.bytedance.push.instr.ka.service.MainProcessService;
import com.bytedance.push.instr.ka.service.PushProcessService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HZv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447480HZv implements C0HKX, C0HW7, IMethodObserver {
    public static volatile C447480HZv h;
    public Context b;
    public IKeepAlive c;
    public C448160Hb1 f;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean g = false;
    public final String a = CommonInstrumentation.class.getName();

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

    @Override // X.C0HKY
    public final void LJII(Context context) {
    }

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public final String getMethodName() {
        return "startKaAbility";
    }

    @Override // X.C0HKX
    public final void onStart() {
        C0HZA.LIZIZ("InstrKaPushLifeAdapter", "on did load");
    }

    public static C447480HZv LJIIIZ() {
        if (h == null) {
            synchronized (C447480HZv.class) {
                if (h == null) {
                    h = new C447480HZv();
                }
            }
        }
        return h;
    }

    @Override // X.C0HKX
    public final void LIZJ(Context context) {
        C0HZA.LIZIZ("InstrKaPushLifeAdapter", "initOnApplication");
        if (Build.VERSION.SDK_INT >= 26) {
            LJIIJ(context);
        }
    }

    public final boolean LJIIJ(Context context) {
        if (ToolUtils.LJJIIZ(context)) {
            return false;
        }
        if (!PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mIPushCommonConfiguration.enableInstrKa()) {
            C0HZA.LIZIZ("InstrKaPushLifeAdapter", "BDPushConfiguration#enableInstrKa is false, not start instr ka!!");
            return false;
        }
        return LJIIIIZZ(context);
    }

    public final void LJIIL(Class cls) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(this.b, (Class<?>) cls));
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(this.b, intent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.instr.ka.InstrKaPushLifeAdapter", "stser", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.b, intent, new ServiceConnection() { // from class: X.0HZz
                public AsyncContext _async_context;

                @Override // android.content.ServiceConnection
                public final void onServiceDisconnected(ComponentName componentName) {
                }

                @Override // android.content.ServiceConnection
                public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        this.a.b.unbindService(this);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }
            }, 1);
        }
    }

    public final void LJIIJJI(Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[start]mStarted:");
        sb.append(this.e.get());
        C0HZA.LIZIZ("InstrKaPushLifeAdapter", StringBuilderCache.release(sb));
        if (!this.e.compareAndSet(false, true)) {
            return;
        }
        if (LJIIJ(context)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[start]mIKASettings:");
            sb2.append(this.f);
            C0HZA.LIZIZ("InstrKaPushLifeAdapter", StringBuilderCache.release(sb2));
            if (this.f == null) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[start]enable:");
            sb3.append(this.f.LIZIZ);
            C0HZA.LIZIZ("InstrKaPushLifeAdapter", StringBuilderCache.release(sb3));
            if (!this.f.LIZIZ) {
                return;
            }
            CrossProcessHelper.getInstance().registerMethodObserver(this);
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HZx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0HZA.LIZIZ("InstrKaPushLifeAdapter", "start internal");
                    if (ToolUtils.LJJIFFI(this.a.b)) {
                        C0HZA.LIZIZ("InstrKaPushLifeAdapter", "cur is main process,start push process ka");
                        this.a.LJIIL(PushProcessService.class);
                        if (((IKASettings) C0HTK.LIZ(this.a.b, IKASettings.class)).LJJI().LJIIL) {
                            try {
                                DeviceKeyReceiver.registerMultiTaskListener(new DeviceKeyReceiver.IMultiTaskListener() { // from class: X.0Ha2
                                    @Override // com.bytedance.common.device.DeviceKeyReceiver.IMultiTaskListener
                                    public final void onPressHomeKey() {
                                    }

                                    @Override // com.bytedance.common.device.DeviceKeyReceiver.IMultiTaskListener
                                    public final void enterMultiTask() {
                                        C450820HfJ.LIZJ().onMultiTask();
                                    }
                                });
                                return;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.pus.instr.ka.InstrKaPushLifeAdapter$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                C0HZA.LJ("InstrKaPushLifeAdapter", O.C("error when  registerMultiTaskListener:", th.getLocalizedMessage()));
                                return;
                            }
                        }
                        return;
                    }
                    if (ToolUtils.LJJIII(this.a.b)) {
                        C0HZA.LIZIZ("InstrKaPushLifeAdapter", "cur is push process,start main process ka");
                        this.a.LJIIL(MainProcessService.class);
                    }
                }
            });
            return;
        }
        C0HZA.LJIIIZ("InstrKaPushLifeAdapter", "not start because init failed");
    }

    public final synchronized boolean LJIIIIZZ(final Context context) {
        if (!this.d.compareAndSet(false, true)) {
            return this.g;
        }
        this.b = context;
        C0HYQ c0hyqLIZ = C0HYQ.LIZ();
        c0hyqLIZ.getClass();
        if (!TextUtils.isEmpty("instrumentation_type_ka")) {
            ((HashMap) c0hyqLIZ.LIZ).put("instrumentation_type_ka", this);
        }
        String packageName = context.getPackageName();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[doInit]context is :");
        sb.append(context);
        sb.append(" applicationIs:");
        sb.append(C0HAY.LIZ);
        C0HZA.LIZIZ("InstrKaPushLifeAdapter", StringBuilderCache.release(sb));
        this.f = ((IKASettings) C0HTK.LIZ(context, IKASettings.class)).LJJI();
        StrategyConfig.UndeadBuilder undeadBuilder = new StrategyConfig.UndeadBuilder(C0HAY.LIZ);
        undeadBuilder.setKADepend(new IKADepend() { // from class: X.0Hb0
            @Override // com.bytedance.platform.ka.IKADepend
            public final boolean doubleCheck() {
                return this.LIZIZ.f.LIZJ;
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final boolean enableIfTelephoneInDevMode() {
                return this.LIZIZ.f.LIZ;
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final boolean enableStartInstr() {
                return this.LIZIZ.f.LJI;
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final boolean enableStartTimer() {
                return this.LIZIZ.f.LJII;
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final long getBackgroundProtectInterval() {
                return this.LIZIZ.f.LJ;
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final String getDaemonProcessName() {
                return this.LIZIZ.f.LJFF;
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final IKaEventCallback getEventCallback() {
                return new IKaEventCallback(context) { // from class: X.0HB6
                    public final Context LIZ;

                    {
                        this.LIZ = context;
                    }

                    @Override // com.bytedance.platform.ka.IKaEventCallback
                    public final void onStartFailed(String str) throws JSONException {
                        UnDeadLog.e("KaEventCallback", O.C("onStartKaFailed:", str));
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("result", false);
                            jSONObject.put("error_msg", str);
                            jSONObject.put("cur_process", ToolUtils.LJIIJ(this.LIZ));
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.pus.instr.ka.KaEventCallback", "onStartFailed", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_ka_start_result", jSONObject);
                    }

                    @Override // com.bytedance.platform.ka.IKaEventCallback
                    public final void onStartSuccess(boolean z) throws JSONException {
                        UnDeadLog.d("KaEventCallback", "onStartKaSuccess");
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("result", true);
                            jSONObject.put("cur_process", ToolUtils.LJIIJ(this.LIZ));
                            jSONObject.put("use_native_mode", z);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.pus.instr.ka.KaEventCallback", "onStartSuccess", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        PushServiceManager.get().getPushExternalService().getMultiProcessEventSenderService().onEventV3("bdpush_ka_start_result", jSONObject);
                    }
                };
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final long getTimerTimeStamp() {
                return this.LIZIZ.f.LJIIIIZZ;
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final boolean onlyWorkInBackground() {
                return this.LIZIZ.f.LJIILJJIL;
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final int transactFlags() {
                return this.LIZIZ.f.LJIILIIL;
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final boolean useNativeMode() {
                return this.LIZIZ.f.LJIIJ;
            }

            @Override // com.bytedance.platform.ka.IKADepend
            public final long getActiveTime() {
                return ToolUtils.LJFF() + this.LIZIZ.f.LIZLLL;
            }
        });
        undeadBuilder.setInstrumentationName(this.a);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(packageName);
        sb2.append(":push");
        undeadBuilder.setWatchingProcessName(packageName, StringBuilderCache.release(sb2));
        undeadBuilder.setCurProcessName(ToolUtils.LJIIIIZZ(context));
        undeadBuilder.setSoLoader(new KASoLoader.SoLoader() { // from class: X.0HZy
            @Override // com.bytedance.platform.ka.KASoLoader.SoLoader
            public final boolean loadLibrary(Application application, String str) {
                InterfaceC448540Hbd interfaceC448540Hbd;
                C447790HaQ c447790HaQLIZJ = C0HZ3.LJIJJLI.LIZJ();
                if (c447790HaQLIZJ != null) {
                    interfaceC448540Hbd = c447790HaQLIZJ.LJIJI;
                } else {
                    interfaceC448540Hbd = null;
                }
                if (interfaceC448540Hbd != null) {
                    try {
                        if (C0HZA.LIZ) {
                            C0HZA.LIZ("load so library by DefaultSoLoader");
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                        return true;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.pus.instr.ka.InstrKaPushLifeAdapter$3", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                        UnDeadLog.e("InstrKaPushLifeAdapter", O.C("error when load ", str, " with configuration.mSoLoader "), th);
                    }
                }
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                    return true;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.pus.instr.ka.InstrKaPushLifeAdapter$3", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                    UnDeadLog.e("InstrKaPushLifeAdapter", O.C("error when load ", str, " with System soLoader "), th2);
                    return false;
                }
            }
        });
        this.c = KAHelper.newStrategy(undeadBuilder.build());
        C447490HZw.LIZ().LIZIZ(context);
        this.g = true;
        return true;
    }

    @Override // X.C0HKX
    public final void LJI(Context context, JSONObject jSONObject) {
        LJIIIIZZ(context);
        IKASettings iKASettings = (IKASettings) C0HTK.LIZ(context, IKASettings.class);
        iKASettings.updateSettings(context, jSONObject);
        IKeepAlive iKeepAlive = this.c;
        if (iKeepAlive != null) {
            iKeepAlive.setEnabled(iKASettings.LJJI().LIZIZ);
        }
    }

    @Override // com.bytedance.common.process.cross.IMethodObserver
    public final String onMethodCall(ProcessEnum processEnum, List list) {
        C0HZA.LIZIZ("InstrKaPushLifeAdapter", "onMethodCall");
        IKeepAlive iKeepAlive = this.c;
        if (iKeepAlive != null) {
            iKeepAlive.start();
            return null;
        }
        return null;
    }

    @Override // X.C0HW7
    public final void LJ(Context context, final Bundle bundle) {
        C0HZA.LIZIZ("InstrKaPushLifeAdapter", "onInstrumentationCreate!!");
        if (C0HB4.LIZIZ == null) {
            synchronized (C0HB4.class) {
                if (C0HB4.LIZIZ == null) {
                    C0HB4.LIZIZ = new C0HB4(context);
                }
            }
        }
        final C0HB4 c0hb4 = C0HB4.LIZIZ;
        c0hb4.getClass();
        UnDeadLog.d("InstrumentationImpl", "callApplicationOnCreate");
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0HB1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                UnDeadLog.d("InstrumentationImpl", "callApplicationOnCreate child thread");
                C0HB4 c0hb42 = c0hb4;
                Context context2 = c0hb42.LIZ;
                Bundle bundle2 = bundle;
                UnDeadLog.d("InstrumentationImpl", "onRestartSuccess");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("cur_process", ToolUtils.LJIIJ(context2));
                    if (bundle2 != null) {
                        String string = bundle2.getString("source_process");
                        jSONObject.put("use_native_mode", bundle2.getInt("use_native_mode"));
                        if (!TextUtils.isEmpty(string)) {
                            jSONObject.put("source_process", string);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.pus.instr.ka.InstrumentationImpl", "onRestartSuccess", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[onRestartSuccess]error:");
                    sb.append(e.getLocalizedMessage());
                    UnDeadLog.d("InstrumentationImpl", StringBuilderCache.release(sb));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                Intent intent = new Intent();
                intent.setComponent(new ComponentName(c0hb42.LIZ, (Class<?>) MainProcessEventService.class));
                intent.putExtra(MainProcessEventService.KEY_EVENT_NAME, "bdpush_ka_restart_success");
                intent.putExtra(MainProcessEventService.KEY_EVENT_PARAMS, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                intent.setType(String.valueOf(System.currentTimeMillis()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(c0hb42.LIZ, intent, new ServiceConnection() { // from class: X.0HB2
                    public AsyncContext _async_context;

                    @Override // android.content.ServiceConnection
                    public final void onServiceDisconnected(ComponentName componentName) {
                        UnDeadLog.e("InstrumentationImpl", "onServiceDisconnected");
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                        try {
                            UnDeadLog.d("InstrumentationImpl", "onServiceConnected");
                        } finally {
                            CallbackContextCarrier.restore(zReplay);
                        }
                    }
                }, 1);
                final C0HB4 c0hb43 = c0hb4;
                c0hb43.getClass();
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(c0hb43.LIZ, (Class<?>) PushProcessService.class));
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(c0hb43.LIZ, intent2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pus.instr.ka.InstrumentationImpl", "stser", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(c0hb43.LIZ, intent2, new ServiceConnection() { // from class: X.0HB3
                        public AsyncContext _async_context;

                        @Override // android.content.ServiceConnection
                        public final void onServiceDisconnected(ComponentName componentName) {
                        }

                        @Override // android.content.ServiceConnection
                        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                            try {
                                c0hb43.LIZ.unbindService(this);
                            } finally {
                                CallbackContextCarrier.restore(zReplay);
                            }
                        }
                    }, 1);
                }
            }
        }));
    }
}
