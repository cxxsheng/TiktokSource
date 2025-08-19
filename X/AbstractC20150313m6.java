package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;

/* renamed from: X.13m6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20150313m6 {
    public int LIZ = -1;
    public final SensorManager LIZIZ;
    public boolean LIZJ;
    public final int LIZLLL;
    public final Sensor LJ;
    public final C20150413m7 LJFF;

    public abstract void LIZ(int i, int i2);

    /* JADX WARN: Type inference failed for: r0v6, types: [X.13m7] */
    public AbstractC20150313m6(Context context) {
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.LIZIZ = sensorManager;
        this.LIZLLL = 3;
        Sensor defaultSensor = SensorEntry.Companion.getDefaultSensor(sensorManager, 1, TokenCert.with("bpea-feed_get_system_sensor_request_permission"));
        this.LJ = defaultSensor;
        if (defaultSensor != null) {
            this.LJFF = new SensorEventListener() { // from class: X.13m7
                @Override // android.hardware.SensorEventListener
                public final void onAccuracyChanged(Sensor sensor, int i) {
                }

                @Override // android.hardware.SensorEventListener
                public final void onSensorChanged(SensorEvent sensorEvent) {
                    int iRound;
                    int iRound2;
                    float[] fArr = sensorEvent.values;
                    float f = -fArr[0];
                    float f2 = -fArr[1];
                    float f3 = -fArr[2];
                    if (4.0f * ((f * f) + (f2 * f2)) >= f3 * f3) {
                        iRound = 90 - Math.round(((float) Math.atan2(-f2, f)) * 57.29578f);
                        while (iRound >= 360) {
                            iRound -= 360;
                        }
                        while (iRound < 0) {
                            iRound += 360;
                        }
                        iRound2 = 90 - Math.round(((float) Math.atan2(-f3, (float) Math.sqrt(r7))) * 57.29578f);
                        while (iRound2 > 180) {
                            iRound2 -= 180;
                        }
                        while (iRound2 < 0) {
                            iRound2 += 180;
                        }
                    } else {
                        iRound = -1;
                        iRound2 = -1;
                    }
                    AbstractC20150313m6 abstractC20150313m6 = this.a;
                    if (iRound != abstractC20150313m6.LIZ) {
                        abstractC20150313m6.LIZ = iRound;
                        abstractC20150313m6.LIZ(iRound, iRound2);
                    }
                }
            };
        }
    }
}
