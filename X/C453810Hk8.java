package X;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0Hk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453810Hk8 implements SensorEventListener {
    public static final C453810Hk8 a = new C453810Hk8();
    public static final TokenCert b = TokenCert.Companion.with("bpea-poi_map_orientation_sensor");
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final CopyOnWriteArraySet<InterfaceC453820Hk9> d = new CopyOnWriteArraySet<>();
    public static SensorManager e;
    public static Sensor f;
    public static float g;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSensorChanged(android.hardware.SensorEvent r9) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C453810Hk8.onSensorChanged(android.hardware.SensorEvent):void");
    }

    public static boolean LIZ(SensorManager sensorManager, Sensor sensor) {
        C453810Hk8 c453810Hk8 = a;
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(c453810Hk8, sensor, 3);
        }
        Object[] objArr = {c453810Hk8, sensor, 3};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(c453810Hk8, sensor, 3);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(53031850);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            return ((Boolean) resultPreInvoke.getReturnValue()).booleanValue();
        }
        return sensorManager.registerListener(c453810Hk8, sensor, 3);
    }
}
