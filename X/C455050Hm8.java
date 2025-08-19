package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0Hm8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C455050Hm8 {
    public final Handler LIZ;
    public final SensorManager LIZIZ;
    public final int LIZJ;
    public final Sensor LIZLLL;
    public C455060Hm9 LJ;

    public static boolean LIZIZ(SensorManager sensorManager, C455060Hm9 c455060Hm9, Sensor sensor) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(c455060Hm9, sensor, 3);
        }
        Object[] objArr = {c455060Hm9, sensor, 3};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(c455060Hm9, sensor, 3);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(222499860);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(c455060Hm9, sensor, 3);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Hm9] */
    public final boolean LIZ(final InterfaceC455080HmB interfaceC455080HmB, long j) {
        boolean z;
        Runnable runnable;
        boolean zLIZIZ = false;
        if (this.LIZLLL != null && this.LIZIZ != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final ?? r1 = new SensorEventListener(atomicBoolean, interfaceC455080HmB) { // from class: X.0Hm9
                public final AtomicBoolean a;
                public final InterfaceC455080HmB b;

                @Override // android.hardware.SensorEventListener
                public final void onAccuracyChanged(Sensor sensor, int i) {
                }

                @Override // android.hardware.SensorEventListener
                public final void onSensorChanged(SensorEvent sensorEvent) {
                    if (sensorEvent != null && sensorEvent.sensor.getType() == this.c.LIZJ && !this.a.getAndSet(true)) {
                        this.b.LIZ(sensorEvent);
                        SensorManager sensorManager = this.c.LIZIZ;
                        if (sensorManager != null) {
                            try {
                                sensorManager.unregisterListener(this);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.Sensor$SensorCallback", "osen1cha1", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                }

                {
                    this.a = atomicBoolean;
                    this.b = interfaceC455080HmB;
                }
            };
            C455060Hm9 c455060Hm9 = this.LJ;
            if (c455060Hm9 != null) {
                try {
                    this.LIZIZ.unregisterListener(c455060Hm9);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.use88.dat.dev32.Sensor", "asyncCheckUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            this.LJ = r1;
            if (j > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                runnable = new Runnable() { // from class: X.0HmA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!atomicBoolean.getAndSet(true)) {
                            try {
                                this.d.LIZIZ.unregisterListener(r1);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.use88.dat.dev32.Sensor$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                            interfaceC455080HmB.onTimeout();
                        }
                    }
                };
                Message messageObtainMessage = this.LIZ.obtainMessage();
                messageObtainMessage.what = 2;
                messageObtainMessage.obj = runnable;
                this.LIZ.sendMessageDelayed(messageObtainMessage, j);
            } else {
                runnable = null;
            }
            try {
                zLIZIZ = LIZIZ(this.LIZIZ, this.LJ, this.LIZLLL);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.use88.dat.dev32.Sensor", "asyncCheckUpdate", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
            if (!zLIZIZ) {
                this.LIZIZ.unregisterListener(this.LJ);
                this.LJ = null;
                if (z) {
                    QmiHandler.removeMessages2(this.LIZ, 2, runnable);
                }
            }
        }
        return zLIZIZ;
    }

    public C455050Hm8(Context context, Handler handler, int i) {
        this.LIZ = handler;
        this.LIZJ = i;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.LIZIZ = sensorManager;
        if (sensorManager != null) {
            InterfaceC455020Hm5 interfaceC455020Hm5 = (InterfaceC455020Hm5) C455610Hn2.LIZ(InterfaceC455020Hm5.class);
            if (interfaceC455020Hm5 != null) {
                this.LIZLLL = interfaceC455020Hm5.getDefaultSensor(sensorManager, i);
            } else {
                this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, i);
            }
        }
    }
}
