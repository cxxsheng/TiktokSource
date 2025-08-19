package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_mark_skylight_operation")
/* renamed from: X.00im, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C198100im {
    public static final boolean LIZ;

    static {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_mark_skylight_operation", false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.ab.IMSkylightRecordClick", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
