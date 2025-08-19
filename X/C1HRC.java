package X;

import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1HRC, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1HRC implements SensorEventListener {
    public boolean a;

    public C1HRC(boolean z) {
        this.a = z;
    }

    public static double LIZ(SensorEvent sensorEvent) {
        Intrinsics.checkNotNullParameter(sensorEvent, "sensorEvent");
        long j = sensorEvent.timestamp;
        long jAbs = Math.abs(System.nanoTime() - j);
        long jAbs2 = Math.abs(SystemClock.elapsedRealtimeNanos() - j);
        return r4 - RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(jAbs, jAbs2), Math.abs((SystemClock.uptimeMillis() * 1000000) - j));
    }
}
