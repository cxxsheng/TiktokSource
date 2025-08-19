package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0izk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268090izk implements SensorEventListener {
    public float a = -1.0f;
    public float b = -1.0f;
    public final int c;
    public final float[] d;
    public int e;

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
        Intrinsics.checkNotNullParameter(sensor, "sensor");
    }

    public C1268090izk() {
        int smoothLuxWindowSize = PlayerSettingCenter.getSmoothLuxWindowSize();
        this.c = smoothLuxWindowSize;
        float[] fArr = new float[smoothLuxWindowSize];
        for (int i = 0; i < smoothLuxWindowSize; i++) {
            fArr[i] = -1.0f;
        }
        this.d = fArr;
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            float f = event.values[0];
            this.a = f;
            int i = this.c;
            if (i > 0) {
                float fAverageOfFloat = -1.0f;
                if (f <= 0.0f) {
                    this.b = -1.0f;
                    return;
                }
                float[] fArr = this.d;
                int i2 = this.e;
                fArr[i2] = f;
                this.e = (i2 + 1) % i;
                ArrayList arrayList = new ArrayList();
                for (float f2 : fArr) {
                    if (f2 > 0.0f) {
                        arrayList.add(Float.valueOf(f2));
                    }
                }
                if (true ^ arrayList.isEmpty()) {
                    fAverageOfFloat = (float) CollectionsKt___CollectionsKt.averageOfFloat(arrayList);
                }
                this.b = fAverageOfFloat;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pla3.ut.lig26", "osen1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
