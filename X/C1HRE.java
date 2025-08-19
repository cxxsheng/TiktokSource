package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.os.Build;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HRE, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HRE extends C1HRC {
    public final C1HRF b;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        float[] fArr = event.values;
        int i2 = 0;
        float f = fArr[0];
        float f2 = fArr[1];
        if (f2 > 0.0f && Math.abs(f) < f2) {
            i = 0;
        } else if (f > 0.0f && Math.abs(f2) < f) {
            i = 270;
        } else if (f2 < 0.0f && Math.abs(f) < (-f2)) {
            i = 180;
        } else {
            i = 90;
        }
        if (!TextUtils.equals(Build.MODEL, "vivo X9")) {
            i2 = i;
        }
        if (this.a) {
            this.b.LJI(i2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1HRE(C1HRF mListener, boolean z) {
        super(z);
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        this.b = mListener;
    }
}
