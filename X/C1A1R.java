package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Build;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.1A1R, reason: invalid class name */
/* loaded from: classes41.dex */
public abstract class C1A1R {
    public final SensorManager LIZIZ;
    public boolean LIZJ;
    public final int LIZLLL;
    public final Sensor LJ;
    public final C1A1U LJFF;
    public final Sensor LJII;
    public final C1A1T LJIIIIZZ;
    public int LIZ = -1;
    public Boolean LJI = Boolean.FALSE;

    public static void LIZ(SensorManager sensorManager, SensorEventListener sensorEventListener, Sensor sensor, int i) {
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
        extraInfo.setHashTokenValue(1730932734);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        } else {
            sensorManager.registerListener(sensorEventListener, sensor, i);
        }
    }

    public abstract void LIZIZ(float f, int i);

    /* JADX WARN: Type inference failed for: r0v9, types: [X.1A1T] */
    public C1A1R(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.LIZIZ = sensorManager;
        if (this.LIZLLL == 0) {
            this.LIZLLL = 1;
        } else {
            this.LIZLLL = 3;
        }
        SensorEntry.Companion companion = SensorEntry.Companion;
        Sensor defaultSensor = companion.getDefaultSensor(sensorManager, 1, TokenCert.with("bpea-creative_tool_landscape_record_sensor"));
        this.LJ = defaultSensor;
        if (Build.VERSION.SDK_INT >= 30) {
            this.LJII = companion.getDefaultSensor(sensorManager, 36, TokenCert.with("bpea-creative_tool_landscape_record_sensor"));
        }
        if (defaultSensor != null) {
            this.LJFF = new C1A1U(this);
            if (this.LJII != null) {
                this.LJIIIIZZ = new SensorEventListener() { // from class: X.1A1T
                    @Override // android.hardware.SensorEventListener
                    public final void onAccuracyChanged(Sensor sensor, int i) {
                    }

                    @Override // android.hardware.SensorEventListener
                    public final void onSensorChanged(SensorEvent sensorEvent) {
                        if (Math.abs((int) sensorEvent.values[0]) <= 10) {
                            this.a.LJI = Boolean.TRUE;
                        } else {
                            this.a.LJI = Boolean.FALSE;
                        }
                    }
                };
            }
        }
    }
}
