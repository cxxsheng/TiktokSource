package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_ext_detail_chat_operator_history_slardar_fix_1")
/* renamed from: X.00i6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C193900i6 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        try {
            if (SettingsManager.getInstance().getIntValue("im_ext_detail_chat_operator_history_slardar_fix_1", 1) != 1) {
                z = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.IMExtDetailChatOperatorHistorySlardarFix1", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = z;
    }
}
