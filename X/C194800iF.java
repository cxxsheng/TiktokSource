package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_widget_switch_change_user_opt")
/* renamed from: X.00iF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C194800iF {
    public static final boolean LIZ;

    static {
        boolean booleanValue;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_x_interactive_animation_style", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMWidgetSwitchChangeUserOpt", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            booleanValue = false;
        }
        LIZ = booleanValue;
    }
}
