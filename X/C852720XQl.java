package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("profile_slide_double_list_settings")
/* renamed from: X.0XQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C852720XQl {

    @Group(isDefault = true, value = "default")
    public static final C852700XQj LIZ;
    public static final C852700XQj LIZIZ;

    static {
        C852700XQj profileSlideDoubleListConfig = C852710XQk.LIZIZ.getProfileSlideDoubleListConfig();
        LIZ = profileSlideDoubleListConfig;
        try {
            C852700XQj c852700XQj = (C852700XQj) SettingsManager.getInstance().getValueSafely("profile_slide_double_list_settings", C852700XQj.class, profileSlideDoubleListConfig);
            if (c852700XQj != null) {
                profileSlideDoubleListConfig = c852700XQj;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.ProfileSlideDoubleListSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            profileSlideDoubleListConfig = LIZ;
        }
        LIZIZ = profileSlideDoubleListConfig;
    }
}
