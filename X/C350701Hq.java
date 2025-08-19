package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_privacy_setting_active_title_subtitle")
/* renamed from: X.01Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C350701Hq {
    public static final String LIZ() {
        C350801Hr c350801Hr;
        try {
            c350801Hr = (C350801Hr) SettingsManager.getInstance().getValue("im_privacy_setting_active_title_subtitle", C350801Hr.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ab.imp31", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            c350801Hr = null;
        }
        if (c350801Hr == null) {
            return null;
        }
        return c350801Hr.LIZ();
    }
}
