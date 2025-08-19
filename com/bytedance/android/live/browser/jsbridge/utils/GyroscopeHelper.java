package com.bytedance.android.live.browser.jsbridge.utils;

import Y.AConsumerS118S0100000_31;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS504S0200000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class GyroscopeHelper implements SensorEventListener {
    public static final GyroscopeHelper a = new GyroscopeHelper();
    public static SensorManager b;
    public static Sensor c;
    public static int d;
    public static final float[] e;
    public static final float[] f;
    public static final float[] g;
    public static Disposable h;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    static {
        float[] fArr = new float[3];
        int i = 0;
        for (int i2 = 0; i2 < 3; i2++) {
            fArr[i2] = 0.0f;
        }
        e = fArr;
        float[] fArr2 = new float[3];
        int i3 = 0;
        do {
            fArr2[i3] = 0.0f;
            i3++;
        } while (i3 < 3);
        f = fArr2;
        float[] fArr3 = new float[3];
        do {
            fArr3[i] = 0.0f;
            i++;
        } while (i < 3);
        g = fArr3;
    }

    public static String LIZJ() {
        JsonObject jsonObject = new JsonObject();
        float[] fArr = g;
        jsonObject.addProperty("x", Float.valueOf(fArr[0]));
        jsonObject.addProperty("y", Float.valueOf(fArr[1]));
        jsonObject.addProperty("z", Float.valueOf(fArr[2]));
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZIZ() {
        Disposable disposable;
        SensorManager sensorManager = b;
        if (sensorManager != null) {
            sensorManager.unregisterListener(this, c);
        }
        d = 0;
        b = null;
        c = null;
        Disposable disposable2 = h;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = h) != null) {
            disposable.dispose();
        }
        h = null;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        Sensor sensor;
        float[] fArr;
        int i;
        if (sensorEvent != null && (sensor = sensorEvent.sensor) != null && sensor.getType() == 15 && (fArr = sensorEvent.values) != null && fArr.length >= 4) {
            int i2 = d;
            float[] fArr2 = e;
            if (i2 != 2) {
                i = 2;
                LIZ(fArr2, fArr[0], fArr[1], fArr[2], fArr[3]);
                d++;
            } else {
                i = 2;
            }
            if (d == i) {
                float[] fArr3 = f;
                float[] fArr4 = sensorEvent.values;
                LIZ(fArr3, fArr4[0], fArr4[1], fArr4[i], fArr4[3]);
                float[] fArr5 = g;
                fArr5[0] = fArr3[0] - fArr2[0];
                fArr5[1] = fArr3[1] - fArr2[1];
                fArr5[i] = fArr3[i] - fArr2[i];
            }
        }
    }

    public static void LIZLLL(JsBridge2 jsBridge2, IHybridComponent iHybridComponent, long j) {
        Disposable disposable;
        Disposable disposable2 = h;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = h) != null) {
            disposable.dispose();
        }
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        observableCompat.getClass();
        h = ObservableCompat.LIZJ(j, timeUnit).subscribe(new AConsumerS118S0100000_31((Function1) new ALambdaS504S0200000_31(jsBridge2, iHybridComponent, 12), 15), new AConsumerS118S0100000_31((Function1) AFLambdaS369S0000000_15.get$arr$(35), 15));
    }

    public static void LIZ(float[] fArr, double d2, double d3, double d4, double d5) {
        double d6 = 2;
        double d7 = 1;
        double d8 = d3 * d3;
        fArr[0] = (float) Math.atan2((((-d5) * d2) + (d3 * d4)) * d6, d7 - (((d2 * d2) + d8) * d6));
        fArr[1] = (float) Math.asin(((d5 * d3) - (d2 * d4)) * d6);
        fArr[2] = (float) Math.atan2(((d5 * d4) - (d3 * d2)) * d6, d7 - (d6 * (d8 + (d4 * d4))));
    }
}
