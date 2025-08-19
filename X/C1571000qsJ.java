package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571000qsJ implements SensorEventListener, DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final SensorManager b;
    public final Sensor c;
    public final int d;
    public final Function1<Float, Unit> e;
    public boolean f;
    public float g;
    public final List<Function1<Float, Unit>> h;

    public static boolean LIZIZ(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(sensorEventListener, sensor, i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-1182413612);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(sensorEventListener, sensor, i);
    }

    public static void LIZJ(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            sensorManager.registerListener(sensorEventListener, sensor, i);
            return;
        }
        Object[] objArr = {sensorEventListener, sensor, Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            sensorManager.registerListener(sensorEventListener, sensor, i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(1328265620);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        } else {
            sensorManager.registerListener(sensorEventListener, sensor, i);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final void LIZLLL() {
        Iterator<Function1<Float, Unit>> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().invoke(Float.valueOf(this.g));
        }
        ((ArrayList) this.h).clear();
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        try {
            LIZJ(this.b, this, this.c, this.d);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pe.bri6.BrightnessSensorObserver", "ost", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        try {
            this.b.unregisterListener(this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pe.bri6.BrightnessSensorObserver", "osto", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZ(Function1<? super Float, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        float f = this.g;
        if (f < 0.0f && f != -6.0f) {
            ((ArrayList) this.h).add(callback);
        } else {
            callback.invoke(Float.valueOf(f));
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (!this.f) {
            this.f = true;
            this.a.getLifecycle().removeObserver(this);
            try {
                this.b.unregisterListener(this);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pe.bri6.BrightnessSensorObserver", "unr1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            this.e.invoke(Float.valueOf(-2.0f));
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent != null && sensorEvent.sensor.getType() == 5) {
            float[] values = sensorEvent.values;
            Intrinsics.checkNotNullExpressionValue(values, "values");
            if (values.length != 0) {
                if (this.g < 0.0f && !this.f) {
                    this.g = sensorEvent.values[0];
                    LIZLLL();
                } else {
                    this.g = sensorEvent.values[0];
                }
                this.e.invoke(Float.valueOf(this.g));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1571000qsJ(FragmentActivity activity, SensorManager sensorManager, Sensor lightSensor, int i, Long l, Function1<? super Float, Unit> onUpdateBrightness) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sensorManager, "sensorManager");
        Intrinsics.checkNotNullParameter(lightSensor, "lightSensor");
        Intrinsics.checkNotNullParameter(onUpdateBrightness, "onUpdateBrightness");
        this.a = activity;
        this.b = sensorManager;
        this.c = lightSensor;
        this.d = i;
        this.e = onUpdateBrightness;
        this.g = -1.0f;
        this.h = new ArrayList();
        activity.getLifecycle().addObserver(this);
        try {
            if (LIZIZ(sensorManager, this, lightSensor, i)) {
                if (l != null) {
                    HandlerC276560Alv handlerC276560Alv = new HandlerC276560Alv(this.a);
                    QmiHandler.setName2(handlerC276560Alv, "BrightnessSensorObserver_<init>");
                    handlerC276560Alv.postDelayed(new Runnable() { // from class: X.0qsK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1571000qsJ c1571000qsJ = this.a;
                            if (c1571000qsJ.g < 0.0f && !c1571000qsJ.f) {
                                c1571000qsJ.g = -4.0f;
                                c1571000qsJ.LIZLLL();
                            }
                        }
                    }, l.longValue());
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pe.bri6.BrightnessSensorObserver", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.g = -6.0f;
    }
}
