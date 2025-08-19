package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("skylight_long_click_blur_layer")
/* renamed from: X.00oy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C236500oy {
    public static final boolean LIZ;

    static {
        boolean z = false;
        try {
            if (SettingsManager.getInstance().getIntValue("skylight_long_click_blur_layer", 1) == 1) {
                z = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ex.SkylightLongClickBlurLayer", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = z;
    }
}
