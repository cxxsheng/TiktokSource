package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("share_token_ignore_same")
/* renamed from: X.00pO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C239100pO {
    public static final int LIZ() {
        int intValue = 0;
        try {
            intValue = SettingsManager.getInstance().getIntValue("share_token_ignore_same", 0);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bac.ex.com368", "gopt3opt2", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }
}
