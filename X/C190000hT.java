package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_share_person_profile_relative_msg_setting")
/* renamed from: X.00hT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C190000hT {
    public static final String LIZ;

    static {
        String str = "[个人名片]";
        try {
            String stringValue = SettingsManager.getInstance().getStringValue("im_share_person_profile_relative_msg_setting", "[个人名片]");
            if (stringValue != null) {
                str = stringValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImSharePersonProfileRelativeMsgSettings", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = str;
    }
}
