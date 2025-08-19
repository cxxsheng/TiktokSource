package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("enter_home_trigger_backup")
/* renamed from: X.00hh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C191400hh {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("enter_home_trigger_backup", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mai.gui1.EnterHomeTriggerBackupSettings", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
