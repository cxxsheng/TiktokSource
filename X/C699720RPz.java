package X;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;

/* renamed from: X.0RPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699720RPz implements C1HRU {
    @Override // X.C1HRU
    public final Sensor LJIIIIZZ(SensorManager sensorManager, int i, C1HRR c1hrr) {
        TokenCert tokenCertLIZ = null;
        if (sensorManager == null) {
            return null;
        }
        SensorEntry.Companion companion = SensorEntry.Companion;
        if (c1hrr != null) {
            tokenCertLIZ = C1HRQ.LIZ(c1hrr);
        }
        return companion.getDefaultSensor(sensorManager, i, tokenCertLIZ);
    }
}
