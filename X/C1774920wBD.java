package X;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.journeyapps.barcodescanner.camera.CameraSettings;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wBD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1774920wBD implements SensorEventListener {
    public final C1774870wB8 a;
    public final TransmitHandler b;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        final boolean z = false;
        float f = sensorEvent.values[0];
        if (this.a != null) {
            if (f <= 45.0f) {
                final boolean z2 = true;
                this.b.post(new Runnable() { // from class: X.0wBM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.a.LJ(z2);
                    }
                });
            } else {
                if (f < 450.0f) {
                    return;
                }
                this.b.post(new Runnable() { // from class: X.0wBM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.a.LJ(z);
                    }
                });
            }
        }
    }

    public C1774920wBD(Context context, C1774870wB8 c1774870wB8, CameraSettings cameraSettings) {
        this.a = c1774870wB8;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "AmbientLightManager_<init>_handler");
        this.b = transmitHandler;
    }
}
