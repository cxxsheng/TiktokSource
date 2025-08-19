package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_message_tab_unread_first_mob")
/* renamed from: X.00i0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C193300i0 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        try {
            if (SettingsManager.getInstance().getIntValue("im_message_tab_unread_first_mob", 1) != 1) {
                z = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMMessageTabUnreadFirstMob", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = z;
    }
}
