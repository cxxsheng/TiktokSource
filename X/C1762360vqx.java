package X;

import android.hardware.SensorEvent;
import android.hardware.SensorManager;

/* renamed from: X.0vqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762360vqx implements InterfaceC1763260vsP {
    public final float[] LIZ = new float[4];
    public final float[] LIZIZ = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    public final float[] LIZJ = new float[9];
    public final float[] LIZLLL = new float[9];
    public long LJ;

    @Override // X.InterfaceC1763260vsP
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (sensorEvent.sensor.getType() != 4) {
            return;
        }
        if (this.LJ != 0) {
            float f = (sensorEvent.timestamp - r2) * 1.0E-9f;
            float[] fArr = sensorEvent.values;
            float f2 = fArr[0];
            float f3 = fArr[1];
            float f4 = fArr[2];
            float fSqrt = (float) Math.sqrt((f2 * f2) + (f3 * f3) + (f4 * f4));
            if (fSqrt > 5120.0f) {
                f2 /= fSqrt;
                f3 /= fSqrt;
                f4 /= fSqrt;
            }
            double d = (fSqrt * f) / 2.0f;
            float fSin = (float) Math.sin(d);
            float fCos = (float) Math.cos(d);
            float[] fArr2 = this.LIZ;
            fArr2[0] = f2 * fSin;
            fArr2[1] = f3 * fSin;
            fArr2[2] = fSin * f4;
            fArr2[3] = fCos;
        }
        this.LJ = sensorEvent.timestamp;
        SensorManager.getRotationMatrixFromVector(this.LIZJ, this.LIZ);
        float[] fArr3 = this.LIZJ;
        float[] fArr4 = this.LIZIZ;
        float[] fArr5 = this.LIZLLL;
        int i = 0;
        do {
            int i2 = 0;
            do {
                float f5 = 0.0f;
                int i3 = 0;
                do {
                    f5 += fArr3[(i * 3) + i3] * fArr4[(i3 * 3) + i2];
                    i3++;
                } while (i3 < 3);
                fArr5[(i * 3) + i2] = f5;
                i2++;
            } while (i2 < 3);
            i++;
        } while (i < 3);
        System.arraycopy(this.LIZLLL, 0, this.LIZIZ, 0, 9);
    }
}
