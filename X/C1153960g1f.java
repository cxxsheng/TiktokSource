package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.IShakeListener;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.business.shake.ShakeDetectorExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0g1f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153960g1f implements SensorEventListener {
    public long a;
    public long b;
    public volatile IShakeListener g;
    public SensorManager h;
    public Sensor i;
    public String k;
    public int c = 13;
    public int d = 169;
    public long e = 10000000;
    public final C1153990g1i f = new C1153990g1i();
    public final AtomicBoolean j = new AtomicBoolean(false);

    public static void LIZ(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i, Handler handler) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            sensorManager.registerListener(sensorEventListener, sensor, i, handler);
            return;
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i), handler};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            sensorManager.registerListener(sensorEventListener, sensor, i, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z");
        extraInfo.setHashTokenValue(1610076025);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        } else {
            sensorManager.registerListener(sensorEventListener, sensor, i, handler);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public final synchronized void LIZJ() {
        this.j.set(false);
        if (this.i != null) {
            ShakeDetectorExecutor.LIZLLL.getClass();
            Lazy lazy = ShakeDetectorExecutor.LIZIZ;
            KProperty[] kPropertyArr = ShakeDetectorExecutor.LIZ;
            ((Handler) lazy.getValue()).post(new Runnable() { // from class: X.0g1h
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1153990g1i c1153990g1i = this.a.f;
                    while (true) {
                        C1154000g1j c1154000g1j = c1153990g1i.LIZIZ;
                        if (c1154000g1j != null) {
                            c1153990g1i.LIZIZ = c1154000g1j.LIZJ;
                            C1154010g1k c1154010g1k = c1153990g1i.LIZ;
                            c1154000g1j.LIZJ = c1154010g1k.LIZ;
                            c1154010g1k.LIZ = c1154000g1j;
                        } else {
                            c1153990g1i.LIZJ = null;
                            c1153990g1i.LIZLLL = 0;
                            c1153990g1i.LJ = 0;
                            return;
                        }
                    }
                }
            });
            try {
                SensorManager sensorManager = this.h;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this, this.i);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.bu.sha16.LuckyDogShakeDetector", "sto", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("LuckyDogShakeDetector", th.getLocalizedMessage(), th);
            }
            this.h = null;
            this.i = null;
            this.g = null;
        }
    }

    public C1153960g1f(IShakeListener iShakeListener) {
        this.g = iShakeListener;
    }

    public final synchronized boolean LIZIZ(SensorManager sensorManager) {
        boolean z = true;
        if (this.j.get()) {
            return true;
        }
        this.j.set(true);
        if (this.i != null) {
            return true;
        }
        boolean z2 = false;
        if (sensorManager == null) {
            return false;
        }
        try {
            Sensor sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 1);
            this.i = sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor;
            if (sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor != null) {
                this.h = sensorManager;
                this.a = 0L;
                this.b = 0L;
                if (this.e < 10000000) {
                    ShakeDetectorExecutor.LIZLLL.getClass();
                    Lazy lazy = ShakeDetectorExecutor.LIZIZ;
                    KProperty[] kPropertyArr = ShakeDetectorExecutor.LIZ;
                    LIZ(sensorManager, this, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor, 0, (Handler) lazy.getValue());
                } else {
                    ShakeDetectorExecutor.LIZLLL.getClass();
                    Lazy lazy2 = ShakeDetectorExecutor.LIZIZ;
                    KProperty[] kPropertyArr2 = ShakeDetectorExecutor.LIZ;
                    LIZ(sensorManager, this, sensorCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor, 1, (Handler) lazy2.getValue());
                }
            } else {
                z = false;
            }
            z2 = z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.bu.sha16.LuckyDogShakeDetector", "st", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("LuckyDogShakeDetector", th.getLocalizedMessage(), th);
        }
        return z2;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        boolean z;
        C1154000g1j c1154000g1j;
        int i;
        C1154000g1j c1154000g1j2;
        long j = sensorEvent.timestamp;
        if (j - this.a < this.e) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.b < 1500 || !this.j.get()) {
            return;
        }
        this.a = j;
        if (this.g != null) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            if ((f * f) + (f2 * f2) + (f3 * f3) > this.d) {
                z = true;
            } else {
                z = false;
            }
            C1153990g1i c1153990g1i = this.f;
            long j2 = j - c1153990g1i.LJFF;
            while (true) {
                int i2 = c1153990g1i.LIZLLL;
                if (i2 < 4 || (c1154000g1j2 = c1153990g1i.LIZIZ) == null || c1154000g1j2.LIZ >= j2) {
                    break;
                }
                if (c1154000g1j2.LIZIZ) {
                    c1153990g1i.LJ--;
                }
                c1153990g1i.LIZLLL = i2 - 1;
                C1154000g1j c1154000g1j3 = c1154000g1j2.LIZJ;
                c1153990g1i.LIZIZ = c1154000g1j3;
                if (c1154000g1j3 == null) {
                    c1153990g1i.LIZJ = null;
                }
                C1154010g1k c1154010g1k = c1153990g1i.LIZ;
                c1154000g1j2.LIZJ = c1154010g1k.LIZ;
                c1154010g1k.LIZ = c1154000g1j2;
            }
            C1154010g1k c1154010g1k2 = c1153990g1i.LIZ;
            C1154000g1j c1154000g1j4 = c1154010g1k2.LIZ;
            if (c1154000g1j4 == null) {
                c1154000g1j4 = new C1154000g1j();
            } else {
                c1154010g1k2.LIZ = c1154000g1j4.LIZJ;
            }
            c1154000g1j4.LIZ = j;
            c1154000g1j4.LIZIZ = z;
            int length = sensorEvent.values.length;
            c1154000g1j4.LIZJ = null;
            C1154000g1j c1154000g1j5 = c1153990g1i.LIZJ;
            if (c1154000g1j5 != null) {
                c1154000g1j5.LIZJ = c1154000g1j4;
            }
            c1153990g1i.LIZJ = c1154000g1j4;
            if (c1153990g1i.LIZIZ == null) {
                c1153990g1i.LIZIZ = c1154000g1j4;
            }
            c1153990g1i.LIZLLL++;
            if (z) {
                c1153990g1i.LJ++;
            }
            C1153990g1i c1153990g1i2 = this.f;
            C1154000g1j c1154000g1j6 = c1153990g1i2.LIZJ;
            if (c1154000g1j6 != null && (c1154000g1j = c1153990g1i2.LIZIZ) != null && c1154000g1j6.LIZ - c1154000g1j.LIZ >= c1153990g1i2.LJI) {
                int i3 = c1153990g1i2.LJ;
                int i4 = c1153990g1i2.LIZLLL;
                if (i3 >= (i4 >> 1) + (i4 >> 2)) {
                    ArrayList arrayList = new ArrayList();
                    for (C1154000g1j c1154000g1j7 = c1153990g1i2.LIZIZ; c1154000g1j7 != null; c1154000g1j7 = c1154000g1j7.LIZJ) {
                        arrayList.add(c1154000g1j7);
                    }
                    String str = this.k;
                    int i5 = this.c;
                    long j3 = this.e;
                    C1153990g1i c1153990g1i3 = this.f;
                    long j4 = c1153990g1i3.LJI;
                    long j5 = c1153990g1i3.LJFF;
                    if (arrayList.size() > 0 && (i = C1153970g1g.LIZ) <= 10) {
                        C1153970g1g.LIZ = i + 1;
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("luckydog_business_name", str);
                            jSONObject.put("luckydog_acc_threshold", i5);
                            jSONObject.put("luckydog_sample_interval_ms", (j3 / 1000) / 1000);
                            jSONObject.put("luckydog_min_window_size_ms", (j4 / 1000) / 1000);
                            jSONObject.put("luckydog_max_window_size_ms", (j5 / 1000) / 1000);
                            jSONObject.put("luckydog_sample_size", arrayList.size());
                            jSONObject.put("luckydog_sample_list", C1153970g1g.LIZ(arrayList));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("sendTokenCheckEvent() EventName = luckydog_on_shake_sensor_date; params = ");
                            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                            LuckyDogLogger.i("ShakeEventUtils", StringBuilderCache.release(sb));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.bu.sha16.ShakeEventUtils", "sendShakeSensorDataEvent", "java/lang/Throwable", ProfileManager.VERSION);
                            LuckyDogLogger.e("ShakeEventUtils", th.getMessage());
                        }
                        LuckyDogAppLog.onAppLogEvent("luckydog_on_shake_sensor_date", jSONObject);
                    }
                    C1153990g1i c1153990g1i4 = this.f;
                    while (true) {
                        C1154000g1j c1154000g1j8 = c1153990g1i4.LIZIZ;
                        if (c1154000g1j8 != null) {
                            c1153990g1i4.LIZIZ = c1154000g1j8.LIZJ;
                            C1154010g1k c1154010g1k3 = c1153990g1i4.LIZ;
                            c1154000g1j8.LIZJ = c1154010g1k3.LIZ;
                            c1154010g1k3.LIZ = c1154000g1j8;
                        } else {
                            c1153990g1i4.LIZJ = null;
                            c1153990g1i4.LIZLLL = 0;
                            c1153990g1i4.LJ = 0;
                            this.b = jCurrentTimeMillis;
                            ShakeDetectorExecutor.LIZLLL.getClass();
                            ShakeDetectorExecutor.LIZJ.post(new Runnable() { // from class: X.0g1c
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    if (this.a.g != null) {
                                        this.a.g.hearShake();
                                    }
                                }
                            });
                            return;
                        }
                    }
                }
            }
        }
    }
}
