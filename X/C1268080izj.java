package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0izj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268080izj implements SensorEventListener {
    public static SensorManager b;
    public static TransmitHandler c;
    public static RunnableC519650KJk d;
    public static Sensor f;
    public static final C1268080izj a = new C1268080izj();
    public static Map<String, ? extends Object> e = MapsKt__MapsKt.emptyMap();
    public static final float[] g = new float[3];
    public static final float[] h = new float[3];
    public static final float[] i = new float[9];
    public static final float[] j = new float[3];

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i2) {
    }

    public final void LIZIZ() {
        TransmitHandler transmitHandler;
        SensorManager sensorManager = b;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        RunnableC519650KJk runnableC519650KJk = d;
        if (runnableC519650KJk != null && (transmitHandler = c) != null) {
            QmiHandler.removeCallbacks2(transmitHandler, runnableC519650KJk);
        }
        b = null;
        c = null;
        d = null;
        e = MapsKt__MapsKt.emptyMap();
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        Sensor sensor = event.sensor;
        if (sensor != null) {
            numValueOf = Integer.valueOf(sensor.getType());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                float[] fArr = event.values;
                float[] fArr2 = g;
                System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
            } else if (numValueOf.intValue() == 2) {
                float[] fArr3 = event.values;
                float[] fArr4 = h;
                System.arraycopy(fArr3, 0, fArr4, 0, fArr4.length);
            }
        }
        float[] fArr5 = i;
        SensorManager.getRotationMatrix(fArr5, null, g, h);
        SensorManager.getOrientation(fArr5, j);
        try {
            double degrees = Math.toDegrees(r0[0]);
            double d2 = 360;
            e = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("heading", String.valueOf((degrees + d2) % d2)));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.poi150", "osen1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(SensorManager sensorManager, Sensor sensor, int i2) {
        C1268080izj c1268080izj = a;
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            sensorManager.registerListener(c1268080izj, sensor, i2);
            return;
        }
        Object[] objArr = {c1268080izj, sensor, Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            sensorManager.registerListener(c1268080izj, sensor, i2);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(1207882506);
        extraInfo.psm = 0;
        com.bytedance.helios.statichook.api.Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        } else {
            sensorManager.registerListener(c1268080izj, sensor, i2);
        }
    }
}
