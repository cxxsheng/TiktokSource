package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("music_play_retry_count_videocache")
/* renamed from: X.0153, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0153 {
    public static int LIZ() {
        int intValue = 18;
        try {
            intValue = SettingsManager.getInstance().getIntValue("music_play_retry_count_videocache", 18);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.set1.mus59", "gcou", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return intValue;
        }
    }
}
