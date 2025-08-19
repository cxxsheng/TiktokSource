package X;

import com.bytedance.android.xr.fusion.feedshare.XrFeedShareRTMConfig;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("xrtc_use_rtm")
/* renamed from: X.0UQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776370UQu {
    public static final XrFeedShareRTMConfig LIZ;

    static {
        XrFeedShareRTMConfig xrFeedShareRTMConfig = new XrFeedShareRTMConfig(1, 1, 0.4f, 0);
        XrFeedShareRTMConfig xrFeedShareRTMConfig2 = (XrFeedShareRTMConfig) SettingsManager.getInstance().getValueSafely("xrtc_use_rtm", XrFeedShareRTMConfig.class, xrFeedShareRTMConfig);
        if (xrFeedShareRTMConfig2 != null) {
            xrFeedShareRTMConfig = xrFeedShareRTMConfig2;
        }
        LIZ = xrFeedShareRTMConfig;
    }
}
