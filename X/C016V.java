package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@NoCache
@SettingsKey("im_enable_achieve_mate_optimize_v2")
/* renamed from: X.016V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C016V {
    public static boolean LIZ() {
        boolean booleanValue = false;
        try {
            booleanValue = SettingsManager.getInstance().getBooleanValue("im_enable_achieve_mate_optimize_v2", false);
            return booleanValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ach1", "isena", "java/lang/Exception", ProfileManager.VERSION);
            return booleanValue;
        }
    }
}
