package X;

import Y.ARunnableS176S0200000_45;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.GlobalProxyLancet;
import java.util.concurrent.Executor;

/* renamed from: X.1A1U, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A1U implements SensorEventListener {
    public final Executor a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public final /* synthetic */ C1A1R b;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    public C1A1U(C1A1R c1a1r) {
        this.b = c1a1r;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        this.a.execute(new ARunnableS176S0200000_45(this, sensorEvent, 2));
    }
}
