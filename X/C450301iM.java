package X;

import com.bytedance.android.xr.business.helper.model.XrDebugHelperConfig;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;

@SettingsKey("xrtc_debug_helper")
/* renamed from: X.01iM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C450301iM {
    public static final XrDebugHelperConfig LIZ;

    static {
        XrDebugHelperConfig xrDebugHelperConfig = new XrDebugHelperConfig(new ArrayList());
        XrDebugHelperConfig xrDebugHelperConfig2 = (XrDebugHelperConfig) SettingsManager.getInstance().getValueSafely("xrtc_debug_helper", XrDebugHelperConfig.class, xrDebugHelperConfig);
        if (xrDebugHelperConfig2 != null) {
            xrDebugHelperConfig = xrDebugHelperConfig2;
        }
        LIZ = xrDebugHelperConfig;
    }
}
