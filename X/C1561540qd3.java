package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0qd3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561540qd3 implements SensorEventListener {
    public float[] a;
    public float[] b;
    public SensorManager c;
    public Sensor d;
    public Sensor e;
    public InterfaceC1561530qd2 f;

    public static void LIZ(SensorManager sensorManager, C1561540qd3 c1561540qd3, Sensor sensor) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            sensorManager.registerListener(c1561540qd3, sensor, 1);
            return;
        }
        Object[] objArr = {c1561540qd3, sensor, 1};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            sensorManager.registerListener(c1561540qd3, sensor, 1);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(436248449);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        } else {
            sensorManager.registerListener(c1561540qd3, sensor, 1);
        }
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float[] fArr;
        InterfaceC1561530qd2 interfaceC1561530qd2;
        if (sensorEvent == null) {
            return;
        }
        int type = sensorEvent.sensor.getType();
        if (type != 1) {
            if (type == 2) {
                this.b = sensorEvent.values;
            }
        } else {
            this.a = sensorEvent.values;
        }
        float[] fArr2 = this.a;
        if (fArr2 != null && (fArr = this.b) != null) {
            float[] fArr3 = new float[9];
            SensorManager.getRotationMatrix(fArr3, null, fArr2, fArr);
            float[] fArr4 = {degrees, 0.0f, 0.0f};
            SensorManager.getOrientation(fArr3, fArr4);
            float degrees = (float) Math.toDegrees(fArr4[0]);
            if (degrees < 0.0f) {
                fArr4[0] = degrees + 360;
            }
            int i = (int) fArr4[0];
            if (i > 0 && (interfaceC1561530qd2 = this.f) != null) {
                interfaceC1561530qd2.LIZ(i);
            }
        }
    }
}
