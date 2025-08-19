package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_message_tab_unread_count_thread_priority")
/* renamed from: X.00iS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C196100iS {
    public static final int LIZ;

    static {
        int intValue = 10;
        try {
            intValue = SettingsManager.getInstance().getIntValue("im_message_tab_unread_count_thread_priority", 10);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMMessageTabDotThreadPriority", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
