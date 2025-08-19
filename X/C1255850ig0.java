package X;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ig0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255850ig0 {
    public static final C1255850ig0 LIZ = new C1255850ig0();
    public static final TokenCert LIZIZ = TokenCert.Companion.with("bpea-har_get_system_sensor_request_permission");

    public final Sensor LIZ(SensorManager manager, int i) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return SensorEntry.Companion.getDefaultSensor(manager, i, LIZIZ);
    }
}
