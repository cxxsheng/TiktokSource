package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("im_search_slardar_bugfix")
/* renamed from: X.00i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C194000i7 {
    public static final boolean LIZ;

    static {
        boolean booleanValue = true;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_search_slardar_bugfix", true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.IMSearchSlardarBugfix", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
        }
        LIZ = booleanValue;
    }
}
