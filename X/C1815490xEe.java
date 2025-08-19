package X;

import com.bytedance.android.xr.fusion.feedshare.XrClockCorrectConfig;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.xiaomi.mipush.sdk.Constants;

@SettingsKey("xrtc_clock_correct_config")
/* renamed from: X.0xEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815490xEe {
    public static final XrClockCorrectConfig LIZ;

    static {
        XrClockCorrectConfig xrClockCorrectConfig = new XrClockCorrectConfig(30, 1000, 5, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 300000, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 1);
        XrClockCorrectConfig xrClockCorrectConfig2 = (XrClockCorrectConfig) SettingsManager.getInstance().getValueSafely("xrtc_clock_correct_config", XrClockCorrectConfig.class, xrClockCorrectConfig);
        if (xrClockCorrectConfig2 != null) {
            xrClockCorrectConfig = xrClockCorrectConfig2;
        }
        LIZ = xrClockCorrectConfig;
    }
}
