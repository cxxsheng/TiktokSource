package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("popview_upload_custom_task_dismiss_check")
/* renamed from: X.00hd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C191000hd {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("popview_upload_custom_task_dismiss_check", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ex.PopViewUploadCustomTaskDismissCheck", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
