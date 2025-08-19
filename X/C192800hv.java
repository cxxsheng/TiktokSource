package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_widget_bugfix_integrately")
/* renamed from: X.00hv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C192800hv {
    public static final int LIZ;

    static {
        int intValue = 1;
        try {
            intValue = SettingsManager.getInstance().getIntValue("im_widget_bugfix_integrately", 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.ImWidgetBugfixIntegrately", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = intValue;
    }
}
