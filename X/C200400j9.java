package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

@SettingsKey("dou_plus_message_share_guide_type")
/* renamed from: X.00j9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C200400j9 {
    @JvmStatic
    public static final int LIZ() {
        int intValue = 0;
        try {
            intValue = SettingsManager.getInstance().getIntValue("dou_plus_message_share_guide_type", 0);
            return intValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ex.dou65", "gdouplu1shguty", "java/lang/Exception", ProfileManager.VERSION);
            return intValue;
        }
    }
}
