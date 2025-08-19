package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("lynx_bridge_hook")
/* renamed from: X.00zs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C304100zs {
    public static boolean LIZ() {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("lynx_bridge_hook", false);
            return booleanValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sec.set1.lyn95", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return booleanValue;
        }
    }
}
