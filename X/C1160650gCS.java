package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;

/* renamed from: X.0gCS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160650gCS {
    public Sensor LIZ;
    public SensorManager LIZIZ;
    public boolean LIZJ;
    public volatile boolean LIZLLL;
    public boolean LJ;
    public volatile int LJFF;
    public volatile boolean LJI;
    public InterfaceC1160940gCv LJII;
    public InterfaceC1160930gCu LJIIIIZZ;
    public String LJIIIZ = "success";
    public final C1160640gCR LJIIJ = new SensorEventListener() { // from class: X.0gCR
        public int a;
        public long b;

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
                            C1160470gCA.LIZ("StepSensorManager", StringBuilderCache.release(sb));
                            return;
                        }
                    }
                    this.c.LJFF = (int) j;
                    if (this.c.LJFF > this.a) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("totalWalkStep");
                        sb2.append(this.c.LJFF);
                        C1160470gCA.LIZ("onSensorChanged", StringBuilderCache.release(sb2));
                    }
                    this.a = this.c.LJFF;
                    this.b = System.currentTimeMillis();
                    if (!this.c.LJI) {
                        C1160650gCS c1160650gCS = this.c;
                        InterfaceC1160930gCu interfaceC1160930gCu = c1160650gCS.LJIIIIZZ;
                        int i3 = c1160650gCS.LJFF;
                        C1160790gCg c1160790gCg = (C1160790gCg) interfaceC1160930gCu;
                        c1160790gCg.LIZ.LJ = true;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("totalWalkStep:");
                        sb3.append(i3);
                        StringBuilderCache.release(sb3);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("totalWalkStep:");
                        sb4.append(i3);
                        C1160470gCA.LIZ("LuckyCatPedometerSystemPedometer", StringBuilderCache.release(sb4));
                        c1160790gCg.LIZ.LIZIZ("init", true);
                        int i4 = c1160790gCg.LIZ.LJI;
                        boolean z = c1160790gCg.LIZ.LJ;
                        C1160630gCQ c1160630gCQ = c1160790gCg.LIZ;
                        C1160440gC7.LIZ(i4, c1160630gCQ.LIZJ, z, c1160630gCQ.LJIIJ);
                        if (c1160790gCg.LIZ.LJIIIZ) {
                            C1160630gCQ c1160630gCQ2 = c1160790gCg.LIZ;
                            c1160630gCQ2.getClass();
                            PthreadTimer pthreadTimer = new PthreadTimer("SystemPedometer");
                            c1160630gCQ2.LIZLLL = pthreadTimer;
                            final C1160630gCQ c1160630gCQ3 = c1160790gCg.LIZ;
                            c1160630gCQ3.getClass();
                            TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.0gCU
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
                                    c1160630gCQ3.LIZIZ("timer", true);
                                    c1160630gCQ3.LJIILIIL++;
                                    if (c1160630gCQ3.LJIILIIL % 120 == 0) {
                                        c1160630gCQ3.LJIILIIL = 0;
                                        c1160630gCQ3.LJIIL = true;
                                    } else {
                                        c1160630gCQ3.LJIIL = false;
                                    }
                                }
                            };
                            c1160630gCQ3.getClass();
                            pthreadTimer.schedule(transmitTimerTask, ImSdkSlowDbOpCostLimitSettings.DEFAULT, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                        }
                        C1160440gC7.LIZJ("sensor_working");
                        C1160470gCA.LIZ("StepSensorManager", "onSensorChanged sensor start working");
                        this.c.LJI = true;
                    }
                    C1160650gCS c1160650gCS2 = this.c;
                    InterfaceC1160940gCv interfaceC1160940gCv = c1160650gCS2.LJII;
                    if (interfaceC1160940gCv != null) {
                        int i5 = c1160650gCS2.LJFF;
                        final C1160750gCc c1160750gCc = (C1160750gCc) interfaceC1160940gCv;
                        C1160630gCQ c1160630gCQ4 = c1160750gCc.LIZIZ;
                        int i6 = (i5 - c1160630gCQ4.LIZJ) + c1160630gCQ4.LIZIZ;
                        if (i6 > c1160750gCc.LIZIZ.LJI) {
                            c1160750gCc.LIZIZ.LJI = i6;
                            C1160630gCQ c1160630gCQ5 = c1160750gCc.LIZIZ;
                            c1160630gCQ5.LIZ.LIZIZ("key_today_walk_step", c1160630gCQ5.LJI);
                        }
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "SystemPedometer$4_updateTotalStep");
                        transmitHandler.post(new Runnable() { // from class: X.0gCW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1160750gCc c1160750gCc2 = c1160750gCc;
                                InterfaceC1160880gCp interfaceC1160880gCp = c1160750gCc2.LIZ;
                                if (interfaceC1160880gCp != null) {
                                    interfaceC1160880gCp.LIZ(c1160750gCc2.LIZIZ.LIZ());
                                }
                            }
                        });
                    }
                }
            }
        }

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
            C1160470gCA.LIZ("LuckyCatPedometerSystemPedometer", "onAccuracyChanged");
        }
    };

    public static boolean LIZ(SensorManager sensorManager, C1160640gCR c1160640gCR, Sensor sensor) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(c1160640gCR, sensor, 0);
        }
        Object[] objArr = {c1160640gCR, sensor, 0};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(c1160640gCR, sensor, 0);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(1557470142);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(c1160640gCR, sensor, 0);
    }
}
