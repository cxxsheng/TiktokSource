package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.googlecode.mp4parser.boxes.mp4.samplegrouping.RollRecoveryEntry;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ozc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1498650ozc implements SensorEventListener {
    public static SensorManager b;
    public static TransmitHandler c;
    public static RunnableC1498670oze d;
    public static final C1498650ozc a = new C1498650ozc();
    public static Map<String, ? extends Object> e = MapsKt__MapsKt.emptyMap();
    public static final float[] f = new float[4];
    public static final float[] g = new float[9];
    public static final float[] h = new float[3];

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    public final void LIZ() {
        TransmitHandler transmitHandler;
        SensorManager sensorManager = b;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this);
        }
        RunnableC1498670oze runnableC1498670oze = d;
        if (runnableC1498670oze != null && (transmitHandler = c) != null) {
            QmiHandler.removeCallbacks2(transmitHandler, runnableC1498670oze);
        }
        b = null;
        c = null;
        d = null;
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
}
