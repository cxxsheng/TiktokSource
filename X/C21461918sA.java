package X;

import Y.ARunnableS380S0100000_44;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.excitingvideo.dynamicad.shake.ShakeDetectorExecutor;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18sA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21461918sA implements SensorEventListener {
    public static final int g;
    public static final long h;
    public InterfaceC21462718sI a;
    public final AtomicBoolean b;
    public final ConcurrentLinkedQueue<C21462018sB> c;
    public Sensor d;
    public SensorManager e;
    public long f;

    public static void LIZ(SensorManager sensorManager, C21461918sA c21461918sA, Sensor sensor, Handler handler) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            sensorManager.registerListener(c21461918sA, sensor, 2, handler);
            return;
        }
        Object[] objArr = {c21461918sA, sensor, 2, handler};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            sensorManager.registerListener(c21461918sA, sensor, 2, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z");
        extraInfo.setHashTokenValue(270732195);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        } else {
            sensorManager.registerListener(c21461918sA, sensor, 2, handler);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    static {
        C19910612oX c19910612oX;
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings == null || (c19910612oX = settings.LJJIIZI()) == null) {
            c19910612oX = new C19910612oX(2, 1, 3, 100, 15.0f);
        }
        g = c19910612oX.LJFF();
        h = c19910612oX.LJ() * 1000 * 1000 * 1000;
    }

    public final synchronized void LIZIZ() {
        Sensor sensor = this.d;
        if (sensor != null) {
            try {
                SensorManager sensorManager = this.e;
                if (sensorManager != null) {
                    sensorManager.unregisterListener(this, sensor);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.exc.dyn23.sha16.RewardAdShakeDetector", "sto", "java/lang/Throwable", ProfileManager.VERSION);
                RewardLogUtils.error("RewardAdShakeDetector:stop listening error.", th);
            }
            ((Handler) ShakeDetectorExecutor.LIZ.getValue()).post(new Runnable() { // from class: X.18sC
                @Override // java.lang.Runnable
                public final void run() {
                    C21461918sA this$0 = this.a;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    this$0.c.clear();
                }
            });
            this.b.set(false);
        } else {
            this.b.set(false);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        boolean zAdd;
        if (sensorEvent == null) {
            return;
        }
        C21462018sB c21462018sB = new C21462018sB(sensorEvent);
        if (this.c.isEmpty() && c21462018sB.LIZ()) {
            zAdd = this.c.add(c21462018sB);
        } else {
            C21462018sB c21462018sB2 = (C21462018sB) CollectionsKt___CollectionsKt.lastOrNull(this.c);
            if (c21462018sB2 != null && c21462018sB.LIZ - c21462018sB2.LIZ >= C21462018sB.LJFF) {
                if ((Float.floatToRawIntBits(c21462018sB.LIZIZ) ^ Float.floatToRawIntBits(c21462018sB2.LIZIZ)) >= 0) {
                    if ((Float.floatToRawIntBits(c21462018sB.LIZJ) ^ Float.floatToRawIntBits(c21462018sB2.LIZJ)) >= 0) {
                        float f = c21462018sB.LIZLLL;
                        if ((Float.floatToRawIntBits(c21462018sB2.LIZLLL) ^ Float.floatToRawIntBits(f)) >= 0) {
                            return;
                        }
                    }
                }
                if (c21462018sB.LIZ()) {
                    zAdd = this.c.add(c21462018sB);
                } else {
                    return;
                }
            } else {
                return;
            }
        }
        if (zAdd) {
            while (!this.c.isEmpty()) {
                if (c21462018sB.LIZ - ((C21462018sB) CollectionsKt___CollectionsKt.first(this.c)).LIZ <= C21462018sB.LJ) {
                    break;
                } else {
                    this.c.poll();
                }
            }
            if (this.c.size() > g) {
                long j = c21462018sB.LIZ;
                if (j - this.f > h) {
                    this.f = j;
                    this.c.clear();
                    ShakeDetectorExecutor.LIZIZ.post(new ARunnableS380S0100000_44(this, 88));
                }
            }
        }
    }

    public C21461918sA(Context context, C21461518s6 c21461518s6) {
        SensorManager sensorManager;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c21461518s6;
        this.b = new AtomicBoolean(false);
        this.c = new ConcurrentLinkedQueue<>();
        Object systemService = context.getSystemService("sensor");
        if (systemService instanceof SensorManager) {
            sensorManager = (SensorManager) systemService;
        } else {
            sensorManager = null;
        }
        this.e = sensorManager;
    }
}
