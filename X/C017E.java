package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("live_xtab_bugfix")
/* renamed from: X.017E, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017E {
    public static boolean LIZ() {
        try {
            return SettingsManager.getInstance().getBooleanValue("live_xtab_bugfix", true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.xt.sin20.xta5", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
