package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("width_changed_percent_for_dismiss_dialog_fragment")
/* renamed from: X.017g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3237017g {
    public static final float LIZ;

    static {
        float floatValue = 0.3f;
        try {
            floatValue = SettingsManager.getInstance().getFloatValue("width_changed_percent_for_dismiss_dialog_fragment", 0.3f);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sha10.ab.WidthChangedPercentSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = floatValue;
    }
}
