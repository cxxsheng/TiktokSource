package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("popview_upload_custom_task_dismiss_check_time")
/* renamed from: X.00he, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C191100he {
    public static final int LIZ;

    static {
        int intValue = 0;
        try {
            intValue = SettingsManager.getInstance().getIntValue("popview_upload_custom_task_dismiss_check_time", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.PopViewUploadCustomTaskDismissCheckTime", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
