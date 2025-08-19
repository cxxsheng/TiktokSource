package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;

/* renamed from: X.0gCN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160600gCN implements InterfaceC1160290gBs {
    public final /* synthetic */ Context LIZ;
    public final /* synthetic */ C1160620gCP LIZIZ;

    /* JADX WARN: Type inference failed for: r0v18, types: [X.0gCO] */
    public final void LIZ() {
        final C1160620gCP c1160620gCP = this.LIZIZ;
        Context context = this.LIZ;
        c1160620gCP.getClass();
        C1160660gCT c1160660gCT = C1159810gB6.LIZ;
        C1160800gCh c1160800gCh = new C1160800gCh(c1160620gCP);
        C1159200gA7.LIZ("LuckyCatPedometerSystemPedometer", "sensor_init_start");
        c1160660gCT.LIZIZ = C1160350gBy.LIZ(context).LIZ.getBoolean("key_sensor_is_support", false);
        c1160660gCT.LJFF = c1160800gCh;
        try {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            c1160660gCT.LIZ = sensorManager;
            if (sensorManager == null) {
                c1160660gCT.LJI = "sensor_manager_null";
            } else {
                Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 19);
                if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor == null) {
                    c1160660gCT.LJI = "step_count_null";
                } else if (!C1160660gCT.LIZ(c1160660gCT.LIZ, new SensorEventListener() { // from class: X.0gCO
                    public int a;
                    public long b;
                    public final /* synthetic */ C1160660gCT c = C1159810gB6.LIZ;

                    @Override // android.hardware.SensorEventListener
                    public final void onSensorChanged(SensorEvent sensorEvent) {
                        if (19 == sensorEvent.sensor.getType()) {
                            long j = (long) sensorEvent.values[0];
                            if (j >= 0 && j <= 20000000 && String.valueOf(j).length() < 9) {
                                int i = this.a;
                                if (i > 0) {
                                    int i2 = ((int) j) - i;
                                    long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
                                    if (i2 > 20000 && jCurrentTimeMillis > 1000000) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("step error:");
                                        sb.append(i2);
                                        sb.append(", interval time");
                                        sb.append(jCurrentTimeMillis);
                                        C1159200gA7.LIZ("StepSensorManager", StringBuilderCache.release(sb));
                                        return;
                                    }
                                }
                                this.c.LIZJ = (int) j;
                                if (this.c.LIZJ > this.a) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("totalWalkStep");
                                    sb2.append(this.c.LIZJ);
                                    C1159200gA7.LIZ("onSensorChanged", StringBuilderCache.release(sb2));
                                }
                                this.a = this.c.LIZJ;
                                this.b = System.currentTimeMillis();
                                if (!this.c.LIZLLL) {
                                    C1160660gCT c1160660gCT2 = this.c;
                                    InterfaceC1160910gCs interfaceC1160910gCs = c1160660gCT2.LJFF;
                                    int i3 = c1160660gCT2.LIZJ;
                                    C1160800gCh c1160800gCh2 = (C1160800gCh) interfaceC1160910gCs;
                                    c1160800gCh2.LIZ.LJ = true;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("totalWalkStep:");
                                    sb3.append(i3);
                                    StringBuilderCache.release(sb3);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("totalWalkStep:");
                                    sb4.append(i3);
                                    C1159200gA7.LIZ("LuckyCatPedometerSystemPedometer", StringBuilderCache.release(sb4));
                                    c1160800gCh2.LIZ.LIZIZ("init", true);
                                    int i4 = c1160800gCh2.LIZ.LJI;
                                    boolean z = c1160800gCh2.LIZ.LJ;
                                    C1160620gCP c1160620gCP2 = c1160800gCh2.LIZ;
                                    C1160430gC6.LIZ(i4, c1160620gCP2.LIZJ, z, c1160620gCP2.LJIIIZ);
                                    C1160620gCP c1160620gCP3 = c1160800gCh2.LIZ;
                                    if (c1160620gCP3.LIZLLL == null) {
                                        c1160620gCP3.LIZLLL = new PthreadTimer("SystemPedometer");
                                    }
                                    PthreadTimer pthreadTimer = c1160620gCP3.LIZLLL;
                                    final C1160620gCP c1160620gCP4 = c1160800gCh2.LIZ;
                                    c1160620gCP4.getClass();
                                    TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.0gCV
                                        public CallbackRunnable _d_p;

                                        @Override // java.util.TimerTask, java.lang.Runnable
                                        public final void run() {
                                            try {
                                                StackCarrier.replay(this);
                                                LIZ();
                                            } finally {
                                                StackCarrier.restore(this);
                                            }
                                        }

                                        public final void LIZ() {
                                            c1160620gCP4.LIZIZ("timer", true);
                                            c1160620gCP4.LJIIL++;
                                            if (c1160620gCP4.LJIIL % 120 == 0) {
                                                c1160620gCP4.LJIIL = 0;
                                                c1160620gCP4.LJIIJJI = true;
                                            } else {
                                                c1160620gCP4.LJIIJJI = false;
                                            }
                                        }
                                    };
                                    c1160620gCP4.getClass();
                                    pthreadTimer.schedule(transmitTimerTask, ImSdkSlowDbOpCostLimitSettings.DEFAULT, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                                    C1160430gC6.LIZJ("sensor_working");
                                    C1159200gA7.LIZ("StepSensorManager", "onSensorChanged sensor start working");
                                    this.c.LIZLLL = true;
                                }
                                C1160660gCT c1160660gCT3 = this.c;
                                InterfaceC1160280gBr interfaceC1160280gBr = c1160660gCT3.LJ;
                                if (interfaceC1160280gBr != null) {
                                    int i5 = c1160660gCT3.LIZJ;
                                    final C1159410gAS c1159410gAS = (C1159410gAS) interfaceC1160280gBr;
                                    C1160620gCP c1160620gCP5 = c1159410gAS.LIZIZ;
                                    int i6 = (i5 - c1160620gCP5.LIZJ) + c1160620gCP5.LIZIZ;
                                    if (i6 > c1159410gAS.LIZIZ.LJI) {
                                        c1159410gAS.LIZIZ.LJI = i6;
                                        C1160620gCP c1160620gCP6 = c1159410gAS.LIZIZ;
                                        c1160620gCP6.LIZ.LIZIZ("key_today_walk_step", c1160620gCP6.LJI);
                                    }
                                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                                    QmiHandler.setName2(transmitHandler, "SystemPedometer$4_updateTotalStep");
                                    transmitHandler.post(new Runnable() { // from class: X.0gAT
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1159410gAS c1159410gAS2 = c1159410gAS;
                                            InterfaceC1160020gBR interfaceC1160020gBR = c1159410gAS2.LIZ;
                                            if (interfaceC1160020gBR != null) {
                                                interfaceC1160020gBR.LIZ(c1159410gAS2.LIZIZ.LIZ());
                                            }
                                        }
                                    });
                                }
                            }
                        }
                    }

                    @Override // android.hardware.SensorEventListener
                    public final void onAccuracyChanged(Sensor sensor, int i) {
                        C1159200gA7.LIZ("LuckyCatPedometerSystemPedometer", "onAccuracyChanged");
                    }
                }, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor)) {
                    c1160660gCT.LJI = "not_register";
                    C1160430gC6.LIZJ("not_support_no_register");
                    C1159200gA7.LIZ("StepSensorManager", "not_support_no_register");
                } else {
                    C1160430gC6.LIZJ("sensor_register_success");
                    C1159200gA7.LIZ("StepSensorManager", "sensor_init_success");
                    if (!c1160660gCT.LIZIZ) {
                        c1160660gCT.LIZIZ = true;
                        SharedPreferences.Editor editorEdit = C1160350gBy.LIZ(context).LIZ.edit();
                        editorEdit.putBoolean("key_sensor_is_support", true);
                        editorEdit.apply();
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.pedometer.im.man.StepSensorManager", "in", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error_");
            sb.append(th.getMessage());
            c1160660gCT.LJI = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("not_support_");
            sb2.append(th.getMessage());
            C1160430gC6.LIZJ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("not_support_");
            sb3.append(th.getMessage());
            C1159200gA7.LIZ("StepSensorManager", StringBuilderCache.release(sb3));
        }
        IntentFilter intentFilter = new IntentFilter();
        c1160620gCP.LJII = intentFilter;
        intentFilter.addAction("android.intent.action.TIME_SET");
        c1160620gCP.LJII.addAction("android.intent.action.TIMEZONE_CHANGED");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, new BroadcastReceiver() { // from class: X.0H40
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground()) {
                    if (intent != null) {
                        if (!JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                            PlayerJatoHelper.onReceiverReceive();
                        }
                    } else {
                        return;
                    }
                } else if (intent == null) {
                    return;
                }
                if ("android.intent.action.TIME_SET".equals(intent.getAction()) || "android.intent.action.TIMEZONE_CHANGED".equals(intent.getAction())) {
                    C1160620gCP c1160620gCP2 = c1160620gCP;
                    c1160620gCP2.LIZIZ("TimeChangeReceiver", c1160620gCP2.LJ);
                }
            }
        }, c1160620gCP.LJII);
        C1160430gC6.LIZJ("update_time_success");
        C1159200gA7.LIZ("LuckyCatPedometerSystemPedometer", "update_time_success");
    }

    public C1160600gCN(C1160620gCP c1160620gCP, Context context) {
        this.LIZIZ = c1160620gCP;
        this.LIZ = context;
    }
}
