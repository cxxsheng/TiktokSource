package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_hint_support_drawable")
/* renamed from: X.00pV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C239800pV {
    public static boolean LIZ() {
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_hint_support_drawable", true);
            return booleanValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.imh5", "isena", "java/lang/Throwable", ProfileManager.VERSION);
            return booleanValue;
        }
    }
}
