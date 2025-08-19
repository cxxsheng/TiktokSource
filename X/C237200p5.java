package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("clipboard_readswitch_display")
/* renamed from: X.00p5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C237200p5 {
    public static final int LIZ() {
        int intValue = 0;
        try {
            intValue = SettingsManager.getInstance().getIntValue("clipboard_readswitch_display", 0);
            return intValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.cli31", "gcli2swdis1", "java/lang/Throwable", ProfileManager.VERSION);
            return intValue;
        }
    }
}
