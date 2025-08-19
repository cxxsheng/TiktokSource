package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("deeplink_lhft_to_feed_black_list")
/* renamed from: X.0150, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0150 {
    public static String[] LIZ() {
        String[] strArr = new String[0];
        try {
            return (String[]) SettingsManager.getInstance().getValueSafely("deeplink_lhft_to_feed_black_list", String[].class, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.lh", "gdee1ref6alllifrem1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return strArr;
        }
    }
}
