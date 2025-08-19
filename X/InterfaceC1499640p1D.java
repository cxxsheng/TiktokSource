package X;

import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0p1D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public interface InterfaceC1499640p1D extends SensorEventListener {
    List<Integer> L();

    void LJJZZIII(Function1<? super SensorEvent, Unit> function1);

    String getName();

    void reset();
}
