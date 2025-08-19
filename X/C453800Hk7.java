package X;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hk7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C453800Hk7 {
    @JvmStatic
    public static final Sensor LIZIZ(SensorManager manager, TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            return SensorEntry.Companion.getDefaultSensorUnsafe(manager, 1, tokenCert);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(manager, 1);
    }

    @JvmStatic
    public static final Sensor LIZ(SensorManager manager, int i, TokenCert tokenCert) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (LiveInfraSettingKeys.LIVE_BPEA_SWITCH.getValue().booleanValue()) {
            return SensorEntry.Companion.getDefaultSensor(manager, i, tokenCert);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor(manager, i);
    }
}
