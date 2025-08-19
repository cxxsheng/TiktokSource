package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.xbridge.base.runtime.depend.XBaseRuntime;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.RollRecoveryEntry;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ozb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1498640ozb implements SensorEventListener {
    public static SensorManager b;
    public static TransmitHandler c;
    public static RunnableC1498660ozd d;
    public static final C1498640ozb a = new C1498640ozb();
    public static Map<String, ? extends Object> e = MapsKt__MapsKt.emptyMap();
    public static final float[] f = new float[4];
    public static final float[] g = new float[9];
    public static final float[] h = new float[3];

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    public final void LIZIZ() {
        SensorManager sensorManager = b;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        TransmitHandler transmitHandler = c;
        if (transmitHandler != null) {
            RunnableC1498660ozd runnableC1498660ozd = d;
            if (runnableC1498660ozd == null) {
                Intrinsics.throwUninitializedPropertyAccessException("runnable");
                runnableC1498660ozd = null;
            }
            QmiHandler.removeCallbacks2(transmitHandler, runnableC1498660ozd);
        }
        e = MapsKt__MapsKt.emptyMap();
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.sensor.getType() == 15) {
            float[] fArr = event.values;
            float[] fArr2 = f;
            System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            float[] fArr3 = g;
            SensorManager.getRotationMatrixFromVector(fArr3, fArr2);
            float[] fArr4 = h;
            SensorManager.getOrientation(fArr3, fArr4);
            e = MapsKt__MapsKt.mapOf(TuplesKt.to("yaw", Float.valueOf(-fArr4[0])), TuplesKt.to("pitch", Float.valueOf(-fArr4[1])), TuplesKt.to(RollRecoveryEntry.TYPE, Float.valueOf(fArr4[2])));
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0ozd] */
    public final void LIZ(Context context, final int i) {
        boolean z;
        int i2;
        InterfaceC1495410ouO interfaceC1495410ouO;
        Intrinsics.checkNotNullParameter(context, "context");
        LIZIZ();
        if (i >= 1 && i <= 1000) {
            Object systemService = context.getSystemService("sensor");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            b = (SensorManager) systemService;
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "HardwareGyroscope_init_handler");
            TransmitHandler transmitHandler2 = transmitHandler;
            c = transmitHandler2;
            d = new Runnable() { // from class: X.0ozd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TransmitHandler transmitHandler3 = null;
                    if (!C1498640ozb.e.isEmpty()) {
                        Event event = new Event("onGyroscopeChange", 0L, null);
                        event.setMapParams(C1498640ozb.e);
                        EventCenter.enqueueEvent(event);
                    }
                    TransmitHandler transmitHandler4 = C1498640ozb.c;
                    if (transmitHandler4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("handler");
                    } else {
                        transmitHandler3 = transmitHandler4;
                    }
                    transmitHandler3.postDelayed(this, i);
                }
            };
            SensorManager sensorManager = null;
            if (transmitHandler2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
                transmitHandler2 = null;
            }
            RunnableC1498660ozd runnableC1498660ozd = d;
            if (runnableC1498660ozd == null) {
                Intrinsics.throwUninitializedPropertyAccessException("runnable");
                runnableC1498660ozd = null;
            }
            transmitHandler2.post(runnableC1498660ozd);
            int i3 = 1000 / i;
            if (i3 >= 0 && i3 < 10) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i2 = 3;
            } else if (10 <= i3 && i3 < 30) {
                i2 = 2;
            } else {
                i2 = 1;
            }
            XBaseRuntime instance = XBaseRuntime.Companion.getINSTANCE();
            if (instance != null && (interfaceC1495410ouO = instance.LJIILJJIL) != null) {
                SensorManager sensorManager2 = b;
                if (sensorManager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
                    sensorManager2 = null;
                }
                Sensor sensorLIZ = interfaceC1495410ouO.LIZ(sensorManager2);
                if (sensorLIZ != null) {
                    SensorManager sensorManager3 = b;
                    if (sensorManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sensorManager");
                    } else {
                        sensorManager = sensorManager3;
                    }
                    if (!HeliosOptimize.shouldSkip(100700, sensorManager)) {
                        Object[] objArr = {this, sensorLIZ, Integer.valueOf(i2)};
                        if (!HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                            HeliosApiHook heliosApiHook = new HeliosApiHook();
                            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                            extraInfo.setHashTokenValue(1800077260);
                            extraInfo.psm = 0;
                            Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
                            if (resultPreInvoke.isIntercept()) {
                                ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                                return;
                            }
                        }
                    }
                    sensorManager.registerListener(this, sensorLIZ, i2);
                }
            }
        }
    }
}
