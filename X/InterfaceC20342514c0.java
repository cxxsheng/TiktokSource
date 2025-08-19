package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: X.14c0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public interface InterfaceC20342514c0 extends InterfaceC646602Xl {
    double getCpuRate();

    double getCpuSpeed();

    float getTemperature();

    void startMonitorFPS(String str);

    void stopMonitorFPS(String str, Function2<? super Double, ? super JSONObject, Unit> function2);
}
