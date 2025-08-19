package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.map.api.model.IMarker;

/* renamed from: X.0wB7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774860wB7 implements SensorEventListener {
    public final SensorManager a;
    public final Sensor b;
    public long c;
    public float d;
    public final Context e;
    public IMarker f;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public final void LIZ() {
        SensorManager sensorManager = this.a;
        Sensor sensor = this.b;
        if (!HeliosOptimize.shouldSkip(100700, sensorManager)) {
            Object[] objArr = {this, sensor, 3};
            if (!HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
                extraInfo.setHashTokenValue(38215801);
                extraInfo.psm = 0;
                Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
                if (resultPreInvoke.isIntercept()) {
                    ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
                    return;
                }
            }
        }
        sensorManager.registerListener(this, sensor, 3);
    }

    public C1774860wB7(Context context) {
        this.e = context;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.a = sensorManager;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 3);
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (System.currentTimeMillis() - this.c >= 100 && sensorEvent.sensor.getType() == 3) {
            int i = 0;
            float f = sensorEvent.values[0];
            int rotation = ((WindowManager) this.e.getSystemService("window")).getDefaultDisplay().getRotation();
            if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation == 3) {
                        i = -90;
                    }
                } else {
                    i = 180;
                }
            } else {
                i = 90;
            }
            float f2 = (f + i) % 360.0f;
            if (f2 > 180.0f) {
                f2 -= 360.0f;
            } else if (f2 < -180.0f) {
                f2 += 360.0f;
            }
            if (Math.abs(this.d - f2) >= 3.0f) {
                if (Float.isNaN(f2)) {
                    f2 = 0.0f;
                }
                this.d = f2;
                IMarker iMarker = this.f;
                if (iMarker != null) {
                    iMarker.setRotateAngle(360.0f - f2);
                }
                this.c = System.currentTimeMillis();
            }
        }
    }
}
