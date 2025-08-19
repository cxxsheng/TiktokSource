package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_fs_selected_component_setting")
/* renamed from: X.00iN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C195600iN {
    public static final boolean LIZ;

    static {
        boolean z = true;
        try {
            if (SettingsManager.getInstance().getIntValue("im_fs_selected_component_setting", 1) != 1) {
                z = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMFsSelectedComponentSetting", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = z;
    }
}
