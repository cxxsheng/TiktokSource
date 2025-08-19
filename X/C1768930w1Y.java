package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.api.sensor.SensorEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0w1Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1768930w1Y {
    public final SensorManager LIZ;
    public final Sensor LIZIZ;
    public float LIZLLL;
    public final float[] LIZJ = new float[3];
    public final CopyOnWriteArrayList<InterfaceC1769360w2F> LJ = new CopyOnWriteArrayList<>();
    public final C1769000w1f LJFF = new SensorEventListener() { // from class: X.0w1f
        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            float f = this.a.LIZLLL;
            if (f != 0.0f) {
                float f2 = (sensorEvent.timestamp - f) * 1.0E-9f;
                float[] fArr = sensorEvent.values;
                float f3 = fArr[0];
                float f4 = fArr[1];
                float f5 = fArr[2];
                float fSqrt = (float) Math.sqrt((f3 * f3) + (f4 * f4) + (f5 * f5));
                float[] fArr2 = this.a.LIZJ;
                float f6 = fArr2[0];
                float[] fArr3 = sensorEvent.values;
                fArr2[0] = f6 + (fArr3[0] * f2);
                fArr2[1] = fArr2[1] + (fArr3[1] * f2);
                fArr2[2] = fArr2[2] + (fArr3[2] * f2);
                float fSqrt2 = (float) Math.sqrt((r5 * r5) + (r2 * r2) + (r1 * r1));
                if (fSqrt > 0.5f || fSqrt2 > 0.5f) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSensorChanged omegaMagnitude = ");
                    sb.append(fSqrt);
                    sb.append(" angle = ");
                    sb.append(fSqrt2);
                    C1766350vxO.LIZ("Gyro", StringBuilderCache.release(sb));
                    Iterator<InterfaceC1769360w2F> it = this.a.LJ.iterator();
                    while (it.hasNext()) {
                        it.next().onChange();
                    }
                    this.a.LIZ();
                }
            }
            this.a.LIZLLL = sensorEvent.timestamp;
        }
    };

    public final void LIZ() {
        C1766350vxO.LIZ("Gyro", "clearAngle");
        float[] fArr = this.LIZJ;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 0.0f;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0w1f] */
    public C1768930w1Y(Context context) {
        C1766350vxO.LIZ("Gyro", "Gyro");
        if (context != null) {
            SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
            this.LIZ = sensorManager;
            this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, 4);
        } else {
            this.LIZ = null;
            this.LIZIZ = null;
            C1766350vxO.LIZIZ("Gyro", "Gyro init failed, no context");
        }
    }

    public final void LIZJ(C1769030w1i c1769030w1i, Cert cert) {
        if (this.LIZ != null && this.LIZIZ != null) {
            C1766350vxO.LIZLLL("Gyro", "unregister sensor, Cert: " + cert);
            this.LJ.remove(c1769030w1i);
            if (this.LJ.isEmpty()) {
                try {
                    SensorEntry.unregisterListener(this.LIZ, this.LJFF, this.LIZIZ, cert);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttv2.focusmanager.Gyro", "unr1", "java/lang/Exception", ProfileManager.VERSION);
                    C1766350vxO.LJFF("Gyro", "sensorManager unregister listener exception occurred.", e);
                }
                C1766350vxO.LIZ("Gyro", "sensorManager unregister listener");
            }
            LIZ();
            return;
        }
        C1766350vxO.LIZIZ("Gyro", "unregister sensor, mSensorManager or mSensor is null.");
    }

    public final void LIZIZ(C1769030w1i c1769030w1i, Handler handler, Cert cert) {
        if (this.LIZ != null && this.LIZIZ != null) {
            if (this.LJ.contains(c1769030w1i)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register sensor, Cert: ");
            sb.append(cert);
            C1766350vxO.LIZLLL("Gyro", StringBuilderCache.release(sb));
            this.LJ.add(c1769030w1i);
            if (this.LJ.size() == 1) {
                try {
                    SensorEntry.registerListener(this.LIZ, this.LJFF, this.LIZIZ, 3, handler, cert);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.ttv2.focusmanager.Gyro", "reg", "java/lang/Exception", ProfileManager.VERSION);
                    C1766350vxO.LJFF("Gyro", "sensorManager register listener exception occurred.", e);
                    this.LJ.remove(c1769030w1i);
                }
                C1766350vxO.LIZ("Gyro", "sensorManager register listener");
            }
            LIZ();
            return;
        }
        C1766350vxO.LIZIZ("Gyro", "register sensor, mSensorManager or mSensor is null.");
    }
}
