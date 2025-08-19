package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_message_tab_unread_count_99_bugfix")
/* renamed from: X.00iR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C196000iR {
    public static final boolean LIZ;

    static {
        boolean z = true;
        try {
            if (SettingsManager.getInstance().getIntValue("im_message_tab_unread_count_99_bugfix", 1) != 1) {
                z = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMMessageTabDot99Bugfix", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = z;
    }
}
