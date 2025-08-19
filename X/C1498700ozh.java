package X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ozh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1498700ozh implements InterfaceC1499640p1D {
    public static final C1498700ozh a = new C1498700ozh();

    @Override // X.InterfaceC1499640p1D
    public final void LJJZZIII(Function1<? super SensorEvent, Unit> onSensorEvent) {
        Intrinsics.checkNotNullParameter(onSensorEvent, "onSensorEvent");
    }

    @Override // X.InterfaceC1499640p1D
    public final String getName() {
        return "empty";
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
    }

    @Override // X.InterfaceC1499640p1D
    public final void reset() {
    }

    @Override // X.InterfaceC1499640p1D
    public final List<Integer> L() {
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
