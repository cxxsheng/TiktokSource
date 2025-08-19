package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.ScheduledFuture;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.138r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200042138r implements SensorEventListener, InterfaceC19936012sd {
    public static final TokenCert j = TokenCert.Companion.with("bpea-get_system_magnetic_sensor_request_permission");
    public boolean a;
    public SensorManager b;
    public Sensor c;
    public boolean d;
    public ScheduledFuture<?> h;
    public String e = GeckoXAdapter.INVALID_BUCKET_ID;
    public long f = -1;
    public final ConcurrentLinkedDeque<Float> g = new ConcurrentLinkedDeque<>();
    public final RunnableC200044138t i = new Runnable() { // from class: X.138t
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            SensorManager sensorManager;
            Sensor sensor;
            C200042138r c200042138r = this.a;
            if (c200042138r.d && (sensorManager = c200042138r.b) != null && (sensor = c200042138r.c) != null) {
                sensorManager.unregisterListener(c200042138r, sensor);
                c200042138r.d = false;
            }
        }
    };

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        if (this.d && this.b != null && this.c != null && sensorEvent != null && sensorEvent.sensor.getType() == 2) {
            if (this.g.size() < 300) {
                this.g.add(Float.valueOf(sensorEvent.values[0]));
                this.g.add(Float.valueOf(sensorEvent.values[1]));
                this.g.add(Float.valueOf(sensorEvent.values[2]));
                return;
            }
            if (this.g.size() < 300) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            int i = 0;
            do {
                int i2 = 0;
                do {
                    arrayList.add(CollectionsKt___CollectionsKt.elementAt(this.g, (i * 3) + i2));
                    i2++;
                } while (i2 < 3);
                i++;
            } while (i < 100);
            this.g.clear();
            float[] floatArray = CollectionsKt___CollectionsKt.toFloatArray(arrayList);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C19948512ue c19948512ue = new C19948512ue();
            c19948512ue.LJIIJJI(floatArray, "magnetic_array");
            c19948512ue.LJIIJJI(Long.valueOf(jCurrentTimeMillis), "timestamp");
            MLCommonService.Companion.getClass();
            C03W1.LIZ.onNotifyCommonEvent("magnetic_sensor_change", c19948512ue);
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        SensorManager sensorManager;
        Sensor sensor;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background") && AppMonitor.INSTANCE.isAppBackground()) {
            ScheduledFuture<?> scheduledFuture = this.h;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            if (this.d && (sensorManager = this.b) != null && (sensor = this.c) != null) {
                sensorManager.unregisterListener(this, sensor);
                this.d = false;
            }
        }
    }
}
