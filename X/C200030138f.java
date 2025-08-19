package X;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.138f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200030138f {
    public static C1255850ig0 LIZ;

    public static Sensor LIZ(SensorManager sensorManager, int i) {
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ISensorProvider getDefaultSensor, useBPEA:");
            sb.append(C200027138c.LIZ);
            sb.append(" sProvider:");
            sb.append(LIZ);
            StringBuilderCache.release(sb);
        }
        C1255850ig0 c1255850ig0 = LIZ;
        if (c1255850ig0 != null && C200027138c.LIZ) {
            return c1255850ig0.LIZ(sensorManager, i);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(sensorManager, i);
    }
}
